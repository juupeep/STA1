package team07.sta.model;

/*
 * Testing methods from DistributionSchema.
 * Contributing Author: Fariha Mahmood 3786179 [FA].
 */

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DistributionSchemaTest {
	
	private DistributionSchema schema;
	
	@BeforeEach
	public void setUp() {
		schema = new DistributionSchema();
	}
	
	//Tests to check if the default schema level names are as expected.
	@Test
	void testDefSchemaLevels() {
		boolean resultMatch = true;

		int i = 0; 
		for(String level: schema.getSchema().keySet()){
			if(i == 0 && !level.equals("Exceeds")) {
				resultMatch = false;
				break;
			}
			else if(i == 1 && !level.equals("Meets")) {
				resultMatch = false;
				break;
			}
			else if(i == 2 && !level.equals("Marginal")) {
				resultMatch = false;
				break;
			}
			else if(i == 3 && !level.equals("Fails")) {
				resultMatch = false;
				break;
			}
			i++;
		}
		assertTrue(resultMatch);
	}
	
	//Tests to check if the default schema level holds the correct grades.
	@Test
	void testDefSchemaGrades() {
		boolean resultMatch = true;
		
		int i = 0; 
		for(String level: schema.getSchema().keySet()){
			if(i == 0) {
				if(!(schema.getSchema().get(level).contains("A+") && 
					schema.getSchema().get(level).contains("A") &&
					schema.getSchema().get(level).contains("A-"))) {
					resultMatch = false;
					break;
				}
			}
			else if(i == 1) {
				if(!(schema.getSchema().get(level).contains("B+") && 
					schema.getSchema().get(level).contains("B") &&
					schema.getSchema().get(level).contains("B-"))) {
					resultMatch = false;
					break;
				}
			}
			else if(i == 2 && !level.equals("Marginal")) {
				if(!(schema.getSchema().get(level).contains("C+") && 
					schema.getSchema().get(level).contains("C"))) {
					resultMatch = false;
					break;
				}
			}
			else if(i == 3 && !level.equals("Fails")) {
				if(!(schema.getSchema().get(level).contains("D") && 
					schema.getSchema().get(level).contains("F"))) {
					resultMatch = false;
					break;
				}
			}
			i++;
		}
		assertTrue(resultMatch);
	}
	
	//Tests addLevel method for successfully adding a level to the schema.
	@Test
	void testAddLevelSuccess() {
		boolean result = schema.addLevel("NewLevel");
		assertTrue(result);
		assertTrue(schema.getSchema().containsKey("NewLevel"));
	}
	
	//Tests addLevel method when trying to add a level that already exists.
	@Test
	void testAddLevelFailure() {
		boolean result = schema.addLevel("Exceeds");
		assertFalse(result);
	}
	
	//Tests addGrade method when trying to add a grade to a level that already has that grade.
	@Test
	void testAddGradeExistsInLevel() {
		boolean result = schema.addGrade("Meets", "B+");
		assertFalse(result);
	}
	
	//Tests addGrade method when trying to add a grade to a level that does not have that grade.
	@Test
	void testAddGradeNewGrade() {
		boolean result = schema.addGrade("Meets", "M");
		assertTrue(result);
	}
	
	//Tests addGrade method when trying to add a grade to a level that does not have that grade.
	@Test
	void testAddGradeExistsInDiffLevel() {
		boolean result = schema.addGrade("Marginal", "B");
		assertTrue(result);
		assertFalse(schema.getSchema().get("Meets").contains("B"));
		assertTrue(schema.getSchema().get("Marginal").contains("B"));
	}
	
	//Tests addGrade method when trying to add a grade to a nonexistent level.
	@Test
	void testAddGradeToNonexistentLevel() {
		boolean result = schema.addGrade("NewLevel", "A+");
		assertFalse(result);
	}
	
	//Tests removeLevel method when trying to remove a level that exists.
	@Test
	void testRemoveLevelSuccess() {
		boolean result = schema.removeLevel("Meets");
		assertTrue(result);
		assertFalse(schema.getSchema().containsKey("Meets"));
	}
	
	//Tests removeLevel method when trying to remove a level that does not exist.
	@Test
	void testRemoveLevelFailure() {
		boolean result = schema.removeLevel("NewLevel");
		assertFalse(result);
	}
		
	//Tests removeGrade method when trying to remove a grade to a level that has the grade.
	@Test
	void testRemoveGradeSuccess() {
		boolean result = schema.removeGrade("Meets", "B+");
		assertTrue(result);
	}
	
	//Tests removeGrade method when trying to remove a grade to a level that does not 
	//have that grade.
	@Test
	void testRemoveGradeNotInLevel() {
		boolean result = schema.removeGrade("Meets", "A");
		assertFalse(result);
	}
	
	//Tests removeGrade method when trying to remove a grade from a nonexistent level.
	@Test
	void testRemoveGradeFromNonExistentLevel() {
		boolean result = schema.removeGrade("NewLevel", "A");
		assertFalse(result);
	}
	
	//Tests the printSchema method to see if it matches the format.
	@Test
	void testPrintSchema() {
		ByteArrayOutputStream outContent = new ByteArrayOutputStream();
		PrintStream originalOut = System.out;
		System.setOut(new PrintStream(outContent));
	    
		schema.printSchema();
		String expected = "Exceeds: A+ A A- \nMeets: B+ B B- \n" + 
			"Marginal: C+ C \nFails: D F \n";
	    
		assertEquals(expected, outContent.toString());
	    
		System.setOut(originalOut);
	}
}
