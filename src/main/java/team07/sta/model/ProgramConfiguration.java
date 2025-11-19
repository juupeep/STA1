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
	
	//public void setSchema(DistributionSchema newSchema) {
	//	this.schema = newSchema; 
	//}
	
	public CourseConfig getConfigForCourse(String courseNum) {
		
		for (int i = 0; i<courseConfigs.size(); i++) {
			
			CourseConfig cfg = courseConfigs.get(i);
			String pattern = cfg.getCourseNum();
			
			if(!pattern.endsWith("*") && pattern.equals(courseNum)) {
				return cfg;
			}
	
		}
		
		for (int i = 0; i<courseConfigs.size(); i++) {
			CourseConfig cfg = courseConfigs.get(i);
			if(cfg.isReplacement(courseNum)) {
				return cfg;
			}
		}
		
		return null;
		
	}
	
	public ArrayList<CourseConfig> getConfigsForArea(String area){
		
		ArrayList<CourseConfig> selectedConfigs = new ArrayList<CourseConfig>();
		CourseConfig cfg; 
		
		for(int i= 0;  i<courseConfigs.size();i++) {
			cfg =courseConfigs.get(i);
			
			if (cfg.getArea().equals(area)) {
				selectedConfigs.add(cfg);
			}
		}
		
		return selectedConfigs;
		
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