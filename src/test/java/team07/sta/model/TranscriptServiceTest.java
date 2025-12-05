package team07.sta.model;

import org.junit.Before;
import org.junit.Test;
import java.util.ArrayList;
import java.util.HashMap;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class TranscriptServiceTest {

    private TranscriptService analyzer;
    private Transcript t1;
    private Transcript t2;

    @Before
    public void setUp() {
        analyzer = new TranscriptService();

        // -------- Transcript 1 --------
        ArrayList<Course> c1 = new ArrayList<Course>();
        c1.add(new Course("2019FA", "SJ", "CS1001", "Intro", "A", 3, ""));
        c1.add(new Course("2020WI", "SJ", "CS1001", "Intro", "B", 3, "")); 
        c1.add(new Course("2020WI", "SJ", "MATH1013", "Calc", "C", 3, "T")); 
        c1.add(new Course("2020FA", "SJ", "COOP1000", "Co-op Work Term", "P", 0, ""));
        t1 = new Transcript(c1);

        // -------- Transcript 2 --------
        ArrayList<Course> c2 = new ArrayList<Course>();
        c2.add(new Course("2020FA", "SJ", "CS2003", "Data Structures", "A", 3, ""));
        c2.add(new Course("2021WI", "SJ", "CS2003", "Data Structures", "A-", 3, ""));
        c2.add(new Course("2021FA", "SJ", "ENGL1101", "English", "B", 3, ""));
        t2 = new Transcript(c2);
    }
    
    // Testing handleRepeatedCourses()
    @Test
    public void testHandelRepeatedCourses() {
        ArrayList<Course> list = t1.getCourseList();
        ArrayList<Course> filtered = analyzer.handelRepeatedCourses(list);

        assertEquals(3, filtered.size());
        boolean hasLatest = false;

        for (Course c : filtered) {
            if (c.getCourseNum().equals("CS1001") &&
                c.getLetterGrade().equals("B")) {
                hasLatest = true;
            }
        }

        assertTrue(hasLatest);
    }

    // Testing countTranscripts()
    @Test
    public void testCountTranscripts() {
        ArrayList<Transcript> list = new ArrayList<Transcript>();
        list.add(t1);
        list.add(t2);

        assertEquals(2, analyzer.countTranscript(list));
    }
    //Testing countGrades()
    @Test
    public void testCountGrades() {
        ArrayList<Transcript> list = new ArrayList<Transcript>();
        list.add(t1);
        list.add(t2);

        HashMap<String, Integer> grades = analyzer.countGrades(list);

        assertEquals(Integer.valueOf(2), grades.get("B"));  
        assertEquals(Integer.valueOf(1), grades.get("C"));
        assertEquals(Integer.valueOf(1), grades.get("P"));
        assertEquals(Integer.valueOf(1), grades.get("A-"));
    }

    // Testing getCohortStats() - ALL YEARS
    @Test
    public void testCalculateCohortStatsAllYears() {
        ArrayList<Transcript> list = new ArrayList<Transcript>();
        list.add(t1);
        list.add(t2);

        HashMap<String, Integer> stats = analyzer.calculateCohortStats(list, null);

        assertEquals(Integer.valueOf(2), stats.get("transcripts"));
        assertEquals(Integer.valueOf(5), stats.get("courses"));
        assertEquals(Integer.valueOf(1), stats.get("transfers"));
        assertEquals(Integer.valueOf(1), stats.get("coops"));
    }
    
    //Testing cohortStats() - Filtered by year
    @Test
    public void testCalculateCohortStatsFilteredYear() {
        ArrayList<Transcript> list = new ArrayList<Transcript>();
        list.add(t1);
        list.add(t2);

        HashMap<String, Integer> stats = analyzer.calculateCohortStats(list, 2019);

        assertEquals(Integer.valueOf(1), stats.get("transcripts"));
        assertEquals(Integer.valueOf(3), stats.get("courses"));
        assertEquals(Integer.valueOf(1), stats.get("transfers"));
        assertEquals(Integer.valueOf(1), stats.get("coops"));
    }
    
    // Testing countEngStudent()
    @Test
    public void testCountEngStudent() {
        
        t1.addCourse(
                new Course("2019FA", "SJ", "ENG001", "ENG 1 Start", "P", 0, "ENG-1")
        );


        ArrayList<Transcript> list = new ArrayList<Transcript>();
        list.add(t1);
        list.add(t2);

        int count = analyzer.countEngStudent(list, null);

        assertEquals(1, count);  // Only t1 should count
    }
}

