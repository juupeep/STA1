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

	    private static final String DEFAULT_OUTPUT_PATH = "Distributions.xlsx";

	    public void writeAllDistributions(DistributionService service, String filePath) {
	        if (filePath == null || filePath.isEmpty()) filePath = DEFAULT_OUTPUT_PATH;

	        //Generate all distributions
	        ArrayList<Distribution> all = service.generateAll();
	        ArrayList<RawDistribution> rawList = new ArrayList<RawDistribution>();
	        ArrayList<AreaDistribution> areaList = new ArrayList<AreaDistribution>();

	        for (Distribution d : all) {
	            if (d instanceof RawDistribution) {
	            	rawList.add((RawDistribution) d);
	            }
	            else if (d instanceof AreaDistribution) {
	            	areaList.add((AreaDistribution) d);
	            }
	        }

	        try (Workbook workbook = new XSSFWorkbook();
	             FileOutputStream fos = new FileOutputStream(filePath)) {

	            //Creating RAW sheet
	            Sheet rawSheet = workbook.createSheet("Raw Distributions");
	            int rowIndex = 0;

	            // Write header
	            Row headerRaw = rawSheet.createRow(rowIndex++);
	            headerRaw.createCell(0).setCellValue("Course");
	            int colIndex = 1;
	            if (!rawList.isEmpty()) {
	                for (String level : rawList.get(0).getCount().keySet()) {
	                    headerRaw.createCell(colIndex++).setCellValue(level);
	                }
	                headerRaw.createCell(colIndex).setCellValue("N");
	            }

	            // Write data in the rows
	            for (RawDistribution d : rawList) {
	                Row row = rawSheet.createRow(rowIndex++);
	                row.createCell(0).setCellValue(d.getKey());
	                colIndex = 1;
	                int total = 0;
	                for (Integer count : d.getCount().values()) {
	                    row.createCell(colIndex++).setCellValue(count);
	                    total += count;
	                }
	                row.createCell(colIndex).setCellValue(total);
	            }

	            //AREA sheet
	            Sheet areaSheet = workbook.createSheet("Area Distributions");
	            rowIndex = 0;

	            // Write header
	            Row headerArea = areaSheet.createRow(rowIndex++);
	            headerArea.createCell(0).setCellValue("Area");
	            colIndex = 1;
	            if (!areaList.isEmpty()) {
	                for (String level : areaList.get(0).getCount().keySet()) {
	                    headerArea.createCell(colIndex++).setCellValue(level);
	                }
	                headerArea.createCell(colIndex).setCellValue("N");
	            }

	            // Write data in the rows
	            for (AreaDistribution d : areaList) {
	                Row row = areaSheet.createRow(rowIndex++);
	                row.createCell(0).setCellValue(d.getKey());
	                colIndex = 1;
	                int total = 0;
	                for (Integer count : d.getCount().values()) {
	                    row.createCell(colIndex++).setCellValue(count);
	                    total += count;
	                }
	                row.createCell(colIndex).setCellValue(total);
	            }

	            // Save workbook
	            workbook.write(fos);

	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }
	
}
