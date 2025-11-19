package team07.sta.model;

//Contributing Authors: Alfarzana Siddique (n7kqy)


import static org.junit.jupiter.api.Assertions.*;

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
	void testGetConfigForWildCard() {
		CourseConfig wildcard = new CourseConfig("PHYS*", "SCI");
		pc.addCourseConfig(wildcard);
		
		CourseConfig result = pc.getConfigForCourse("PHYS2593");
		assertSame(wildcard, result);
	}
	
	@Test
	void testGetCourseConfigForReplacementCourse() {
		
		CourseConfig config = new CourseConfig("ECE2021", "CSE", "CS1073");
		pc.addCourseConfig(config);
		
		CourseConfig result = pc.getConfigForCourse("CS1073");
		
		assertSame(config, result);
	}
	
	@Test
	void testPriorityCaseGetCourseConfigFor() {
		
		//Replacement match takes priority over wildcard match 
		
		CourseConfig wildcard = new CourseConfig("PHYS*", "SCI");
		CourseConfig config = new CourseConfig("ECE2021", "CSE", "PHYS1081");
		
		pc.addCourseConfig(wildcard);
		pc.addCourseConfig(config);
		
		CourseConfig result = pc.getConfigForCourse("PHYS1081");
		
		assertSame(config, result);
	}
	
	@Test
	void testPriorityCase2GetCourseConfigFor() {
		
		//Replacement match takes priority over wildcard match 
		
		CourseConfig wildcard = new CourseConfig("PHYS*", "SCI");
		CourseConfig config = new CourseConfig("PHYS1*", "SCI");
		
		pc.addCourseConfig(wildcard);
		pc.addCourseConfig(config);
		
		CourseConfig result = pc.getConfigForCourse("PHYS1081");
		
		assertSame(config, result);
	}
	
	@Test
	void testReturnNullWhenGetCourseConfigForNotFound() {
		pc.addCourseConfig(new CourseConfig("CS*", "OTHER"));
		pc.addCourseConfig(new CourseConfig("CS1073", "FUNDAMENTAL"));
		pc.addCourseConfig(new CourseConfig("ECE2021", "CSE", "CS1073"));
		
		CourseConfig result = pc.getConfigForCourse("MATH1503");
		
		assertNull(result);
	}
}
