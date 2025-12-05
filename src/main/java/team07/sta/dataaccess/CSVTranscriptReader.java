package team07.sta.dataaccess;

//Contributing Author : Areebah Ahmed (ara) 

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

import team07.sta.model.Transcript;
import team07.sta.model.TranscriptReader;
import team07.sta.model.Course;

public class CSVTranscriptReader implements TranscriptReader {
	
	public ArrayList<Transcript> readTranscript(File folder){
		
		//ArrayList to store all the transcripts
		ArrayList<Transcript> transcripts = new ArrayList<Transcript>();
		
		
		//Take only .csv files from the folder
		File[] files = folder.listFiles((dir ,name) -> 
			name.toLowerCase().endsWith(".csv")
		);
		
		  for(File file: files ) { 
			  
			//Arraylist to store all the course objects	
			ArrayList<Course> courses = new ArrayList<Course>();  
		
			try(Scanner scan = new Scanner(file)) {
		        while(scan.hasNextLine()) {
		        	// reads the current line and removes spaces
		        	String current = scan.nextLine().trim();
		        	
		        	if(current.isEmpty()) {
		        		continue;
		        	}
		        	
		        	// split the lines using commas
		        	String[] token = current.split(",");
		        	
		        	//if a line has less than 6 columns skip it
		        	if (token.length < 6) {
                        System.out.println("Skipping invalid line (less than 6 columns): " + current);
                        continue;
                    }
		        	String term = token[0].trim();
		        	String campus =token[1].trim();
		        	String CourseNum = token[2].trim();
		        	String title = token[3].trim();
		        	String letterGrade = token[4].trim();
		        	// parsing credit hours from String to integer
		        	int creditHours;
		        	try {
	                        creditHours = Integer.parseInt(token[5].trim());
	                    } catch (NumberFormatException e) {
	                        System.out.println("Skipping line with invalid credit hours: " + current);
	                        continue;
	                    }
		        	String transferFlags;
		        	
		        	// if the token has 7 columns take the flag value and if not the set to empty String
					if (token.length == 7) {
						transferFlags = token[6].trim();
					}
					else {
						transferFlags = "";
					}
					// create a new course object from the data we tokenized 
		        	Course course = new Course (term, campus, CourseNum, title, letterGrade, creditHours, transferFlags);
		        	
		        	// add the course objects to the ArrayList 
		        	courses.add(course);
		        	
		        }
			}
		
			catch(FileNotFoundException e) {
				System.out.println("Couldn't find the file");
			}
			
			// Creating transcript objects
			Transcript transcript = new Transcript(courses);
            // adding them to Transcript ArrayList
			transcripts.add(transcript);
			 
		  }
		    return transcripts;
	}
  

}
