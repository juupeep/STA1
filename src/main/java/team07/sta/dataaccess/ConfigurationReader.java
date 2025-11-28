package team07.sta.dataaccess;

import team07.sta.model.ProgramConfiguration;

public interface ConfigurationReader {
	public ProgramConfiguration readConfiguration(String filePath); 
}
