package team07.sta.dataaccess;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

import java.util.Iterator;
import java.util.ArrayList;

public static class ConfigFileReader {
	
	public void readFile(String fileName) throws IOException {
		
		FileInputStream fin = new FileInputStream(fileName);
		Workbook workbook = null;
		
		if (fileName.toLowerCase().endsWith("xlsx")) {
			workbook = new XSSFWorkbook(fin);
		}
		
		//als: invalid input; anything besides an .xlsx file [als]
		else {
			throw new IllegalArgumentException("Only files with the .xlsx extension are allowed!");
		}
			
			//als: looping through all the sheets
			int numSheets = workbook.getNumberOfSheets();
			
			ArrayList<String> courseList; 
			int colNum; 
			String Area = ""; 
			
			for (int i = 0; i<numSheets; i++) {
			
				Sheet sheet = workbook.getSheetAt(i);
				
				//als: now, iterating through the rows in sheet "i"
				Iterator<Row> rowIterator = sheet.iterator();
				
				//als: skipping the header row
				Row row;
				if (rowIterator.hasNext()) {
					row = rowIterator.next();
				}
				
				while (rowIterator.hasNext()) {
					
					//als:to keep the spike simple and low-scope, instead of implementing a courseList 
					//(which would require a separate Course class to store it's replacement courses)
					//we're adding the name of the course + its replacements all in one ArrayList 
					//with index 0 being the Course and every element after being a replacement 
					
					courseList = new ArrayList<String>();
					
					row = rowIterator.next();
					
					Iterator<Cell> cellIterator = row.cellIterator();
					
					while(cellIterator.hasNext()) {
						
						//als: Getting cell object 
						Cell cell = cellIterator.next();
						
						//als: we're keeping track of the cell index as column 1 maps to AREA
						colNum = cell.getColumnIndex();
						
						switch(cell.getCellType()) {
		
						case STRING: 
							
							if (colNum == 1) {
								Area = cell.getStringCellValue();
							}
							
							else {
								courseList.add(cell.getStringCellValue());
							}
							break;
							
						default: throw new IllegalArgumentException("Please ensure everything is stored as a String!\nError found in: " + sheet.getSheetName());
						
						}//end switch 
					
					} //end of parsing through cells for one row 
					
				}//end of parsing through one row of the sheet 
	
			}//end of looping through sheets
		
			workbook.close();
			fin.close();
		
	}// close method
	
}