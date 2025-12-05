package team07.sta.ui.viewmodels;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import team07.sta.model.Transcript;
import team07.sta.model.TranscriptService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
	
public class CohortStatViewModel {
	
	public class CohortStatsViewModel {

	    private final TranscriptService transcriptService;
	    private final ArrayList<Transcript> transcripts;
	    
	    private final BooleanProperty allYearsSelected = new SimpleBooleanProperty(true);
	    private final IntegerProperty selectedYear = new SimpleIntegerProperty();
	    private final ObservableList<Integer> availableYears = FXCollections.observableArrayList();
	    private final IntegerProperty totalStudents  = new SimpleIntegerProperty(0);
	    private final IntegerProperty totalCoop      = new SimpleIntegerProperty(0);
	    private final IntegerProperty totalTransfers = new SimpleIntegerProperty(0);
	    private final IntegerProperty frCount        = new SimpleIntegerProperty(0);
	    private final IntegerProperty sjCount        = new SimpleIntegerProperty(0);
	    private final IntegerProperty engStart = new SimpleIntegerProperty(0);
	    
	    public CohortStatsViewModel(TranscriptService service,
	                                ArrayList<Transcript> transcripts) {

	        this.transcriptService = service;
	        this.transcripts = new ArrayList<Transcript>(transcripts);

	        availableYears();
	        refresh();  // load with ALL years
	    }

	    //Extract available years for the year dropdown
	    private void availableYears() {
	        ArrayList<Integer> uniqueYears = new ArrayList<Integer>();

	        for (Transcript t : transcripts) {
	            int year = t.getStartYear();
	            if (!uniqueYears.contains(year)) {
	                uniqueYears.add(year);
	            }
	        }

	        Collections.sort(uniqueYears);
	        availableYears.addAll(uniqueYears);

	        if (!uniqueYears.isEmpty()) {
	            selectedYear.set(uniqueYears.get(0));
	        }
	    }

	    //it is called when user clicks "Generate General Report"
	    public void refresh() {

	        Integer yearFilter = allYearsSelected.get() ? null : selectedYear.get();

	        HashMap<String, Integer> stats =
	                transcriptService.calculateCohortStats(transcripts, yearFilter);

	        totalStudents.set(stats.getOrDefault("transcripts", 0));
	        totalCoop.set(stats.getOrDefault("coops", 0));
	        totalTransfers.set(stats.getOrDefault("transfers", 0));
	        engStart.set(stats.getOrDefault("eng1start", 0));
	        
	        computeCampusCounts(yearFilter);
	    }

	    // Count FR / SJ students
	    private void computeCampusCounts(Integer yearFilter) {
	        int fr = 0;
	        int sj = 0;

	        for (Transcript t : transcripts) {
	            if (yearFilter != null && t.getStartYear() != yearFilter)
	                continue;

	            if ("FR".equalsIgnoreCase(t.getCampus())) fr++;
	            if ("SJ".equalsIgnoreCase(t.getCampus())) sj++;
	        }

	        frCount.set(fr);
	        sjCount.set(sj);
	    }

	    public BooleanProperty allYearsSelectedProperty() { 
	    	return allYearsSelected;
	    }
	    public IntegerProperty selectedYearProperty() {
	    	return selectedYear; 
	    }
	    public ObservableList<Integer> getAvailableYears() { 
	    	return availableYears; 
	    }
	    public IntegerProperty totalStudentsProperty() {
	    	return totalStudents; 
	    }
	    public IntegerProperty totalCoopProperty() {
	    	return totalCoop; 
	    }
	    public IntegerProperty totalTransfersProperty() { 
	    	return totalTransfers; 
	    }
	    public IntegerProperty frCountProperty() { 
	    	return frCount; 
	    }
	    public IntegerProperty sjCountProperty() { 
	    	return sjCount; 
	    }
	    public IntegerProperty engStartProperty() { 
	    	return engStart; 
	    }
	    
	}
}

