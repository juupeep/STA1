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

    @Test
    public void testConstructorAndGetters() {
    	// created a Course instance using the defined constants.
        Course course = new Course(TERM, CAMPUS, COURSE_NUM, TITLE, LETTER_GRADE, CREDIT_HOURS, TRANSFER_FLAGS);

        //verify that each getter returns the correct value passed to the constructor.
        assertEquals(TERM, course.getTerm());
        assertEquals(CAMPUS, course.getCampus());
        assertEquals(COURSE_NUM, course.getCourseNum());
        assertEquals(TITLE, course.getTitle());
        assertEquals(LETTER_GRADE, course.getLetterGrade());
        assertEquals(CREDIT_HOURS, course.getCreditHours());
        assertEquals(TRANSFER_FLAGS, course.getTransferFlags());
    }

    @Test
    public void testEmptyTransferFlags() {
    	//creates a course object with an empty string for transfer flags.
        Course course = new Course("2020W", "SJ", "MATH1013", "Calculus", "B+", 4, "");
        
        //validates that an empty flag is stored correctly.
        assertEquals("", course.getTransferFlags());
    }

    @Test
    public void testStringTranscriptFormatsCorrectly() {
        Course course = new Course(TERM, CAMPUS, COURSE_NUM, TITLE, LETTER_GRADE, CREDIT_HOURS, TRANSFER_FLAGS);

        //validates that the stringTranscript() method formats the output correctly.
        String expected = String.format("%s | %s | %s", TERM, CAMPUS, COURSE_NUM);

        assertEquals(expected, course.stringTranscript());
    }
	
}
