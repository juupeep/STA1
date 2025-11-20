package team07.sta.model;

import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SelectClasses;

@Suite
@SelectClasses({CourseConfigTest.class, CourseTest.class, 
	DistributionSchemaTest.class, DistributionTest.class, ProgramConfigurationTest.class, TestTranscript.class})
public class AllTests {

}



