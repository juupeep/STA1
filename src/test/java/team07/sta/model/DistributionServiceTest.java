package team07.sta.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import java.util.ArrayList;
import java.util.LinkedHashMap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DistributionServiceTest {

    private ProgramConfiguration config;
    private ArrayList<Transcript> transcripts;
    private DistributionService service;

    private static final String CS101 = "CS1013";
    private static final String CS102 = "CS1023";
    private static final String MATH101 = "MATH1003";
    private static final String AREA_CS = "CS";
    private static final String AREA_MATH = "MATH";

    @BeforeEach
    public void setUp() {
        DistributionSchema schema = new DistributionSchema();
        config = new ProgramConfiguration(schema);

        ArrayList<String> none = new ArrayList<String>();

        CourseConfig cfg1 = new CourseConfig(CS101, AREA_CS, none);
        CourseConfig cfg2 = new CourseConfig(CS102, AREA_CS, none);
        CourseConfig cfg3 = new CourseConfig(MATH101, AREA_MATH, none);

        config.addCourseConfig(cfg1);
        config.addCourseConfig(cfg2);
        config.addCourseConfig(cfg3);

        transcripts = new ArrayList<Transcript>();

        Transcript t1 = new Transcript(new ArrayList<Course>());
        t1.addCourse(new Course("2023FA", "FR", CS101, "Intro", "A", 3, ""));
        t1.addCourse(new Course("2023FA", "FR", CS102, "DS", "B+", 3, ""));
        t1.addCourse(new Course("2023FA", "FR", MATH101, "Calc", "C", 3, ""));
        transcripts.add(t1);

        Transcript t2 = new Transcript(new ArrayList<Course>());
        t2.addCourse(new Course("2023WI", "FR", CS101, "Intro", "B-", 3, ""));
        t2.addCourse(new Course("2023WI", "FR", MATH101, "Calc", "A-", 3, ""));
        transcripts.add(t2);

        Transcript t3 = new Transcript(new ArrayList<Course>());
        t3.addCourse(new Course("2022FA", "FR", CS102, "DS", "F", 3, ""));
        t3.addCourse(new Course("2022FA", "FR", MATH101, "Calc", "D", 3, ""));
        transcripts.add(t3);

        service = new DistributionService(config, transcripts);
    }

    // to test the generateRaw() method
    @Test
    public void testGenerateRaw() {
        RawDistribution dist = service.generateRaw(CS101);

        assertNotNull(dist);
        assertEquals("RAW", dist.getType());
        assertEquals(CS101, dist.getKey());

        LinkedHashMap<String, Integer> counts = dist.getCount();
        assertEquals(1, counts.get("EXCEEDS").intValue());
        assertEquals(1, counts.get("MEETS").intValue());
        assertEquals(0, counts.get("MARGINAL").intValue());
        assertEquals(0, counts.get("FAILS").intValue());

        assertEquals(2, service.getTotalCount(dist));
    }

    // to test generateArea() method
    @Test
    public void testGenerateArea() {
        AreaDistribution dist = service.generateArea(AREA_CS);

        assertNotNull(dist);
        assertEquals("AREA", dist.getType());
        assertEquals(AREA_CS, dist.getKey());

        LinkedHashMap<String, Integer> counts = dist.getCount();

        assertEquals(1, counts.get("EXCEEDS").intValue()); // CS101=A
        assertEquals(2, counts.get("MEETS").intValue());   // CS102=B+, CS101=B-
        assertEquals(0, counts.get("MARGINAL").intValue());
        assertEquals(1, counts.get("FAILS").intValue());   // CS102=F

        assertEquals(4, service.getTotalCount(dist));
    }

    // to test generateAll() method
    @Test
    public void testGenerateAll() {
        ArrayList<Distribution> all = service.generateAll();

        assertNotNull(all);
        assertEquals(5, all.size()); // 3 RAW + 2 AREA

        boolean hasRaw = false;
        boolean hasArea = false;

        for (Distribution d : all) {
            if ("RAW".equals(d.getType())) {
                hasRaw = true;
            }
            if ("AREA".equals(d.getType())) {
                hasArea = true;
            }
        }

        assertTrue(hasRaw);
        assertTrue(hasArea);
    }

    // to test getTotalCount() method
    @Test
    public void testGetTotalCount() {
        RawDistribution dist = service.generateRaw(CS101);
        assertEquals(2, service.getTotalCount(dist));
    }

    // ------------------------------------------------------------
    // buildHeaderRow()
    // ------------------------------------------------------------
    @Test
    public void testBuildHeaderRow() {
        ArrayList<Object> header = service.buildHeaderRow();

        assertNotNull(header);
        assertEquals(6, header.size());
        assertEquals("KEY", header.get(0));
        assertEquals("EXCEEDS", header.get(1));
        assertEquals("MEETS", header.get(2));
        assertEquals("MARGINAL", header.get(3));
        assertEquals("FAILS", header.get(4));
        assertEquals("N", header.get(5));
    }

    // to test the toTable() method
    @Test
    public void testToTable() {
        ArrayList<Distribution> all = service.generateAll();
        ArrayList<ArrayList<Object>> table = service.toTable(all);

        assertNotNull(table);
        assertEquals(all.size(), table.size());

        ArrayList<Object> firstRow = table.get(0);
        assertEquals(6, firstRow.size()); // KEY + 4 levels + N
        assertNotNull(firstRow.get(0));   // KEY should not be null
    }

    // ------------------------------------------------------------
    // to test the toSave() method 
    // ------------------------------------------------------------
    @Test
    public void testToSave() {
        ArrayList<ArrayList<Object>> fullTable = service.toSave();

        assertNotNull(fullTable);
        assertFalse(fullTable.isEmpty());

        // First row must be header
        ArrayList<Object> header = fullTable.get(0);
        assertEquals("KEY", header.get(0));
        assertEquals("N", header.get(header.size() - 1));

        ArrayList<Distribution> all = service.generateAll();
        int expectedRowCount = 1 + all.size(); // header + rows

        assertEquals(expectedRowCount, fullTable.size());
    }
}
