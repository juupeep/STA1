package team07.sta.dataaccess;

//main

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import java.util.Iterator;
import java.util.HashMap;
import java.util.ArrayList;

public class ConfigurationReader {
	
	public ProgramConfiguration readConfiguration(String filePath) throws IOException{
		
		//--Object Set Up-- 
		DistributionSchema schema = new DistributionSchema(); 
		ProgramConfiguration pc = new ProgramConfiguration(schema);
			
		//-- File Set Up -- 
		FileInputStream fin = new FileInputStream(filePath);
		Workbook workbook = new XSSFWorkbook(fin);
			
		Sheet sheet = workbook.getSheet("Configuration");
			
		Iterator<Row> rowIterator = sheet.iterator();
		Row row; 
		
		if (rowIterator.hasNext()) {
			row = rowIterator.next();
		}
		
		while(rowIterator.hasNext()) {
			Row row = rowIterator.next();
			
			//[WIP] infer courseNum, area, replacements: gonna keep as skeleton for now 
			
		}
		
	
	}
	
			
			
			
	
			
	
	
}