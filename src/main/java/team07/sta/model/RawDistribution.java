package team07.sta.model;

/*
 * Represents the class that will hold the counts for raw distributions for one course. 
 * Contributing Author: Fariha Mahmood 3786179 (juupeep).
 */

import java.util.ArrayList;

public class RawDistribution extends Distribution{
	
	public RawDistribution(String key, ProgramConfiguration config) {
		super("RAW", key.toUpperCase(), config);
	}
	
	@Override
	public void computeDistribution(ArrayList<Transcript> transcripts) {
		CourseConfig found = config.getConfigForCourse(key);
		for(Transcript t : transcripts) {
			for(Course c : t.getCourseList()) {
				
				if(c.getCourseNum().toUpperCase().equals(key)) {
					String level = bin(c.getLetterGrade());
					increment(level);
				}
				//Matches to see if the replacements are equal to the key.
				for(String replac : found.getReplacements()) {
					if(c.getCourseNum().toUpperCase().equals(replac.toUpperCase())) {
						String level = bin(c.getLetterGrade());
						increment(level);
					}
				}
			}
		}
	}


}



