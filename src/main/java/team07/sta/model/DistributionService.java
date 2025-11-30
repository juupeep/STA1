package team07.sta.model;

//Contributing Author : Adeeba(ada)
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

public class DistributionService {

    private final ProgramConfiguration programConfig;
    private final ArrayList<Transcript> transcripts;

    public DistributionService(ProgramConfiguration programConfig,
                               ArrayList<Transcript> transcripts) {
        this.programConfig = programConfig;
        // Make a copy so the original list can't be changed from outside
        this.transcripts = new ArrayList<Transcript>(transcripts);
    }
    
    public RawDistribution generateRaw(String courseNum) {
        if (courseNum == null) {
            throw new IllegalArgumentException("courseNum cannot be null");
        }

        RawDistribution raw = new RawDistribution(courseNum, programConfig);
        raw.computeDistribution(transcripts);
        return raw;
    }

    public AreaDistribution generateArea(String areaName) {
        if (areaName == null) {
            throw new IllegalArgumentException("areaName cannot be null");
        }

        AreaDistribution area = new AreaDistribution(areaName, programConfig);
        area.computeDistribution(transcripts);
        return area;
    }

    public ArrayList<Distribution> generateAll() {
        ArrayList<Distribution> all = new ArrayList<Distribution>();

        ArrayList<CourseConfig> configs = programConfig.getCourseConfigs();

        // First: create a RAW distribution for every configured course
        for (CourseConfig cfg : configs) {
            String courseNum = cfg.getCourseNum();
             if(!cfg.getCourseNum().endsWith("*")) {
	            RawDistribution raw = new RawDistribution(courseNum, programConfig);
	            raw.computeDistribution(transcripts);
	            all.add(raw);
             }
        }

        // Then: find all unique areas and create an AREA distribution for each one
        LinkedHashSet<String> uniqueAreas = new LinkedHashSet<String>();
        for (CourseConfig cfg : configs) {
            String area = cfg.getArea();
            if (area != null && !area.isEmpty()) {
                uniqueAreas.add(area);
            }
        }

        for (String area : uniqueAreas) {
            AreaDistribution dist = new AreaDistribution(area, programConfig);
            dist.computeDistribution(transcripts);
            all.add(dist);
        }

        return all;
    }

    // Helper: total N for one distribution (sum of all bins)
    public int getTotalCount(Distribution dist) {
        int total = 0;
        LinkedHashMap<String, Integer> map = dist.getCount();
        for (Integer val : map.values()) {
            total += val;
        }
        return total;
    }
    
    // Build the header row: [KEY, EXCEEDS, MEETS, ..., N]
    public ArrayList<Object> buildHeaderRow() {
        ArrayList<Object> header = new ArrayList<Object>();

        // First column: the course or area name
        header.add("KEY");

        // Middle columns: one for each schema level (in the configured order)
        ArrayList<String> levels =
                new ArrayList<String>(programConfig.getSchema().getSchema().keySet());
        for (String level : levels) {
            header.add(level);
        }

        // Last column: total count
        header.add("N");

        return header;
    }

/*
    * Turn a list of distributions into a table (no header row)
    * Each data row has the form:[key, count(level1), count(level2), ..., N]
    * where "key" is the course number (RAW) or area name (AREA),
    * and the levels appear in the same order as in the schema.
    */
    public ArrayList<ArrayList<Object>> toTable(ArrayList<Distribution> distributions) {

        ArrayList<ArrayList<Object>> table = new ArrayList<ArrayList<Object>>();

        // Levels appear in the same order as defined in the schema
        ArrayList<String> levels =
                new ArrayList<String>(programConfig.getSchema().getSchema().keySet());

        for (Distribution dist : distributions) {
            ArrayList<Object> row = new ArrayList<Object>();

            // First column: the "key" for this distribution (courseNum or area)
            row.add(dist.getKey());

            LinkedHashMap<String, Integer> counts = dist.getCount();
            int total = 0;

            // One column per schema level (EXCEEDS, MEETS, etc.)
            for (String level : levels) {
                int val = counts.getOrDefault(level, 0);
                row.add(val);
                total += val;
            }

            // Last column: total N for this distribution
            row.add(total);
            table.add(row);
        }

        return table;
    }

    // Prepare full table (header + data) for saving to Excel
    public ArrayList<ArrayList<Object>> toSave() {
        // Compute all RAW and AREA distributions
        ArrayList<Distribution> all = generateAll();

        // Convert them to plain rows (no header yet)
        ArrayList<ArrayList<Object>> body = toTable(all);

        // Create a new table that starts with the header row
        ArrayList<ArrayList<Object>> fullTable = new ArrayList<ArrayList<Object>>();

        // Add the header first
        ArrayList<Object> header = buildHeaderRow();
        fullTable.add(header);

        // Then copy all the data rows
        for (ArrayList<Object> row : body) {
            fullTable.add(row);
        }

        return fullTable;
    }
}
