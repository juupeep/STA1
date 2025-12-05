package team07.sta.ui.viewmodels;

//Contributing Authors: Alfarzana Siddique [als]

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import team07.sta.model.TranscriptReader;
import team07.sta.model.TranscriptService;
import team07.sta.model.ConfigurationReader;

import team07.sta.model.DistributionService;
import team07.sta.model.ProgramConfiguration; 
import team07.sta.model.Transcript;


public class MainViewModel {
	
	private final StringProperty activeScreen = new SimpleStringProperty("Home");
	
	//current loaded program configuration
	private ProgramConfiguration programConfig; 
	
	//current selected cohort
	private ArrayList<Transcript> transcripts; 
	private File transcriptFolder;
	
	//provides raw + area distribution calculations
	private DistributionService distService; 
	
	//provides transcript parsing
	private TranscriptService transcriptService;
	
	//Main class passes in XLSXConfigurationReader Object
	private final ConfigurationReader configReader;
	
	//Main class passes in CSVTranscriptReader Object
	private final TranscriptReader transcriptReader;
	
	//UI purposes: display which cohort + config is selected
	private final StringProperty configLabel = new SimpleStringProperty("No config loaded");
	private final StringProperty cohortLabel = new SimpleStringProperty("No cohort selected");
	
	public MainViewModel(ConfigurationReader configReader, TranscriptReader transcriptReader) {
		this.transcripts = new ArrayList<Transcript>();
		
		this.configReader = configReader; 
		this.transcriptReader = transcriptReader;
		
		this.transcriptService = new TranscriptService();
		
	}
	
	//Loading Configuration File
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
	
	//Loading Transcripts from a Specific Cohort
	public void loadTranscriptFolder(File folder) {
		this.transcriptFolder = folder; 
		
		this.transcripts = transcriptService.loadTranscripts(transcriptReader, folder);
		
		cohortLabel.set("Cohort :" + folder.getName());
		
		rebuildDistributionService();
	}
	
	// Need this to refresh the DistributionService object anytime a new configuration is loaded
	// or if a different transcript cohort is selected
	public void rebuildDistributionService() {
		if (programConfig != null && transcripts != null) {
			distService = new DistributionService (programConfig, transcripts);
		}
	}
	
	//Navigating the screen: different screens exist for 
	// 1. transcript upload (home)
	// 2. generating cohort stats 
	// 3. generating distributions etc..
	public StringProperty activeScreenProperty() {
		return activeScreen;
	}
			
	public String getActiveScreen() {
		return activeScreen.get();
	}
	
	public void goTo(String screenName) {
		activeScreen.set(screenName);
	}
	
	public ArrayList<Transcript> getTranscripts(){
		return new ArrayList<Transcript> (transcripts);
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
