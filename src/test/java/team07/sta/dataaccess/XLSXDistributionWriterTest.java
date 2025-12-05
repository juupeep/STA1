package team07.sta.dataaccess;

//Contributing Authors: Adeeba(ADA) 3783784
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import team07.sta.model.*;

import java.io.File;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertTrue;

class XLSXDistributionWriterTest {

    private XLSXDistributionWriter writer;
    private final String filePath = "src/main/java/team07/sta/dataaccess/GeneratedDistributions.xlsx";
    private ProgramConfiguration programConfig;
    private ArrayList<Transcript> transcripts;

    @BeforeEach
    void setUp() {
        writer = new XLSXDistributionWriter();

        // Set up schema
        DistributionSchema schema = new DistributionSchema();
        programConfig = new ProgramConfiguration(schema);

        // Set up CourseConfigs
        programConfig.addCourseConfig(new CourseConfig("CSC101", "SCI"));
        programConfig.addCourseConfig(new CourseConfig("MATH101", "SCI"));

        // Set up sample transcripts
        transcripts = new ArrayList<>();
        ArrayList<Course> courses1 = new ArrayList<>();
        courses1.add(new Course("2025FA", "FREDERICTON", "CSC101", "Intro to CS", "A", 3, ""));
        courses1.add(new Course("2025FA", "FREDERICTON", "MATH101", "Calculus I", "B", 3, ""));
        transcripts.add(new Transcript(courses1));

        ArrayList<Course> courses2 = new ArrayList<>();
        courses2.add(new Course("2025FA", "FREDERICTON", "CSC101", "Intro to CS", "C", 3, ""));
        courses2.add(new Course("2025FA", "FREDERICTON", "MATH101", "Calculus I", "A", 3, ""));
        transcripts.add(new Transcript(courses2));
    }

    @Test
    void testWriteRawDistributions() {
        // Generate raw distributions
        DistributionService service = new DistributionService(programConfig, transcripts);
        ArrayList<RawDistribution> rawList = new ArrayList<>();
        rawList.add(service.generateRaw("CSC101"));
        rawList.add(service.generateRaw("MATH101"));

        // Write to Excel
        writer.writeRawDistributions(rawList, filePath);

        // Verify file exists
        File file = new File(filePath);
        assertTrue(file.exists(), "Raw distribution file should be created");
    }

    @Test
    void testWriteAreaDistributions() {
        // Generate area distributions
        DistributionService service = new DistributionService(programConfig, transcripts);
        ArrayList<AreaDistribution> areaList = new ArrayList<>();
        areaList.add(service.generateArea("SCI"));

        // Write to Excel
        writer.writeAreaDistributions(areaList, filePath);

        // Verify file exists
        File file = new File(filePath);
        assertTrue(file.exists(), "Area distribution file should be created");
    }

    @Test
    void testWriteAllDistributions() {
        // Use DistributionService to generate all distributions
        DistributionService service = new DistributionService(programConfig, transcripts);

        // Write all distributions to Excel
        writer.writeAllDistributions(service, filePath);

        // Verify file exists
        File file = new File(filePath);
        assertTrue(file.exists(), "All distributions file should be created");
    }
}
