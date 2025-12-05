package team07.sta.ui.builders;

//Contributing Authors: Alfarzana Siddique [als]

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;


import team07.sta.ui.viewmodels.AllDistributionsViewModel;
import team07.sta.ui.viewmodels.AreaDistributionViewModel;
import team07.sta.ui.viewmodels.MainViewModel;
import team07.sta.ui.viewmodels.RawDistributionViewModel;

public class DistributionDisplayViewBuilder {
	
	private final MainViewModel vm; 
	
	public DistributionDisplayViewBuilder(MainViewModel vm) {
		this.vm = vm;
	}
	
	
	//Building Figures 3-4 from D2
	public Region build() {
		
		BorderPane pane = new BorderPane();
		pane.setPadding(new Insets(15));
		
		//als: Left sidebar with the three distribution buttons (+ a save button when prompted for 'All Distribution')
		VBox sidebar = new VBox(15);
		sidebar.setPadding(new Insets(100,10,10,10));
		sidebar.setAlignment(Pos.TOP_CENTER);
		
		//als: Buttons for sidebar
		Button rawButton = new Button ("Raw Distribution");
		Button areaButton = new Button("Area Distribution");
		Button allButton = new Button("All Distribution");
		
		
		//als: Handling button action events
		rawButton.setOnAction(e -> pane.setCenter(buildRawPane()));
		areaButton.setOnAction(e -> pane.setCenter(buildAreaPane()));
		allButton.setOnAction(e -> pane.setCenter(buildAllPane()));		
		
		//als: Add to sidebar
		sidebar.getChildren().addAll(rawButton, areaButton, allButton);
		
		
		pane.setLeft(sidebar);		
		return pane;
	}
	
	
	//als: Building regions for the buttons
	private Region buildRawPane() {
		
		RawDistributionViewModel rawVM = new RawDistributionViewModel(vm);
		RawDistributionViewBuilder rawVB = new RawDistributionViewBuilder(rawVM);
		
		return rawVB.build();
		
	}
	
	private Region buildAreaPane() {
		
		AreaDistributionViewModel areaVM = new AreaDistributionViewModel(vm);
		AreaDistributionViewBuilder areaVB = new AreaDistributionViewBuilder(areaVM);
		
		return areaVB.build();
		
	}
	
	private Region buildAllPane() {
		
		AllDistributionsViewModel allVM = new AllDistributionsViewModel(vm);
		AllDistributionsViewBuilder allVB = new AllDistributionsViewBuilder(allVM);
		
		return allVB.build();
		
	}
	
	
}