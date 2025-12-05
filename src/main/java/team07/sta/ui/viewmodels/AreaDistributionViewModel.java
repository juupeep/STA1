package team07.sta.ui.viewmodels;

//Contributing Author: Alfarzana Siddique[als]

import java.util.LinkedHashMap;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.property.SimpleStringProperty;
import team07.sta.model.AreaDistribution;
import team07.sta.model.DistributionService;


public class AreaDistributionViewModel {
	
	private final MainViewModel viewModel; 
	
	private final StringProperty courseArea = new SimpleStringProperty("");
	
	private final IntegerProperty exceeds = new SimpleIntegerProperty(0);
	private final IntegerProperty meets = new SimpleIntegerProperty(0);
	private final IntegerProperty marginal = new SimpleIntegerProperty(0);
	private final IntegerProperty fails = new SimpleIntegerProperty(0);
	private final IntegerProperty total = new SimpleIntegerProperty(0);
	
	public AreaDistributionViewModel(MainViewModel viewModel) {
		this.viewModel = viewModel; 
	}
	
	public StringProperty getCourseAreaProperty() {
		return courseArea;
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
	
	public void generateArea() { 
		String course = courseArea.get();
		
		DistributionService distService = viewModel.getDistributionService();
		
		AreaDistribution area = distService.generateArea(course);
		LinkedHashMap<String, Integer> counts = area.getCount(); 
		
		exceeds.set(counts.get("EXCEEDS"));
		meets.set(counts.get("MEETS"));
		marginal.set(counts.get("MARGINAL"));
		fails.set(counts.get("FAILS"));
		total.set(distService.getTotalCount(area));
	}
}
