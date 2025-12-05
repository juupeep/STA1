package team07.sta.dataaccess;

//Contributing Authors: Adeeba(ADA) 3783784
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import team07.sta.model.CourseConfig;
import team07.sta.model.ProgramConfiguration;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class XLSXConfigurationWriterTest {

    private static final String TEST_FILE_PATH =  "src/main/java/team07/sta/dataaccess/.xlsx";
    private ProgramConfiguration programConfig;

    @BeforeEach
    void setUp() {
        // Create a sample ProgramConfiguration object
        programConfig = new ProgramConfiguration(null);

        // Add some sample courses with replacements
        ArrayList<String> reps1 = new ArrayList<>();
        reps1.add("CS1010");
        reps1.add("CS1020");
        programConfig.addCourseConfig(new CourseConfig("CS1000", "CORE", reps1));

        ArrayList<String> reps2 = new ArrayList<>();
        reps2.add("MATH1010");
        programConfig.addCourseConfig(new CourseConfig("MATH1000", "SCIENCE", reps2));
    }

    @Test
    void testWriteConfiguration_createsFile() {
        XLSXConfigurationWriter writer = new XLSXConfigurationWriter();
        writer.writeConfiguration(programConfig, TEST_FILE_PATH);

        File file = new File(TEST_FILE_PATH);
        assertTrue(file.exists(), "Excel file should exist after writing");
        assertTrue(file.length() > 0, "Excel file should not be empty");
    }

    @Test
    void testWriteConfiguration_headerAndData() throws IOException {
        XLSXConfigurationWriter writer = new XLSXConfigurationWriter();
        writer.writeConfiguration(programConfig, TEST_FILE_PATH);

        try (FileInputStream fis = new FileInputStream(TEST_FILE_PATH);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet("Configuration");
            assertNotNull(sheet, "Sheet 'Configuration' should exist");

            // Check header row
            Row header = sheet.getRow(0);
            assertEquals("CourseNum", header.getCell(0).getStringCellValue());
            assertEquals("Area", header.getCell(1).getStringCellValue());
            assertEquals("Replacements...", header.getCell(2).getStringCellValue());

            // Check first data row
            Row firstRow = sheet.getRow(1);
            assertEquals("CS1000", firstRow.getCell(0).getStringCellValue());
            assertEquals("CORE", firstRow.getCell(1).getStringCellValue());
            assertEquals("CS1010", firstRow.getCell(2).getStringCellValue());
            assertEquals("CS1020", firstRow.getCell(3).getStringCellValue());

            // Check second data row
            Row secondRow = sheet.getRow(2);
            assertEquals("MATH1000", secondRow.getCell(0).getStringCellValue());
            assertEquals("SCIENCE", secondRow.getCell(1).getStringCellValue());
            assertEquals("MATH1010", secondRow.getCell(2).getStringCellValue());
        }
    }

    @AfterEach
    void tearDown() {
        // Delete the test file after tests run
        File file = new File(TEST_FILE_PATH);
        if (file.exists()) {
            file.delete();
        }
    }
}
