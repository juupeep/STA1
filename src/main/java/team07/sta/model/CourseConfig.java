package team07.sta.model;

//Contributing Authors: Alfarzana Siddique (n7kqy)

import java.util.ArrayList;
import java.util.Objects;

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
		
		//Deep Copy instead of using passed in ArrayList pointer
		this.replacements = new ArrayList<String>(replacements); 
	}
	
	//Overloaded Constructor
	public CourseConfig(String courseNum, String area, String...replacements) {
		
		this.courseNum = courseNum; 
		this.area = area; 
		this.replacements = new ArrayList<String>();
		
		if (replacements!=null) {
			for (String replacementCourse : replacements) {
				this.replacements.add(replacementCourse);
			}
		}
		
		else {
			this.replacements = new ArrayList<String>(); 
		}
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
	
	/* Example: 
	 * Going off of "Default Configuration" file provided in Project Resources we have:
	 * CourseNum: PHYS*  	Area: SCI 		Replacements = [ASTR*, ASPC*...]
	 * 
	 * Suppose otherCourseNum = "ASTR1101", is this course allowed as a replacement for this config rule?
	 * We need it to return true because it'd match the PHYS* config rule 
	 * This also works when trying to match AREAs
	 */
	
	
	public boolean isReplacement(String otherCourseNum) {
		
		boolean result = false;
		
		for (int i = 0; i < replacements.size(); i++) {
			String replacementName = replacements.get(i);
			
			if (replacementName.endsWith("*")){
				String prefix = replacementName.substring(0, replacementName.length()-1);
				
				if (otherCourseNum.startsWith(prefix)) {
					result = true; 
				}
			}
			
			else if (otherCourseNum.equals(replacementName)) {
				result = true; 
			}
			
		}
		
		return result; 
	}
	
	@Override
	public String toString() {
		return "CourseConfig { Course Name: " + courseNum + ", Area= " + area + ", Replacements = " + replacements + "}";
	}

	@Override
	public int hashCode() {
		return Objects.hash(area, courseNum, replacements);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		CourseConfig other = (CourseConfig) obj;
		return Objects.equals(area, other.area) && Objects.equals(courseNum, other.courseNum)
				&& Objects.equals(replacements, other.replacements);
	}
	
	
	
	
}
	