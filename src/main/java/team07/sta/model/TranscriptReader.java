package team07.sta.model;

import java.io.File;
import java.util.ArrayList;

public interface TranscriptReader {

	public ArrayList<Transcript> readTranscript(File folder);

}
