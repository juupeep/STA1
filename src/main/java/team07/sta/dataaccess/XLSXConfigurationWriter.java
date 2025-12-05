package team07.sta.dataaccess;

//Contributing Authors: Adeeba(ADA) 3783784
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import team07.sta.model.ConfigurationWriter;
import team07.sta.model.CourseConfig;
import team07.sta.model.ProgramConfiguration;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

public class XLSXConfigurationWriter implements ConfigurationWriter {

 // Default file path in case the user doesn't provide one
 private static final String DEFAULT_OUTPUT_PATH =
     "src/main/java/team07/sta/dataaccess/GeneratedConfiguration.xlsx";

  // Writes the ProgramConfiguration object to an Excel file.
 @Override
 public void writeConfiguration(ProgramConfiguration pc, String filePath) {

     // If no file path is provided, use the default path
     if (filePath == null || filePath.isEmpty()) {
         filePath = DEFAULT_OUTPUT_PATH;
     }

     // Create a new workbook in memory (represents the Excel file)
     Workbook workbook = new XSSFWorkbook();

     // Create a new sheet/tab in the workbook named "Configuration"
     Sheet sheet = workbook.createSheet("Configuration");

     // Track the current row index (starts at 0)
     int rowIndex = 0;

     //Create header row 
     Row header = sheet.createRow(rowIndex++);
     header.createCell(0).setCellValue("CourseNum");     
     header.createCell(1).setCellValue("Area");          
     header.createCell(2).setCellValue("Replacements...");

     // Write data in rows 
     ArrayList<CourseConfig> configs = pc.getCourseConfigs();

     for (CourseConfig cfg : configs) {
         Row row = sheet.createRow(rowIndex++);

         row.createCell(0).setCellValue(cfg.getCourseNum());
         row.createCell(1).setCellValue(cfg.getArea());

         ArrayList<String> reps = cfg.getReplacements();

         int col = 2;
         for (String rep : reps) {
             row.createCell(col++).setCellValue(rep);
         }
     }
     
     // Use FileOutputStream to save the Excel workbook from memory to a real file on disk
     try (FileOutputStream fout = new FileOutputStream(filePath)) {
         workbook.write(fout);  // Write all sheets, rows, and cells to the file
     } catch (IOException e) {
         e.printStackTrace();
     }
     // Close the workbook to free memory and prevent file corruption
     try {
         workbook.close();
     } catch (IOException e) {
         e.printStackTrace();
     }
 }
}