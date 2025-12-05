package team07.sta.dataaccess;

//Contributing Authors: Adeeba(ADA) 3783784
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import team07.sta.model.Distribution;
import team07.sta.model.DistributionService;
import team07.sta.model.DistributionWriter;
import team07.sta.model.RawDistribution;
import team07.sta.model.AreaDistribution;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

public class XLSXDistributionWriter implements DistributionWriter {

  private static final String DEFAULT_OUTPUT_PATH =
          "src/main/java/team07/sta/dataaccess/GeneratedDistributions.xlsx";

  // Write Raw distributions to Excel
  public void writeRawDistributions(ArrayList<RawDistribution> rawList, String filePath) {
      if (filePath == null || filePath.isEmpty()) filePath = DEFAULT_OUTPUT_PATH;

      try (Workbook workbook = new XSSFWorkbook();
           FileOutputStream fout = new FileOutputStream(filePath)) {
          
      	//Creates a new sheet called Raw Distribution
          Sheet sheet = workbook.createSheet("Raw Distributions");
          int rowIndex = 0;

          // Creates header row
          Row header = sheet.createRow(rowIndex++);
          header.createCell(0).setCellValue("Course");
          header.createCell(1).setCellValue("A");
          header.createCell(2).setCellValue("B");
          header.createCell(3).setCellValue("C");
          header.createCell(4).setCellValue("N");

          // Writes raw distribution values to the sheet with row by row
          for (RawDistribution d : rawList) {
              Row row = sheet.createRow(rowIndex++);
              row.createCell(0).setCellValue(d.getKey());
              int col = 1;
              for (Integer count : d.getCount().values()) {
                  row.createCell(col++).setCellValue(count);
              }
          }

          workbook.write(fout);

      } catch (IOException e) {
          e.printStackTrace();
      }
  }

  // Write Area distributions to Excel
  public void writeAreaDistributions(ArrayList<AreaDistribution> areaList, String filePath) {
      if (filePath == null || filePath.isEmpty()) filePath = DEFAULT_OUTPUT_PATH;

      try (Workbook workbook = new XSSFWorkbook();
           FileOutputStream fout = new FileOutputStream(filePath)) {

          Sheet sheet = workbook.createSheet("Area Distributions");
          int rowIndex = 0;

          //Creates header row
          Row header = sheet.createRow(rowIndex++);
          header.createCell(0).setCellValue("Area");
          header.createCell(1).setCellValue("A");
          header.createCell(2).setCellValue("B");
          header.createCell(3).setCellValue("C");
          header.createCell(4).setCellValue("N");

          // Writes Area distribution values to the sheet with row by row
          for (AreaDistribution d : areaList) {
              Row row = sheet.createRow(rowIndex++);
              row.createCell(0).setCellValue(d.getKey());
              int col = 1;
              for (Integer count : d.getCount().values()) {
                  row.createCell(col++).setCellValue(count);
              }
          }

          workbook.write(fout);

      } catch (IOException e) {
          e.printStackTrace();
      }
  }

// Write all distributions in a single sheet
  public void writeAllDistributions(DistributionService service, String filePath) {
      if (filePath == null || filePath.isEmpty()) {
      	filePath = DEFAULT_OUTPUT_PATH;
      }

      ArrayList<Distribution> all = service.generateAll();
      ArrayList<RawDistribution> rawList = new ArrayList<RawDistribution>();
      ArrayList<AreaDistribution> areaList = new ArrayList<AreaDistribution>();

      // Separate by type
      for (Distribution d : all) {
          if (d instanceof RawDistribution) {
          	rawList.add((RawDistribution) d);
          }
          else if (d instanceof AreaDistribution) {
          	areaList.add((AreaDistribution) d);
          }
      }

      try (Workbook workbook = new XSSFWorkbook();
           FileOutputStream fout = new FileOutputStream(filePath)) {

          // Single sheet for all distributions
          Sheet allSheet = workbook.createSheet("All Distributions");
          int rowIndex = 0;

          // Header row
          Row header = allSheet.createRow(rowIndex++);
          header.createCell(0).setCellValue("Type");  // RAW or AREA
          header.createCell(1).setCellValue("Key");   // Course or Area
          header.createCell(2).setCellValue("A");
          header.createCell(3).setCellValue("B");
          header.createCell(4).setCellValue("C");
          header.createCell(5).setCellValue("N");

          // Write RawDistributions
          for (RawDistribution d : rawList) {
              Row row = allSheet.createRow(rowIndex++);
              row.createCell(0).setCellValue("RAW");
              row.createCell(1).setCellValue(d.getKey());
              int col = 2;
              for (Integer count : d.getCount().values()) {
                  row.createCell(col++).setCellValue(count);
              }
          }

          // Write AreaDistributions
          for (AreaDistribution d : areaList) {
              Row row = allSheet.createRow(rowIndex++);
              row.createCell(0).setCellValue("AREA");
              row.createCell(1).setCellValue(d.getKey());
              int col = 2;
              for (Integer count : d.getCount().values()) {
                  row.createCell(col++).setCellValue(count);
              }
          }

          workbook.write(fout);

      } catch (IOException e) {
          e.printStackTrace();
      }
  }
}
