package team07.sta.model;

/*
 * JUnit Testing Cases for the Distribution classes (includes the RawDistribution and AreaDistribution classes). 
 * Contributing Author: Fariha Mahmood 3786179 (juupeep).
 */

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class DistributionTest {
	
	private DistributionSchema schema;
	private ProgramConfiguration config;
	private CourseConfig courseConfig1;
	private CourseConfig courseConfig2;
	private CourseConfig courseConfig3;
	private CourseConfig courseConfig4;
	private CourseConfig courseConfig5;
	private ArrayList<Transcript> list;
	
	@BeforeEach
	void setUp() {
		schema = new DistributionSchema();
		courseConfig1 = new CourseConfig("CS3873", "SPECIALIZED", "ECE4803");
		courseConfig2 = new CourseConfig("ECE3221", "SPECIALIZED");
		courseConfig3 = new CourseConfig("ECE*", "SWE", "CS*");
		courseConfig4 = new CourseConfig("MATH1003", "FUNDAMENTAL");
		String[] arr = {"CS3873", "ECE4803"};
		courseConfig5 = new CourseConfig("MATH1503", "FUNDAMENTAL", new ArrayList<String>(Arrays.asList(arr)));
		
		config = new ProgramConfiguration(schema);
		config.addCourseConfig(courseConfig1);
		config.addCourseConfig(courseConfig2);
		config.addCourseConfig(courseConfig3);
		config.addCourseConfig(courseConfig4);
		config.addCourseConfig(courseConfig5);
		list = new ArrayList<Transcript>();
		
	}
	
	//Testing whether the distribution object has been created successfully,
	//with an empty count LinkedHashMap.
	@Test
	void testDistributionConstructorCount() {
		RawDistribution rawD = new RawDistribution("CS3873", config);
		boolean result = true; 
		for(Integer count: rawD.getCount().values()){
			if(count != 0) {
				result = false;
				break;
			}
		}
		assertTrue(result);
	}

	//Testing whether the distribution object has been created successfully,
	//with the correct type and key.
	@Test
	void testDistributionConstructorTypeAndKey() {
		RawDistribution rawD = new RawDistribution("CS3873", config);
		boolean result = true;
		if(!rawD.getType().equals("RAW")) {
			result = false;
		}
		if(!rawD.getKey().equals("CS3873")) {
			result = false;
		}
		assertTrue(result);
	}
	
	//Testing whether the increment method is increasing the count in the 
	//LinkedHashMap to its appropriate bin.
	@Test
	void testIncrement() {
		AreaDistribution areaD = new AreaDistribution("SPECIALIZED", config);
		int expect = 1;
		areaD.increment("EXCEEDS");
		int result = areaD.getCount().values().iterator().next();
		assertEquals(expect, result);
	}
	
	//Testing whether the bin method is fetching the correct level.
	@Test
	void testBin() {
		AreaDistribution areaD = new AreaDistribution("SPECIALIZED", config);
		String expect = "FAILS";
		String result = areaD.bin("D");
		assertEquals(expect, result);
	}
	
	//Testing whether the bin method will return an empty string for a grade
	//that does not exist.
	@Test
	void testBinInvalidGrade() {
		AreaDistribution areaD = new AreaDistribution("SPECIALIZED", config);
		String expect = "";
		String result = areaD.bin("X");
		assertEquals(expect, result);
	}
	
	//Testing computeDistribution in RawDistribution with transcripts that do not have the
	//replacement courses. 
	@Test
	void testRawDisCalcNoReplacements() {
		ArrayList<Course> courses1 = new ArrayList<Course>();
		ArrayList<Course> courses2 = new ArrayList<Course>();
		courses1.add(new Course("2019/FA", "FR", "CS3873", "INTRO TO CSCS", "B+", 4, ""));
		courses1.add(new Course("2019/FA", "FR", "STAT2593", "INTRO TO ENG STATS", "A+", 3, ""));
		courses2.add(new Course("2019/FA", "FR", "ECE3221", "COMP ORG", "A-", 4, "SWE"));
		courses2.add(new Course("2019/FA", "FR", "CS3873", "INTRO TO CSCS", "C", 4, ""));
		
		Transcript t1 = new Transcript(courses1);
		Transcript t2 = new Transcript(courses2);
		list.add(t1);
		list.add(t2);
		
		RawDistribution rawD = new RawDistribution("CS3873", config);
		int expect = 1;
		rawD.computeDistribution(list);
		assertEquals(expect, rawD.getCount().get("MEETS"));
		assertEquals(expect, rawD.getCount().get("MARGINAL"));
	}
	
	//Testing computeDistribution in RawDistribution with transcripts that do have the
	//replacement courses. 
	@Test
	void testRawDisCalcReplacements() {
		ArrayList<Course> courses1 = new ArrayList<Course>();
		ArrayList<Course> courses2 = new ArrayList<Course>();
		courses1.add(new Course("2019/FA", "FR", "CS3873", "INTRO TO CSCS", "B+", 4, ""));
		courses1.add(new Course("2019/FA", "FR", "STAT2593", "INTRO TO ENG STATS", "A+", 3, ""));
		courses2.add(new Course("2019/FA", "FR", "ECE3221", "COMP ORG", "A-", 4, "SWE"));
		courses2.add(new Course("2019/FA", "FR", "ECE4803", "DATA COMMS AND NET", "B", 4, ""));
		
		Transcript t1 = new Transcript(courses1);
		Transcript t2 = new Transcript(courses2);
		list.add(t1);
		list.add(t2);
		
		RawDistribution rawD = new RawDistribution("CS3873", config);
		int expect = 2;
		rawD.computeDistribution(list);
		assertEquals(expect, rawD.getCount().get("MEETS"));
	}
	
	//Testing computeDistribution in RawDistribution with transcripts that do have the
	//replacement courses but not the actual course. 
	@Test
	void testRawDisCalcReplacementsOnly() {
		ArrayList<Course> courses1 = new ArrayList<Course>();
		ArrayList<Course> courses2 = new ArrayList<Course>();
		courses1.add(new Course("2019/FA", "FR", "ECE4803", "DATA COMMS AND NET", "F", 4, ""));
		courses1.add(new Course("2019/FA", "FR", "STAT2593", "INTRO TO ENG STATS", "A+", 3, ""));
		courses2.add(new Course("2019/FA", "FR", "ECE3221", "COMP ORG", "A-", 4, "SWE"));
		courses2.add(new Course("2019/FA", "FR", "ECE4803", "DATA COMMS AND NET", "D", 4, ""));
		
		Transcript t1 = new Transcript(courses1);
		Transcript t2 = new Transcript(courses2);
		list.add(t1);
		list.add(t2);
		
		RawDistribution rawD = new RawDistribution("CS3873", config);
		int expect = 2;
		rawD.computeDistribution(list);
		assertEquals(expect, rawD.getCount().get("FAILS"));
	}
	
	//Testing computeDistribution in RawDistribution with transcripts that have multiple
	//replacement courses. 
	@Test
	void testRawDisCalcMultipleReplacements() {
		ArrayList<Course> courses1 = new ArrayList<Course>();
		ArrayList<Course> courses2 = new ArrayList<Course>();
		ArrayList<Course> courses3 = new ArrayList<Course>();
		courses1.add(new Course("2019/FA", "FR", "ECE4803", "DATA COMMS AND NET", "C", 4, ""));
		courses1.add(new Course("2019/FA", "FR", "STAT2593", "INTRO TO ENG STATS", "A+", 3, ""));
		courses2.add(new Course("2019/FA", "FR", "ECE3221", "COMP ORG", "A-", 4, "SWE"));
		courses2.add(new Course("2019/FA", "FR", "CS3873", "INTRO TO CSCS", "A+", 4, ""));
		courses3.add(new Course("2019/FA", "FR", "STAT2593", "INTRO TO ENG STATS", "A+", 3, ""));
		courses3.add(new Course("2019/FA", "FR", "MATH1503", "LINEAR ALG", "A", 4, ""));
		
		Transcript t1 = new Transcript(courses1);
		Transcript t2 = new Transcript(courses2);
		Transcript t3 = new Transcript(courses3);
		list.add(t1);
		list.add(t2);
		list.add(t3);
			
		RawDistribution rawD = new RawDistribution("MATH1503", config);
		rawD.computeDistribution(list);
		assertEquals(2, rawD.getCount().get("EXCEEDS"));
		assertEquals(1, rawD.getCount().get("MARGINAL"));
	}
	
	//Test for getGradePoint method.
	@ParameterizedTest
	@CsvSource({"A+, 4.3", "A, 4.0", "A-, 3.7", "B+, 3.3", "B, 3.0", "B-, 2.7", 
		"C+, 2.3", "C, 2.0", "D, 1.0", "F, 0.0", "WF, 0.0", "X, 0.0"})
	void testGetGradePoint(String letter, double expectedGPA) {
		AreaDistribution areaD = new AreaDistribution("SPECIALIZED", config);
		assertEquals(expectedGPA, areaD.getGradePoint(letter));
	}
	
	//Test for getLetterGrade method.
		@ParameterizedTest
		@CsvSource({"4.3, A+", "4.14, A", "3.6, A-", "3.3, B+", "3.0, B", "2.7, B-", 
			"2.3, C+", "2.0, C", "1.0, D", "0.4, F", "0.0, F"})
		void testGetLetterGrade(double GPA, String expectedLetter) {
			AreaDistribution areaD = new AreaDistribution("SPECIALIZED", config);
			assertEquals(expectedLetter, areaD.getLetterGrade(GPA));
		}
		
	//Testing computeDistribution in AreaDistribution with replacements.
	@Test
	void testAreaDisCalc() {
		ArrayList<Course> courses1 = new ArrayList<Course>();
		ArrayList<Course> courses2 = new ArrayList<Course>();
		courses1.add(new Course("2020/WI", "FR", "MATH1003", "INTRO TO CALC 1", "A", 4, ""));
		courses1.add(new Course("2019/FA", "FR", "ECE4803", "DATA COMMS AND NET", "B", 4, ""));
		courses2.add(new Course("2019/FA", "FR", "ECE3221", "COMP ORG", "C", 4, "SWE"));
		courses2.add(new Course("2019/FA", "FR", "CS3873", "INTRO TO CSCS", "A+", 4, ""));
		
		Transcript t1 = new Transcript(courses1);
		Transcript t2 = new Transcript(courses2);
		list.add(t1);
		list.add(t2);
		
		AreaDistribution areaD = new AreaDistribution("SPECIALIZED", config);
		areaD.computeDistribution(list);
		assertEquals(2, areaD.getCount().get("MEETS"));	
	}
	
	//Testing computeDistribution in AreaDistribution with multiple replacements.
	@Test
	void testAreaDisCalcMultipleReplacements() {
		ArrayList<Course> courses1 = new ArrayList<Course>();
		ArrayList<Course> courses2 = new ArrayList<Course>();
		courses1.add(new Course("2020/WI", "FR", "MATH1003", "INTRO TO CALC 1", "B+", 4, ""));
		courses1.add(new Course("2019/FA", "FR", "MATH1503", "LINEAR ALG", "A+", 4, ""));
		courses1.add(new Course("2019/FA", "FR", "ECE4803", "DATA COMMS AND NET", "B", 4, ""));
		courses2.add(new Course("2019/FA", "FR", "ECE3221", "COMP ORG", "C", 4, "SWE"));
		courses2.add(new Course("2019/FA", "FR", "CS3873", "INTRO TO CSCS", "A+", 4, ""));
		
		Transcript t1 = new Transcript(courses1);
		Transcript t2 = new Transcript(courses2);
		list.add(t1);
		list.add(t2);
		
		AreaDistribution areaD = new AreaDistribution("FUNDAMENTAL", config);
		areaD.computeDistribution(list);
		assertEquals(2, areaD.getCount().get("EXCEEDS"));
	}
	
	//Testing computeDistribution in AreaDistribution where the area is a faculty and the 
	//courseNum ends with an *.
	@Test
	void testAreaDisCalcWithAsterisk() {
		ArrayList<Course> courses1 = new ArrayList<Course>();
		ArrayList<Course> courses2 = new ArrayList<Course>();
		courses1.add(new Course("2020/WI", "FR", "MATH1003", "INTRO TO CALC 1", "A", 4, ""));
		courses1.add(new Course("2019/FA", "FR", "ECE4803", "DATA COMMS AND NET", "B", 4, ""));
		courses1.add(new Course("2019/FA", "FR", "ECE3221", "COMP ORG", "B+", 4, "SWE"));
		courses2.add(new Course("2019/FA", "FR", "STAT2593", "INTRO TO ENG STATS", "A+", 3, ""));
		courses2.add(new Course("2019/WI", "FR", "CS3873", "INTRO TO CSCS", "A-", 4, ""));
		
		Transcript t1 = new Transcript(courses1);
		Transcript t2 = new Transcript(courses2);
		list.add(t1);
		list.add(t2);
		
		AreaDistribution areaD = new AreaDistribution("SWE", config);
		areaD.computeDistribution(list);
		assertEquals(1, areaD.getCount().get("EXCEEDS"));
		assertEquals(1, areaD.getCount().get("MEETS"));
	}

}



