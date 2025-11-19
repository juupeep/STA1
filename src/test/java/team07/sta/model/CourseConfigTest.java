package team07.sta.model;

//Contributing Authors: Alfarzana Siddique

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

class CourseConfigTest {
	
	//-- Deep Copy of Replacements testing --
	@Test
	public void testConstructorDeepCopy() {
		ArrayList<String> replacement = new ArrayList<String>();
		replacement.add("ASTR*");
		
		CourseConfig cfg = new CourseConfig("PHYS*", "SCI", replacement);
		
		replacement.add("BIO*");
		
		ArrayList<String> courseConfigReplacements = cfg.getReplacements();
		
		//List should not change, so the cfg replacements size should remain 1 
		assertEquals(1, courseConfigReplacements.size());
	}
	
	
	//-- isReplacement tests --
	
	@Test
	void testIsReplacementWildCardReplacement() {
		ArrayList<String> replacement = new ArrayList<String>();
		replacement.add("ASTR*");
		
		CourseConfig cfg = new CourseConfig("PHYS*", "SCI", replacement);
		
		//should return true as ASTR* matches with ASTR1101
		assertTrue(cfg.isReplacement("ASTR1101"));
	}
	
	@Test 
	void testIsReplacementExactReplacement() {
		ArrayList<String> replacement = new ArrayList<String>();
		replacement.add("ECE4803");
		
		CourseConfig cfg = new CourseConfig("CS3873", "Fundamental", replacement);
		
		//should return true, as ECE4803 is part of the replacements for "CS3873"
		assertTrue(cfg.isReplacement("ECE4803"));
	}
	
}
