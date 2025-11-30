package team07.sta.dataaccess;

import team07.sta.model.Transcript;

import java.io.File;
import java.util.ArrayList;

public interface TranscriptReader {

	public ArrayList<Transcript> readTranscript(File folder);

}
