package team07.sta.model;

//Contributing Author : Adeeba(ada)
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

 class TestTranscript {

	 /**
	  * Tests that the Transcript constructor correctly stores the idTag  and starts with an 
	  * empty internal course list, even if an initial course list is provided as input.
	 */
	 @Test
	 public void testConstructorAndGetters() {
	     // Create a dummy list (it will be ignored by the constructor)
	     ArrayList<Course> initialCourses = new ArrayList<Course>();
	     initialCourses.add(new Course("2021F", "FR", "CS2043", "Software Design", "A", 3, ""));

	     Transcript transcript = new Transcript(500.0, initialCourses);

	     assertEquals(500.0, transcript.getIdTag());

	     // The constructor ignores initialCourses, so courseList should start empty
	     assertTrue(transcript.getCourseList().isEmpty());
	 }

	
	//Tests that setIdTag changes the idTag value correctly
    @Test
    public void testSetIdTag() {
        Transcript transcript = new Transcript(2000.0, new ArrayList<Course>());
        
        transcript.setIdTag(3000.0);

        assertEquals(3000.0, transcript.getIdTag());
    }

    
    //Tests that addCourse properly adds a new course to the transcript.
    @Test
    public void testAddCourse() {
        Transcript transcript = new Transcript(1.0, new ArrayList<Course>());

        Course c = new Course("2021F", "FR", "CS2043", "Software Design", "A", 3, "");

        transcript.addCourse(c);

        assertEquals(1, transcript.getCourseList().size());
        assertEquals("CS2043", transcript.getCourseList().get(0).getCourseNum());
    }

    //Tests that getStartYear returns the earliest year from the list of course terms.
    @Test
    public void testGetStartYear() {
        Transcript transcript = new Transcript(10.0, new ArrayList<Course>());

        transcript.addCourse(new Course("2023W", "FR", "CS1000", "A", "A", 3, ""));
        transcript.addCourse(new Course("2021F", "FR", "CS2000", "B", "B", 3, ""));
        transcript.addCourse(new Course("2022F", "FR", "CS3000", "C", "C", 3, ""));

        assertEquals(2021, transcript.getStartYear());
    }

    
     //Tests that getTransfers counts how many courses have a non-empty transfer flag.
    @Test
    public void testGetTransfers() {
        Transcript transcript = new Transcript(20.0, new ArrayList<Course>());

        transcript.addCourse(new Course("2021F", "FR", "CS1000", "A", "A", 3, ""));
        transcript.addCourse(new Course("2021F", "FR", "CS2000", "B", "B", 3, "T"));
        transcript.addCourse(new Course("2021F", "FR", "CS3000", "C", "C", 3, "TRANSFER"));

        assertEquals(2, transcript.getTransfers());
    }

    
     //Tests that getCampus returns the uppercase value of the first valid campus found.
    @Test
    public void testGetCampus() {
        Transcript transcript = new Transcript(30.0, new ArrayList<Course>());

        transcript.addCourse(new Course("2021F", "fr", "CS2043", "Title", "A", 3, ""));

        assertEquals("FR", transcript.getCampus());
    }

    
    //Tests that getCountCoops correctly identifies courses where the title contains "CO-OP WORK TERM".
    @Test
    public void testGetCountCoops() {
        Transcript transcript = new Transcript(40.0, new ArrayList<Course>());

        transcript.addCourse(new Course("2021F", "FR", "CS4000", "CO-OP WORK TERM I", "P", 0, ""));
        transcript.addCourse(new Course("2021F", "FR", "CS3000", "Regular Course", "A", 3, ""));

        assertEquals(1, transcript.getCountCoops());
    }
    
    
    //Simple test to ensure that toString() is correctly 
    @Test
    public void testToString() {
        Transcript transcript = new Transcript(100.0, new ArrayList<Course>());

        transcript.addCourse(
            new Course("2021F", "FR", "CS2043", "Software Design", "A", 3, "")
        );

        String output = transcript.toString();

        // Check that output is not empty using assertTrue
        assertNotNull(output);
        assertFalse(output.isEmpty());
    }
    
    
}
