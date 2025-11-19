package team07.sta.model;

//Contributing Author : Adeeba(ada)

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CourseTest {
	private static final String TERM = "2021F";
    private static final String CAMPUS = "FR";
    private static final String COURSE_NUM = "CS2043";
    private static final String TITLE = "Software Design";
    private static final String LETTER_GRADE = "A";
    private static final int CREDIT_HOURS = 3;
    private static final String TRANSFER_FLAGS = "T";
   
    //Test to see if the getTerm method is working correctly
    @Test
    public void testGetTerm() {
    	// created a Course instance using the defined constants 
        Course course = new Course(TERM, CAMPUS, COURSE_NUM, TITLE, LETTER_GRADE, CREDIT_HOURS, TRANSFER_FLAGS);
        assertEquals(TERM, course.getTerm());
    }

  //Test to see if the getCampus method is working correctly
    @Test
    public void testGetCampus() {
    	Course course = new Course(TERM, CAMPUS, COURSE_NUM, TITLE, LETTER_GRADE, CREDIT_HOURS, TRANSFER_FLAGS);
    	assertEquals(CAMPUS, course.getCampus());
    }
    
  //Test to see if the getCourseNum method is working correctly
    @Test
    public void testGetCourseNum() {
    	Course course = new Course(TERM, CAMPUS, COURSE_NUM, TITLE, LETTER_GRADE, CREDIT_HOURS, TRANSFER_FLAGS);
    	 assertEquals(COURSE_NUM, course.getCourseNum());
    }
    
  //Test to see if the getTitle method is working correctly
    @Test
    public void testGetTitle() {
    	Course course = new Course(TERM, CAMPUS, COURSE_NUM, TITLE, LETTER_GRADE, CREDIT_HOURS, TRANSFER_FLAGS);
    	assertEquals(TITLE, course.getTitle());
    }
    
  //Test to see if the getLetterGrade method is working correctly
    @Test
    public void testGetLetterGrade() {
    	Course course = new Course(TERM, CAMPUS, COURSE_NUM, TITLE, LETTER_GRADE, CREDIT_HOURS, TRANSFER_FLAGS);
    	assertEquals(LETTER_GRADE, course.getLetterGrade());
    }
    
  //Test to see if the getCreditHours method is working correctly
    @Test
    public void testGetCreditHours() {
    	Course course = new Course(TERM, CAMPUS, COURSE_NUM, TITLE, LETTER_GRADE, CREDIT_HOURS, TRANSFER_FLAGS);
    	assertEquals(CREDIT_HOURS, course.getCreditHours());
    }
    
    //Test to see if the getTransferFlags method is working correctly
    @Test
    public void testGetTransferFlags() {
    	Course course = new Course(TERM, CAMPUS, COURSE_NUM, TITLE, LETTER_GRADE, CREDIT_HOURS, TRANSFER_FLAGS);
    	assertEquals(TRANSFER_FLAGS, course.getTransferFlags());
    }
    
    //Test to confirm that an empty flag is stored correctly
    @Test
    public void testEmptyTransferFlags() {
    	//creates a course object with an empty string for transfer flags.
        Course course = new Course("2020W", "SJ", "MATH1013", "Calculus", "B+", 4, "");
        assertEquals("", course.getTransferFlags());
    }

    //Test to confirm the stringTranscript() method formats the output correctly
    @Test
    public void testStringTranscriptFormatsCorrectly() {
        Course course = new Course(TERM, CAMPUS, COURSE_NUM, TITLE, LETTER_GRADE, CREDIT_HOURS, TRANSFER_FLAGS);
        String expected = String.format("%s | %s | %s", TERM, CAMPUS, COURSE_NUM);

        assertEquals(expected, course.stringTranscript());
    }
	
}
