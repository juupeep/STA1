package team07.sta.dataaccess;

//Contributing Authors: Alfarzana Siddique[n7kqy]

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import team07.sta.model.CourseConfig;
import team07.sta.model.ProgramConfiguration;

class XLSXConfigurationReaderTest {
	
	private static final String CONFIG_PATH = "src/test/java/team07/sta/dataaccess/TestConfiguration.xlsx";
	private XLSXConfigurationReader reader; 
	
	@BeforeEach
	void test() {
		reader = new XLSXConfigurationReader();
		
	}	
	
	// -- Default Path when filePath is null --
	
	@Test 
	void testReadConfigurationUsesDefaultFilePathPcNotNull() {
		ProgramConfiguration pc = reader.readConfiguration(null);
		assertNotNull(pc);
	}
	
	@Test 
	void testReadConfigurationUsesDefaultFilePathConfigsNotEmpty() {
		ProgramConfiguration pc = reader.readConfiguration(null);
		assertFalse(pc.getCourseConfigs().isEmpty());
	}
	
	// -- Default Path when filePath is empty String --
	
	@Test
	void testReadConfigurationUsesDefaultPathWhenEmptyNotNullPc() {
		ProgramConfiguration pc = reader.readConfiguration("");
		assertNotNull(pc);
	}
	
	@Test 
	void testReadConfigurationUsesDefaultFilePathWhenEmptyConfigsNotEmpty() {
		ProgramConfiguration pc = reader.readConfiguration("");
		assertFalse(pc.getCourseConfigs().isEmpty());
	}
	
	// -- Basic ProgramConfiguration Set Up (with provided file path) --
	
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
	
	//-- Specific Config Rows from Default Configuration.xlsx --
	
	@Test 
	void testContainsCS1073Config() {
		ProgramConfiguration pc = reader.readConfiguration("");
		ArrayList<CourseConfig> configs = pc.getCourseConfigs();
		
		CourseConfig cs1073Config = null;
		
		for(CourseConfig cfg: configs) {
			if ("CS1073".equals(cfg.getCourseNum())) {
				cs1073Config = cfg; 
				break;
			}
		}
		
		assertNotNull(cs1073Config);
	}
	
	@Test 
	void testReplacementConfigForECE2711() {
		ProgramConfiguration pc = reader.readConfiguration(null);
		
		CourseConfig ece2711Config = null; 
		
		for(CourseConfig cfg : pc.getCourseConfigs()) {
			if("ECE2711".equals(cfg.getCourseNum())) {
				ece2711Config = cfg; 
				break; 
			}
		}
		
		ArrayList<String> replacements = ece2711Config.getReplacements();
		assertTrue(replacements.contains("ECE2701"));
		
	}
	
	
	
	//-- Specific Config Rows from TestConfiguration.xlsx --
	
	@Test
	void testTestConfigurationContainsBIOLWildcard() {
		
		ProgramConfiguration pc = reader.readConfiguration(CONFIG_PATH);
		
		boolean found = false;
		
		for (CourseConfig cfg : pc.getCourseConfigs()) {
			
			if("BIOL*".equals(cfg.getCourseNum())) {
				found = true;
				break;
			}
			
		}
		
		assertTrue(found);
		
	}
	
	@Test
	void testBIOLWildcardAreaIsSci() {
		
		ProgramConfiguration pc = reader.readConfiguration(CONFIG_PATH);
		
		String area = null;
		
		for (CourseConfig cfg: pc.getCourseConfigs()) {
			if("BIOL*".equals(cfg.getCourseNum())) {
				area = cfg.getArea();
				break;
			}
		}
		
		assertEquals("SCI", area);
	}
	
	@Test
	void testBIOLWildcardHasReplacements() {
		ProgramConfiguration pc = reader.readConfiguration(CONFIG_PATH);
		
		int size = 0;
		
		for (CourseConfig cfg: pc.getCourseConfigs()) {
			if("BIOL*".equals(cfg.getCourseNum())) {
				size = cfg.getReplacements().size();
				break;
			}
		}
		
		assertEquals(size, 11);
	}
	

}
