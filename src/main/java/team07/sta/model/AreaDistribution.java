package team07.sta.model;

/*
 * Represents the class that will hold the counts for area distribution for one area. 
 * Contributing Author: Fariha Mahmood 3786179 (juupeep).
 */

import java.util.ArrayList;

public class AreaDistribution extends Distribution{
	
	public AreaDistribution(String key, ProgramConfiguration config) {
		super("AREA", key.toUpperCase(), config);
	}
	
	@Override
	public void computeDistribution(ArrayList<Transcript> transcripts) {
		//List of course configurations that match the target area.
		ArrayList<CourseConfig> list = config.getConfigsForArea(key);
		
		for(CourseConfig courseConfig : list) {
			//If the courseNum ends with an *, the count will be treated differently.
			if(courseConfig.getCourseNum().endsWith("*")) {
				//Trim to remove the * for comparing reasons.
				String courseNum = courseConfig.getCourseNum().replace("*", "");
				for(Transcript t : transcripts) {
					for(Course c : t.getCourseList()) {
						//If the courseNum starts with that course, then count increments.
						if(c.getCourseNum().startsWith(courseNum)) {
							String level = bin(c.getLetterGrade());
							increment(level);
						}
						
						for(String replac : courseConfig.getReplacements()) {
							//Do the same for the replacement courses. 
							replac = replac.replace("*", "");
							if(c.getCourseNum().startsWith(replac)) {
								String level = bin(c.getLetterGrade());
								increment(level);
							}
						}
					}
				}
			}
			else {
				for(Transcript t : transcripts) {
					for(Course c : t.getCourseList()) {
						if(c.getCourseNum().equals(courseConfig.getCourseNum())) {
							String level = bin(c.getLetterGrade());
							increment(level);
						}
						for(String replac : courseConfig.getReplacements()) {
							if(c.getCourseNum().equals(replac)) {
								String level = bin(c.getLetterGrade());
								increment(level);
							}
						}
					}
				}
			}
		}
	}
	
}




