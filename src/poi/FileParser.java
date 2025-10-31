package poi;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import java.util.Iterator;
import java.util.HashMap;
import java.util.ArrayList;

public class FileParser {
	public static void main(String[] args) {
		
		//Areebah [ara]:
		HashMap< ArrayList<String>, String> courseConfig = new HashMap<ArrayList<String>, String>();
		
		//Alfy [als]:
		String fileName = "/home1/ugrads/n7kqy/CS2043/project/repos/sta-t07/src/poi/Default Configuration.xlsx";
		
		try {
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
				Row row = rowIterator.next();
				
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
						
						//als: we're keeping track of the cell index as col(1) -> AREA
						colNum = cell.getColumnIndex();
						
						//als: every excel cell with data stored in it has a corresponding cell enumerated data type 
						//https://poi.apache.org/apidocs/3.17/org/apache/poi/ss/usermodel/Cell.html 
						switch(cell.getCellType()) {
		
						case STRING: 
							
							if (colNum == 1) {
								Area = cell.getStringCellValue();
							}
							
							else {
								courseList.add(cell.getStringCellValue());
							}
							break;
							
						default: throw new IllegalArgumentException("Please ensure everything is stored as a String!");
						
						}//end switch 
						
	
					} //end of parsing through cells for one row 
					
					//General debugging: checking if every course row is stored right
					//System.out.println("Debug: " + courseList + Area);
					
					//ara: stored into HashMap for course list and area (key, value) pair
					courseConfig.put(courseList, Area);
					
				}//end of parsing through one row of the sheet 
	
			}//end of looping through sheets
			
			workbook.close();
			fin.close();
			
		}//end of try 
		
		
		catch(IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}
		
		catch(IOException e) {
			e.printStackTrace();	
		}
		
		//ara: printing the HashMap 
		for (ArrayList<String> course : courseConfig.keySet()) {
			System.out.println("CourseNum: " + course.get(0) + ", Area: " +
				courseConfig.get(course));
            
			//ara: if there are no replacements print none
			if (course.size() > 1) {
				System.out.println("Replacments: " +  course.subList(1, course.size()));
			} 
			else {
				System.out.println("Replacements: none");
			}
		}
	}
}
