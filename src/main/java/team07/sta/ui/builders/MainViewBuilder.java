package team07.sta.ui.builders;

//Contributing Authors: Fariha Mahmood [fa]

import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Region;
import javafx.util.Builder;
import team07.sta.dataaccess.CSVTranscriptReader;
import team07.sta.model.TranscriptService;
import team07.sta.ui.viewmodels.CohortStatViewModel;
import team07.sta.ui.viewmodels.MainViewModel;

public class MainViewBuilder implements Builder<Region>{
	private final MainViewModel vm;
	private final CSVTranscriptReader transRead;
	
	public MainViewBuilder(MainViewModel vm) {
		this.vm = vm;
		transRead = new CSVTranscriptReader();
	}
	
	@Override
	public Region build() {
		BorderPane root = new BorderPane();
		//The sidePane where the menu for the different options show.
		root.setLeft(new HomeViewBuilder(vm).build());
		//The main scene which will change according to which button has been pressed.
		root.setCenter(loadScreen(vm.getActiveScreen()));
		vm.activeScreenProperty().addListener((obs, oldV, newV) -> {
			root.setCenter(loadScreen(newV));
		});
		return root;
	}
	
	private Region loadScreen(String screenName) {
		switch(screenName) {
		case "Distributions":
			return new DistributionDisplayViewBuilder(vm).build();
		case "Reports":
			TranscriptService ts = new TranscriptService();
			return (Region) new CohortStatViewBuilder(new CohortStatViewModel(ts, 
					vm.getTranscripts())).build();
		//Empty label at the start.
		default:
			return new Label();
		}
	}
}
