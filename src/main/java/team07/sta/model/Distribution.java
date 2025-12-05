package team07.sta.model;

/*
 * This abstract class is the skeleton of distributions. 
 * Contributing Author: Fariha Mahmood 3786179 (juupeep).
 */

import java.util.ArrayList;
import java.util.LinkedHashMap;

public abstract class Distribution {
	
	//The type of distribution.
	protected String type;
	//The course or area to search for.
	protected String key;
	//LinkedHashMap of the distribution schema bins and their respective counts.
	protected LinkedHashMap<String, Integer> counts;
	protected ProgramConfiguration config;
	
	public Distribution(String type, String key, ProgramConfiguration config) {
		this.type = type;
		this.key = key;
		this.config = config;
		this.counts = new LinkedHashMap<>();
		for(String level : config.getSchema().getSchema().keySet()) {
			counts.put(level, 0);
		}
	}
	
	public String getType() {
		return type;
	}
	
	public String getKey() {
		return key;
	}
	
	public LinkedHashMap<String, Integer> getCount(){
		return new LinkedHashMap<>(counts);
	}
	
	//Method to increment the counts for the specified level.
	public void increment(String levelName) {
		//If the bin name is null or not part of the schema, the increment will not work.
		if(levelName == null || !counts.containsKey(levelName)) {
			return;
		}
		
		Integer current = counts.get(levelName);
		if(current == null) {
			current = 0;
		}
		//In case the levelName is NCR or CR, count them as FAILS and MEETS.
		if(levelName.equals("NCR")) {
			levelName = "FAILS";
		}
		else if(levelName.equals("CR")) {
			levelName = "MEETS";
		}
		
		counts.put(levelName, current + 1);
	}
	
	//Method that returns the level with the respective grade from the distribution schema.
	public String bin(String grade) {
		DistributionSchema schema = config.getSchema();
		for(String level : schema.getSchema().keySet()) {
			if(schema.getSchema().get(level).contains(grade)) {
				return level;
			}
		}
		//Grade does not belong in any bin (eg. CTN).
		return null;
	}
	
	//Abstract method that needs to be over ridden by RawDistribution and AreaDistribution class.
	public abstract void computeDistribution(ArrayList<Transcript> transcripts);
}



