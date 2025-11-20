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
	
	private static final String CONFIG_PATH = "src/test/java/team07/sta/dataaccess/Default Configuration.xlsx";
	private ConfigurationReader reader; 
	
	@BeforeEach
	void test() {
		reader = new ConfigurationReader();
		
	}	
	
	// -- Basic ProgramConfiguration Set Up --
	@Test 
	void testReadConfigurationBuildsProgramConfiguration1() throws IOException{
		ProgramConfiguration pc = reader.readConfiguration(CONFIG_PATH);
		assertNotNull(pc);
	}
	
	@Test 
	void testReadConfigurationBuildsProgramConfiguration2() throws IOException{
		ProgramConfiguration pc = reader.readConfiguration(CONFIG_PATH);
		assertNotNull(pc.getSchema());
	}
	
	@Test 
	void testReadConfigurationBuildsProgramConfiguration3() throws IOException{
		ProgramConfiguration pc = reader.readConfiguration(CONFIG_PATH);
		assertFalse(pc.getCourseConfigs().isEmpty());
	}
	
	@Test
	void testCourseConfigHasAtleast10Entries() {
		ProgramConfiguration pc = reader.readConfiguration(CONFIG_PATH);
		assertTrue(pc.getCourseConfigs().size()>=10);
	}
	
	//-- Specific Config Rows from DefaultConfigurationFile.xlsx --
	
	@Test
	void testDefaultConfigurationContainsPHYSWildcard() {
		
		ProgramConfiguration pc = reader.readConfiguration(CONFIG_PATH);
		
		boolean found = false;
		
		for (CourseConfig cfg : pc.getCourseConfigs()) {
			
			if("PHYS*".equals(cfg.getCourseNum())) {
				found = true;
				break;
			}
			
		}
		
		assertTrue(found);
		
	}
	
	@Test
	void testPHYSWildcardAreaIsSci() {
		
		ProgramConfiguration pc = reader.readConfiguration(CONFIG_PATH);
		
		String area = null;
		
		for (CourseConfig cfg: pc.getCourseConfigs()) {
			if("PHYS*".equals(cfg.getCourseNum())) {
				area = cfg.getArea();
				break;
			}
		}
		
		assertEquals("SCI", area);
	}
	
	@Test
	void testPHYSWildcardHasReplacements() {
		ProgramConfiguration pc = reader.readConfiguration(CONFIG_PATH);
		
		int size = 0;
		
		for (CourseConfig cfg: pc.getCourseConfigs()) {
			if("PHYS*".equals(cfg.getCourseNum())) {
				size = cfg.getReplacements().size();
				break;
			}
		}
		
		assertEquals(size, 6);
	}
}
