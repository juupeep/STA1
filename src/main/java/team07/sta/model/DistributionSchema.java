package team07.sta.model;

/*
 * Structure for a distribution schema where users can modify the bins and bounds of the schema.
 * Contributing Author: Fariha Mahmood 3786179 [FA].
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;

public class DistributionSchema {
	private LinkedHashMap<String, ArrayList<String>> schema;
	
	//Constructor utilizing the default method to make the default schema.
	public DistributionSchema() {
		schema = makeDefHash();
	}
	
	//Method for making the default schema. Users can then modify off of this setup.
	public LinkedHashMap<String, ArrayList<String>> makeDefHash() {
		LinkedHashMap<String, ArrayList<String>> temp = 
			new LinkedHashMap<String, ArrayList<String>>();
		temp.put("EXCEEDS", new ArrayList<String>(Arrays.asList("A+",
			"A", "A-")));
		temp.put("MEETS", new ArrayList<String>(Arrays.asList("B+",
			"B", "B-")));
		temp.put("MARGINAL", new ArrayList<String>(Arrays.asList("C+",
			"C")));
		temp.put("FAILS", new ArrayList<String>(Arrays.asList("D",
			"F")));
		return temp;
	}
	
	//Prints the schema for later UI utilization. 
	public void printSchema() {
		for(String level: schema.keySet()){
			System.out.print(level + ": ");
			for(String grade : schema.get(level)) {
				System.out.print(grade + " ");
			}
			System.out.println("");
		}
	}
	
	//Getter method.
	public LinkedHashMap<String, ArrayList<String>> getSchema(){
		return schema;
	}
	
	//Method for adding new levels to the schema. Returns true or false to signify if the 
	//level has been added or not. 
	public boolean addLevel(String levelName) {
		levelName = (levelName).toUpperCase();
		boolean added = false;
		//Makes sure that the level does not already exist in the schema.
		if(!schema.containsKey(levelName)) {
			schema.put(levelName, new ArrayList<String>());
			added = true;
		}
		return added;
	}
	
	//Method for adding grades to a level. Returns true or false to signify success in adding that grade.
	public boolean addGrade(String levelName, String grade) {
		levelName = (levelName).toUpperCase();
		//Boolean for whether the grade is already in the respective level. If it is, this will be set to true.
		boolean exists = false;
		//Boolean for whether the grade was added to the level or not. If it already exists this will return false 
		//as the grade already exists in its respective level.
		boolean added = false;
	
		//Making sure the level given exists.
		if(schema.containsKey(levelName)) {
			for(String level : schema.keySet()) {
				//If the level has the grade.
				if(schema.get(level).contains(grade)) {
					//If the level isn't the target level, we remove the grade from that level.
					if(level.compareTo(levelName) != 0) {
						schema.get(level).remove(grade);
						break;
					}
					//If the level is the target level, we let it be. 
					else {
						exists = true;
						break;
					}
				}
			}
			//If the grade does not exist in the target, then add the grade to the level.
			if(!exists) {
				schema.get(levelName).add(grade);
				added = true;
			}
		}
		return added;
	}
	
	//Method for removing a level from the schema.
	public boolean removeLevel(String levelName) {
		levelName = (levelName).toUpperCase();
		boolean removed = false;
		if(schema.containsKey(levelName)) {
			schema.remove(levelName);
			removed = true;
		}
		return removed;
	}
	
	//Method for removing a grade from a specific level. 
	public boolean removeGrade(String levelName, String grade) {
		levelName = (levelName).toUpperCase();
		boolean removed = false;
		if(schema.containsKey(levelName)) {
			if(schema.get(levelName).contains(grade)) {
				schema.get(levelName).remove(grade);
				removed = true;
			}
		}
		return removed;
	}
}
