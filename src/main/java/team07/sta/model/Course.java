package team07.sta.model;

//Contributing Author : Areebah(ara) Adeeba(ada)

public class Course {
    //[ara] created fields and constructor 
	private String term;
    private String campus;
    private String courseNum;
    private String title;
    private String letterGrade;
    private int creditHours;
    private String transferFlags;
    
    //Constructor to create Course objects
    public Course(String term, String campus, String courseNum, String title, String letterGrade, int creditHours, String transferFlags) {
    	this.term = term;
    	this.campus = campus;
    	this.courseNum = courseNum;
    	this.title = title;
    	this.letterGrade = letterGrade;
    	this.creditHours = creditHours;
    	this.transferFlags = transferFlags;
    }
    
    //[ada]  adding getters and toString methods
    public String getTerm() {
    	return term;
    }
    
    public String getCampus() {
    	return campus;
    }
    
    public String getCourseNum() {
    	return courseNum;
    }
    
    public String getTitle() {
    	return title;
    }
    
    public String getLetterGrade() {
    	return letterGrade;
    }
    
    public int getCreditHours() {
    	return creditHours;
    }
    
    public String getTransferFlags() {
    	 return transferFlags;
    }
     
    public String stringTranscript() {
        return String.format("%s | %s | %s", term, campus, courseNum);
    }
    
    @Override
    public String toString() {
        return String.format("Course[%s - %s | %d credits | Grade=%s | Campus=%s | Term=%s | Transfer=%b]",
                courseNum, title, creditHours, letterGrade, campus, term, transferFlags );
    }
}

