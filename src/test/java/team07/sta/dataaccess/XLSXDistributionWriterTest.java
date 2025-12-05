package team07.sta.dataaccess;

//Contributing Authors: Adeeba(ADA) 3783784

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import team07.sta.model.*;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.io.IOException;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class XLSXDistributionWriterTest {

	    private DistributionWriter writer;
	    private DistributionService service;
	    private String tempFilePath = "test_distributions.xlsx";

	    @BeforeEach
	    void setUp() {
	        // Setup DistributionSchema
	        DistributionSchema schema = new DistributionSchema(); // default: EXCEEDS, MEETS, MARGINAL, FAILS

	        // Setup ProgramConfiguration
	        ProgramConfiguration config = new ProgramConfiguration(schema);
	        config.addCourseConfig(new CourseConfig("CS101", "Math"));
	        config.addCourseConfig(new CourseConfig("CS102", "Science"));

	        // Create dummy Courses for transcripts
	        ArrayList<Course> courses1 = new ArrayList<>();
	        courses1.add(new Course("2023FA", "FR", "CS101", "Intro to CS", "A", 3, ""));
	        courses1.add(new Course("2023FA", "FR", "CS102", "Physics", "B", 3, ""));

	        ArrayList<Course> courses2 = new ArrayList<>();
	        courses2.add(new Course("2023FA", "FR", "CS101", "Intro to CS", "C", 3, ""));
	        courses2.add(new Course("2023FA", "FR", "CS102", "Physics", "A", 3, ""));

	        // Create Transcripts
	        ArrayList<Transcript> transcripts = new ArrayList<>();
	        transcripts.add(new Transcript(courses1));
	        transcripts.add(new Transcript(courses2));

	        //Create service and writer
	        service = new DistributionService(config, transcripts);
	        writer = new XLSXDistributionWriter();
	    }

	    @Test
	    void testGenerateAllCreatesExcel() {
	        // Call the single method
	        writer.writeAllDistributions(service, tempFilePath);

	        File file = new File(tempFilePath);
	        assertTrue(file.exists(), "Excel file should be created");

	        try (FileInputStream fis = new FileInputStream(file);
	             Workbook workbook = WorkbookFactory.create(fis)) {

	            // Check sheets exist
	            Sheet rawSheet = workbook.getSheet("Raw Distributions");
	            Sheet areaSheet = workbook.getSheet("Area Distributions");

	            // Check headers
	            assertEquals("Course", rawSheet.getRow(0).getCell(0).getStringCellValue());
	            assertEquals("Area", areaSheet.getRow(0).getCell(0).getStringCellValue());

	            // Check some keys
	            String firstCourseKey = rawSheet.getRow(1).getCell(0).getStringCellValue();
	            String secondCourseKey = rawSheet.getRow(2).getCell(0).getStringCellValue();
	            assertEquals("CS101", firstCourseKey);
	            assertEquals("CS102", secondCourseKey);
	        } 
	        catch (IOException e) {
	            fail("Failed to read generated Excel file: " + e.getMessage());
	        } 
	        finally {
	            // Clean up
	            if (file.exists()) file.delete();
	        }
	    }
	
}
