package team07.sta.ui.viewmodels;

//Contributing Authors: Alfarzana Siddique [als]

import team07.sta.model.DistributionService;
import team07.sta.model.RawDistribution;
import javafx.beans.property.StringProperty;

import java.util.LinkedHashMap;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;


public class RawDistributionViewModel {
	
	private final MainViewModel vm; 
	
	private final StringProperty courseNum = new SimpleStringProperty("");
	
	private final IntegerProperty exceeds = new SimpleIntegerProperty(0);
	private final IntegerProperty meets = new SimpleIntegerProperty(0);
	private final IntegerProperty marginal = new SimpleIntegerProperty(0);
	private final IntegerProperty fails = new SimpleIntegerProperty(0);
	private final IntegerProperty total = new SimpleIntegerProperty(0);
	
	public RawDistributionViewModel(MainViewModel vm) {
		this.vm = vm; 
	}
	
	public StringProperty getCourseNumProperty() {
		return courseNum; 
	}
	
	public IntegerProperty getExceedsProperty() {
		return exceeds;
	}
	
	public IntegerProperty getMeetsProperty() {
		return meets;
	}
	
	public IntegerProperty getMarginalProperty() {
		return marginal;
	}
	
	public IntegerProperty getFailsProperty() {
		return fails;
	}
	
	public IntegerProperty getTotalProperty() {
		return total;
	}
	
	public void generateRaw() { 
		String course = courseNum.get();
		
		DistributionService distService = vm.getDistributionService();
		
		RawDistribution raw = distService.generateRaw(course);
		LinkedHashMap<String, Integer> counts = raw.getCount(); 
		
		exceeds.set(counts.get("EXCEEDS"));
		meets.set(counts.get("MEETS"));
		marginal.set(counts.get("MARGINAL"));
		fails.set(counts.get("FAILS"));
		total.set(distService.getTotalCount(raw));
	}
}
