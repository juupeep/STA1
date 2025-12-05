package team07.sta.ui.builders;

import com.graphbuilder.struc.LinkedList.Node;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import team07.sta.ui.viewmodels.MainViewModel;

public class DistributionDisplayViewBuilder {
	
	private final MainViewModel vm; 
	
	public DistributionDisplayViewBuilder(MainViewModel vm) {
		this.vm = vm;
	}
	
	public Region build() {
		
		BorderPane pane = new BorderPane();
		pane.setPadding(new Insets(15));
		
		VBox sidebar = new VBox(15);
		
		sidebar.setPadding(new Insets(10));
		sidebar.setAlignment(Pos.TOP_LEFT);
		
		Button rawButton = new Button ("Raw Distribution");
		Button areaButton = new Button("Area Distribution");
		Button allButton = new Button("Back to Home");
		
		rawButton.setOnAction(e -> pane.setCenter(buildRawPane()));
		areaButton.setOnAction(e -> pane.setCenter(buildAreaPane()));
		allButton.setOnAction(e -> pane.setCenter(buildAllPane()));
		
		sidebar.getChildren().addAll(rawButton, areaButton, allButton);
		
		pane.setLeft(sidebar);

		return pane;
		
	}
	
	private Node buildRawPane() {
		
		RawDistributionViewModel rawVM = new RawDistributionViewModel(vm);
		RawDistributionViewBuilder rawVB = new RawDistributionViewBuilder(rawVM);
		
		return rawVB.build();
		
	}
	
	private Node buildAreaPane() {
		
		AreaDistributionViewModel areaVM = new AreaDistributionViewModel(vm);
		AreaDistributionViewBuilder areaVB = new AreaDistributionViewBuilder(areaVM);
		
		return areaVB.build();
		
	}
	
	private Node buildAllPane() {
		
		AllDistributionViewModel allVM = new AllDistributionViewModel(vm);
		AllDistributionViewBuilder allVB = new AllDistributionViewBuilder(allVM);
		
		return allVM.build();
		
	}
	
	
}
