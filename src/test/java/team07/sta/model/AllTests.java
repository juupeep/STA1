package team07.sta.model;

/*
 * JUnit All Testing for all the classes in the domain model. 
 * Contributing Author: Fariha Mahmood 3786179 (juupeep).
 */

import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SelectClasses;

@Suite
@SelectClasses({CourseConfigTest.class, CourseTest.class, 
	DistributionSchemaTest.class, DistributionTest.class, ProgramConfigurationTest.class, TestTranscript.class})
public class AllTests {

}
