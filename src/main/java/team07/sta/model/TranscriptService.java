package team07.sta.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.io.File;

public class TranscriptService {
	
	//Loading Transcripts
	public ArrayList<Transcript> loadTranscripts(TranscriptReader reader, File folder){
		return reader.readTranscript(folder);
	}
	
	//Count Total Transcripts 
	public int countTranscript(ArrayList<Transcript> transcript) {
		if(transcript == null) {
			return 0;
		}
		else {
			return transcript.size();
		}
	}
	
	//removing repeated courses and keeping only the last attempt
	public ArrayList<Course> handelRepeatedCourses(ArrayList<Course> courses){
		HashMap<String, Course> map = new HashMap<String, Course>();

        for (Course c : courses) {
            map.put(c.getCourseNum().toUpperCase(), c); // last attempt overwrites
        }

        return new ArrayList<Course>(map.values());
	}
	
	//Count Grades using HashMap
	public HashMap<String, Integer> countGrades(ArrayList<Transcript> transcript) {
		HashMap<String, Integer> gradeCount = new HashMap<String, Integer>();
		for (Transcript t : transcript) {
			ArrayList<Course> filtered = handelRepeatedCourses(t.getCourseList());
			
			for(Course c : filtered) {
				String grades = c.getLetterGrade();
				 gradeCount.put(grades, gradeCount.getOrDefault(grades, 0) + 1);
			}
		}
		return gradeCount;
		
	}
	
	//Calculating Cohort stats
	public HashMap<String, Integer> calculateCohortStats(ArrayList<Transcript> transcripts, Integer year) {
		int transcriptCount = 0;
        int courseCount = 0;
        int transferCount = 0;
        int coopCount = 0;

        for (Transcript t : transcripts) {

            // Apply year filter if needed
            if (year != null && t.getStartYear() != year) {
                continue;
            }

            transcriptCount++;
            transferCount += t.getTransfers();
            coopCount += t.getCountCoops();

            ArrayList<Course> cleanCourses = handelRepeatedCourses(t.getCourseList());
            courseCount += cleanCourses.size();
        }

        HashMap<String, Integer> stats = new HashMap<String, Integer>();
        stats.put("transcripts", transcriptCount);
        stats.put("courses", courseCount);
        stats.put("transfers", transferCount);
        stats.put("coops", coopCount);
        stats.put("eng1start", countEngStudent(transcripts, year));
        
        return stats;
	}
	
	public int countEngStudent(ArrayList<Transcript> transcripts, Integer year) {
	    int count = 0;

	    for (Transcript t : transcripts) {

	        if (year != null && t.getStartYear() != year) {
	            continue;
	        }

	        //boolean found = false;

	        for (Course c : t.getCourseList()) {
	            String flag = c.getTransferFlags();
	            if ("ENG-1".equalsIgnoreCase(flag != null ? flag.trim() : null)) {
	                count++;
	                break;
	            }
	        }
	       
	    }
	    return count;
	}
	
}
