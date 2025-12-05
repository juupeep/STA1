package team07.sta.dataaccess;

//Contributing Authors: Areebah Ahmed 

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.ArrayList;

import team07.sta.model.Transcript;
import team07.sta.model.TranscriptReader;
import team07.sta.model.Course;

public class TranscriptReaderTest {

    //Testing if we can read a folder of CSV files
    @Test
    public void testCanReadCsvFiles() {
        File folder = new File("src/test/java/team07/sta/dataaccess/ExampleTranscripts");

        TranscriptReader reader = new CSVTranscriptReader();
        ArrayList<Transcript> transcripts = reader.readTranscript(folder);

        assertTrue(transcripts.size() > 0);
    }

    //Testing if CSV rows converted into Course objects
    @Test
    public void testRowsConvertToCourseObjects() {
        File folder = new File("src/test/java/team07/sta/dataaccess/ExampleTranscripts");

        TranscriptReader reader = new CSVTranscriptReader();
        ArrayList<Transcript> transcripts = reader.readTranscript(folder);

        Transcript t = transcripts.get(0);
        Course c = t.getCourseList().get(0);

        assertNotNull(c.getCourseNum());
        assertNotNull(c.getTitle());
        assertTrue(c.getCreditHours() > 0);
    }

    //Testing if ReadTranscript produces Transcript objects
        @Test
    public void testBuildsTranscriptObjects() {
        File folder = new File("src/test/java/team07/sta/dataaccess/ExampleTranscripts");

        TranscriptReader reader = new CSVTranscriptReader();
        ArrayList<Transcript> transcripts = reader.readTranscript(folder);

        Transcript t = transcripts.get(0);

        assertNotNull(t);
        assertTrue(t.getCourseList().size() > 0);
    }
}
