package team07.sta.model;

//Contributing Authors: Alfarzana Siddique (n7kqy)


import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProgramConfigurationTest {
	
	private ProgramConfiguration pc; 
	private DistributionSchema schema;
	
	@BeforeEach
	void setUp() {
		schema = new DistributionSchema();
		pc = new ProgramConfiguration(schema); 
		
	}
	
	@Test
	void testSchemaStorage() {
		assertSame(schema, pc.getSchema());
	}
	
	@Test
	void testAddCourseConfig() {
		pc.addCourseConfig(new CourseConfig("CS*", "OTHER"));
		pc.addCourseConfig(new CourseConfig("CS1073", "FUNDAMENTAL"));
		pc.addCourseConfig(new CourseConfig("ECE2021", "CSE", "CS1073"));
		
		assertEquals(3, pc.getCourseConfigs().size());
	}
	
	@Test 
	void testGetCourseConfigForReplacementCourse() {
		pc.addCourseConfig(new CourseConfig("CS*", "OTHER"));
		pc.addCourseConfig(new CourseConfig("CS1083", "FUNDAMENTAL"));
		pc.addCourseConfig(new CourseConfig("ECE2021", "CSE", "CS1073"));
		
		CourseConfig result = pc.getConfigForCourse("CS1073");
		CourseConfig cfg = new CourseConfig("ECE2021", "CSE", "CS1073");
		
		assertEquals(cfg, result); 
	}
	
	@Test 
	void testGetCourseConfigForCourse() {
		pc.addCourseConfig(new CourseConfig("CS*", "OTHER"));
		pc.addCourseConfig(new CourseConfig("CS1073", "FUNDAMENTAL"));
		pc.addCourseConfig(new CourseConfig("ECE2021", "CSE", "CS1073"));
		
		CourseConfig result = pc.getConfigForCourse("ECE2021");
		CourseConfig cfg = new CourseConfig("ECE2021", "CSE", "CS1073");
		
		assertEquals(cfg, result); 
	}
	
	
	@Test
	void testReturnNullWhenGetCourseConfigForNotFound() {
		pc.addCourseConfig(new CourseConfig("CS*", "OTHER"));
		pc.addCourseConfig(new CourseConfig("CS1073", "FUNDAMENTAL"));
		pc.addCourseConfig(new CourseConfig("ECE2021", "CSE", "CS1073"));
		
		CourseConfig result = pc.getConfigForCourse("MATH1503");
		
		assertNull(result);
	}
	
	@Test 
	void testGetConfigsForArea() {
		pc.addCourseConfig(new CourseConfig("PHYS*", "SCI"));
		pc.addCourseConfig(new CourseConfig("CS1073", "FUNDAMENTAL"));
		pc.addCourseConfig(new CourseConfig("ECE2021", "FUNDAMENTAL", "ECE2711"));
		
		ArrayList<CourseConfig> result = pc.getConfigsForArea("FUNDAMENTAL");
		
		ArrayList<CourseConfig> expected = new ArrayList<CourseConfig>();
		
		expected.add(new CourseConfig("CS1073", "FUNDAMENTAL"));
		expected.add(new CourseConfig("ECE2021", "FUNDAMENTAL", "ECE2711"));
		
		assertEquals(result, expected);
		
	}
	
	@Test 
	void testGetConfigsForAreaWildCard() {
		
		CourseConfig c1 = new CourseConfig("PHYS*", "SCI", "ASTR*", "BIO*");
		CourseConfig c2 = new CourseConfig("CS1073", "FUNDAMENTAL"); 
		CourseConfig c3 = new CourseConfig ("ESCI*", "SCI");
		CourseConfig c4 = new CourseConfig("CHEM1871", "SCI", "CHEM1008");
		CourseConfig c5 = new CourseConfig("ECE2021", "FUNDAMENTAL", "ECE2711");
		
		pc.addCourseConfig(c1);
		pc.addCourseConfig(c2);
		pc.addCourseConfig(c3);
		pc.addCourseConfig(c4);
		pc.addCourseConfig(c5);
		
		ArrayList<CourseConfig> expected = new ArrayList<CourseConfig>(); //c1,c3, c4
		expected.add(c1);
		expected.add(c3);
		expected.add(c4);
		
		ArrayList<CourseConfig> result = pc.getConfigsForArea("SCI");
		
		assertEquals(result, expected);
		
	}
}
