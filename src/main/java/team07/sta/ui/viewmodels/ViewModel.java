package team07.sta.ui.viewmodels;

//Contributing Authors: Alfarzana Siddique [als]

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

//this import needs to be updated when the transcript reader interface packaging is fixed
import team07.sta.dataaccess.TranscriptReader;
import team07.sta.model.ConfigurationReader;

import team07.sta.model.DistributionService;
import team07.sta.model.ProgramConfiguration; 
import team07.sta.model.Transcript; 

public class ViewModel {
	
	private final StringProperty activeScreen = new SimpleStringProperty("Home");
	
	private ProgramConfiguration programConfig; 
	private ArrayList<Transcript> transcripts; 
	private DistributionService distService; 
	
	private final StringProperty configLabel = new SimpleStringProperty("No config loaded");
	private final StringProperty cohortLabel = new SimpleStringProperty("No cohort selected");
	
	//Main class passes in XLSXConfigurationReader Object
	private final ConfigurationReader configReader;
	
	//Main class passes in CSVTranscriptReader Object
	private final TranscriptReader transcriptReader;
	
	public ViewModel(ConfigurationReader configReader, TranscriptReader transcriptReader) {
		this.transcripts = new ArrayList<Transcript>();
		
		this.configReader = configReader; 
		this.transcriptReader = transcriptReader;
		
	}
	
	
	//-- Navigating the Screen --
	public StringProperty activeScreenProperty() {
		return activeScreen;
	}
		
	public void goTo(String screenName) {
		activeScreen.set(screenName);
	}
	
	// -- Loading Configuration File --
	public void loadConfiguration(File file) throws IOException{
				
		programConfig = configReader.readConfiguration(file.getAbsolutePath());
		configLabel.set("Config: " + file.getName());
		
		rebuildDistributionService();
		
	}
	
	public void loadDefaultConfiguration() {
		
		programConfig = configReader.readConfiguration(null);
		
		configLabel.set("Config: Default Configuration");
		
		rebuildDistributionService();
		
	}
	
	// -- Loading Transcripts from a Specific Cohort -- 
	public void loadTranscriptFolder(File folder) {
		transcripts = transcriptReader.readTranscript(folder);
		cohortLabel.set("Cohort: " + folder.getName());
		rebuildDistributionService();
	}
	
	// -- Helper Methods -- 
	public void rebuildDistributionService() {
		if (programConfig != null && transcripts != null) {
			distService = new DistributionService (programConfig, transcripts);
		}
	}
	
	public DistributionService getDistributionService() {
		return distService; 
	}
	
	public StringProperty getConfigLabelProperty() {
		return configLabel;
	}
	
	public StringProperty cohortLabelProperty() {
		return cohortLabel; 
	}
	
 }
