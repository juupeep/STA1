package team07.sta.dataaccess;

//Contributing Authors: Alfarzana Siddique[n7kqy]

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import team07.sta.model.CourseConfig;
import team07.sta.model.ProgramConfiguration;

class ConfigurationReaderTest {
	
	private static final String CONFIG_PATH = "src/test/java/team07/sta/dataacess/Default Configuration.xlsx";
	private ConfigurationReader reader; 
	
	@BeforeEach
	void test() {
		reader = new ConfigurationReader();
		
	}
	
	@Test 
	void testReadConfigurationBuildsProgramConfiguration1() throws IOException{
		
		ProgramConfiguration pc = reader.readConfiguration(CONFIG_PATH);
		assertNotNull(pc.getSchema());
	}
	
	@Test 
	void testReadConfigurationBuildsProgramConfiguration2() throws IOException{
		
		ProgramConfiguration pc = reader.readConfiguration(CONFIG_PATH);
		assertFalse(pc.getCourseConfigs().isEmpty());
	}


}
