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
	
	public double getGradePoint(String letter) {
		switch(letter){
		case "A+":
			return 4.3;
		case "A": 
			return 4.0;
		case "A-":
			return 3.7;
		case "B+":
			return 3.3;
		case "B": 
			return 3.0;
		case "B-":
			return 2.7;
		case "C+": 
			return 2.3;
		case "C":
			return 2.0;
		case "D":
			return 1.0;
		default:
			return 0.0;
		}
	}
	
	public String getLetterGrade(double GPA) {
		if(GPA >= 4.15) {
			return "A+";
		}
		if(GPA >= 3.85) {
			return "A";
		}
		if(GPA >= 3.5) {
			return "A-";
		}
		if(GPA >= 3.15) {
			return "B+";
		}
		if(GPA >= 2.85) {
			return "B";
		}
		if(GPA >= 2.5) {
			return "B-";
		}
		if(GPA >= 2.15) {
			return "C+";
		}
		if(GPA >= 1.85) {
			return "C";
		}
		if(GPA >= .5) {
			return "D";
		}
		return "F";
	}
	@Override
	public void computeDistribution(ArrayList<Transcript> transcripts) {
	    ArrayList<CourseConfig> list = config.getConfigsForArea(key);
	    for (Transcript t : transcripts) {

	        double totalWeighted = 0;
	        double totalCredits  = 0;
	       
	        //Collect matched courses once per course (avoids double-count if multiple configs match).
	        ArrayList<Course> matched = new ArrayList<>();
	        for (Course c : t.getCourseList()) {
	            boolean match = false;
	            for (CourseConfig courseConfig : list) {
	                String cfg = courseConfig.getCourseNum();
	                boolean cfgWildcard = cfg.endsWith("*");
	                String baseCfg = cfgWildcard ? cfg.replace("*", "") : cfg;

	                //Check main courseNum match.
	                if (cfgWildcard) {
	                    if (c.getCourseNum().startsWith(baseCfg)) {
	                        match = true;
	                    }
	                } else {
	                    if (c.getCourseNum().equals(baseCfg)) {
	                        match = true;
	                    }
	                }

	                //Check replacements for this courseConfig.
	                if (!match) {
	                    for (String repl : courseConfig.getReplacements()) {
	                        String replClean = repl.replace("*", "");
	                        if (cfgWildcard) {
	                            if (c.getCourseNum().startsWith(replClean)) {
	                                match = true;
	                            }
	                        } else {
	                            if (c.getCourseNum().equals(replClean)) {
	                                match = true;
	                            }
	                        }
	                        if (match) {
	                        	break;
	                        }
	                    }
	                }
	                //Found a matching config for this course; no need to check other configs.
	                if (match) {
	                	break; 
	                }
	            }
	            
	            if (match) {
	                //Add to matched list (one entry per course).
	                matched.add(c);
	            }
	        }


	        //Compute grade points.
	        for (Course mc : matched) {
	            double gp = getGradePoint(mc.getLetterGrade());
	            double credits = mc.getCreditHours();
	            totalWeighted += gp * credits;
	            totalCredits  += credits;
	        }

	        if (totalCredits > 0) {
	            double areaGPA = totalWeighted / totalCredits;
	            String areaLetter = getLetterGrade(areaGPA);
	            String level = bin(areaLetter);
	            increment(level);
	        } 
	    }
	}
}




