package team07.sta.model;

//Contributing Authors: Alfarzana Siddique (n7kqy)

import java.util.ArrayList;

/* Represents the entire configuration workbook: all CourseConfig rows + the grade distribution schema 
This will be heavily used for Distribution Calculations */

public class ProgramConfiguration {
	
	private ArrayList<CourseConfig> courseConfigs; 
	private  DistributionSchema schema; 
	
	public ProgramConfiguration (DistributionSchema schema) {
		this.schema = schema; 
		this.courseConfigs = new ArrayList<CourseConfig>();
	}
	
	public void addCourseConfig(CourseConfig config) {
		courseConfigs.add(config);
	}
	
	//Returning a deep copy 
	public ArrayList<CourseConfig> getCourseConfigs(){
		return new ArrayList<CourseConfig>(courseConfigs);
	}
	
	public DistributionSchema getSchema() {
		return schema; 
	}
	
	public void setSchema(DistributionSchema newSchema) {
		this.schema = newSchema; 
	}
	
	public CourseConfig getConfigForCourse(String courseNum) {
		
		CourseConfig wildCardConfig =null; 
		
		for (int i = 0; i<courseConfigs.size(); i++) {
			
			CourseConfig cfg = courseConfigs.get(i);
			String pattern = cfg.getCourseNum();
		
			if(!pattern.endsWith("*") && pattern.equals(courseNum)) {
				return cfg;
			}
			
			if (cfg.isReplacement(courseNum)) {
				return cfg;
			}
			
			if (pattern.endsWith("*")) {
				String prefix = pattern.substring(0, pattern.length()-1);
				
				if(courseNum.startsWith(prefix)) {
					wildCardConfig = cfg;
				}
			}
		}
		
		return wildCardConfig;
	}
	
	@Override
	public String toString() {
		
		String result = "";
		
		for (CourseConfig cfg: courseConfigs) {
			result = result + cfg + "\n";
		}
		
		result = result + schema;
		
		return result; 
	}
}