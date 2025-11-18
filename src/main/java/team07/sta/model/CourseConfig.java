package team07.sta.model;

//Contributing Authors: Alfarzana Siddique (n7kqy)

import java.util.ArrayList;

/* One row from the configuration sheet is stored
 * 
 * Example: 
 * CourseConfig Object 1 : CourseNum = "CS1073", AREA = SPECIALIZED, replacements = [] 
 * CourseConfig Object 2: CourseNum = "PHYS*", AREA = SCI, replacements = ["ASTR*", "APSC*"...]
 */

public class CourseConfig {
	
	private String courseNum; 
	private String area; 
	private ArrayList<String> replacements;
	
	public CourseConfig (String courseNum, String area, ArrayList<String> replacements) {
		this.courseNum = courseNum;
		this.area = area; 
		this.replacements = new ArrayList<String>(replacements); 
	}
	
	public String getCourseNum() {
		return courseNum; 
	}
	
	public String getArea() {
		return area;
	}
	
	public ArrayList<String> getReplacements(){
		return new ArrayList<String>(replacements); 
	}

}
	