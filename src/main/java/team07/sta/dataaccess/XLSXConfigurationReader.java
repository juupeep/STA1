package team07.sta.dataaccess;

//Contributing Authors: Alfarzana Siddique (n7kqy), Fariha Mahmood (jupeep) 3786179 [fm]

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import team07.sta.model.DistributionSchema;
import team07.sta.model.ConfigurationReader;
import team07.sta.model.CourseConfig;
import team07.sta.model.ProgramConfiguration;

import java.io.FileInputStream;
import java.io.IOException;

import java.util.Iterator;
import java.util.ArrayList;

public class XLSXConfigurationReader implements ConfigurationReader{
	
	private static final String DEFAULT_FILE_PATH = "src/main/java/team07/sta/dataaccess/Default Configuration.xlsx";

	//[als] This method handles file I/O handling & creation of ProgramConfiguration object with the use of helper methods. 
	public ProgramConfiguration readConfiguration(String filePath){
		
		//--Object Set Up-- 
		DistributionSchema schema = new DistributionSchema(); 
		ProgramConfiguration pc = new ProgramConfiguration(schema);
			
		//-- File Set Up -- 
		
		if (filePath == null || filePath.isEmpty()) {
			filePath = DEFAULT_FILE_PATH;
		}
		
		try (FileInputStream fin = new FileInputStream(filePath);
			
			Workbook workbook = new XSSFWorkbook(fin)) {
			
			Sheet sheet = workbook.getSheet("Configuration");
			
			Iterator<Row> rowIterator = sheet.iterator();
			Row row; 
		
			if (rowIterator.hasNext()) {
				row = rowIterator.next();
			}
		
			while(rowIterator.hasNext()) {
				row = rowIterator.next();
			
				CourseConfig cfg = parseRow(row);
				if (cfg != null) {
					pc.addCourseConfig(cfg);
				}
			}

			
			}//close try 

		
		catch(IOException e) {
			e.getMessage();
			e.printStackTrace();
		}
		
		return pc;
		
	}
	
	//[fm] Method that returns the string stored in the cell. If the cell is empty, 
	//it will return an empty string.
	private String getString(Row row, int colInd) {
		Cell cell = row.getCell(colInd);
		if(cell == null) {
			return "";
		}
		return cell.getStringCellValue();
	}
	
	//[fm] Helper recursive method that returns the ArrayList of the replacement courses.
	private ArrayList<String> getReplacements(Row row, int colInd){
		//Empty ArrayList.
		ArrayList<String> replacements = new ArrayList<String>();
		recGetReplacements(replacements, row, colInd);
		return replacements;
	}
	
	//[fm] Recursive method for the replacement courses.
	private void recGetReplacements(ArrayList<String> arr, Row row, int colInd){
		Cell cell = row.getCell(colInd);
		//[fm] BC: If there are no more replacement courses, the recursion stops.
		if(cell == null) {
			return;
		}
		arr.add(cell.getStringCellValue());
		recGetReplacements(arr, row, colInd + 1);
	}
	
	//[fm] Method to create the CourseConfig object that uses the above methods.
	private CourseConfig parseRow(Row row) {
		String courseNum = getString(row, 0);
		String area = getString(row, 1);
		ArrayList<String> replac = getReplacements(row, 2);
		
		//[fm] If the strings are empty, we dont make the object.
		if(!courseNum.equals("") && !area.equals("")) {
			return new CourseConfig(courseNum, area, replac);
		}
		return null;
	}
	
}
