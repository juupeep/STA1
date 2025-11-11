package team07.sta.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class ProgramConfiguration {
	private String name;
	private ArrayList<String> courses = new ArrayList<>();
	private HashMap<String, HashSet<String>> areas = new HashMap<>();
}
