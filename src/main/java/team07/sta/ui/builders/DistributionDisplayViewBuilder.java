package team07.sta.ui.builders;

//Contributing Authors: Alfarzana Siddique [als], Fariha Mahmood [fa]

import java.io.File;
import java.io.IOException;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;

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
		
		
		//fa: Top bar showing options related to the program configuration.
		HBox topBar = new HBox(15);
		
		topBar.setPadding(new Insets(10));
		topBar.setAlignment(Pos.CENTER);
		
		//als: Buttons for sidebar
		Button rawButton = new Button ("Raw Distribution");
		Button areaButton = new Button("Area Distribution");
		Button allButton = new Button("All Distribution");
		
		//fa: Button to choose the default configuration.
		Button defaultConfig = new Button("Default Configuration");
		//fa: Button for the choose an existing configuration file.
		Button chooseConfig = new Button("Load Configuration");
		Label configLabel = new Label();
		configLabel.textProperty().bind(vm.getConfigLabelProperty());
		
		//fa: Connecting the buttons to their respective methods
		chooseConfig.setOnAction(e -> chooseConfigurationFile());
		defaultConfig.setOnAction( e-> defaultConfigurationFile());
		
		//als: Handling button action events
		rawButton.setOnAction(e -> pane.setCenter(buildRawPane()));
		areaButton.setOnAction(e -> pane.setCenter(buildAreaPane()));
		allButton.setOnAction(e -> pane.setCenter(buildAllPane()));		
		
		//als: Add to sidebar
		sidebar.getChildren().addAll(rawButton, areaButton, allButton);
		
		topBar.getChildren().addAll(configLabel, defaultConfig, chooseConfig);
		
		pane.setLeft(sidebar);
		pane.setTop(topBar);
		
		return pane;
	}
	
	private void defaultConfigurationFile() {
		vm.loadDefaultConfiguration();
	}
	
	//fa: FileChooser to select the program configuration file. Only .xlsx files are allowed.
	private void chooseConfigurationFile() {
		FileChooser fileChooser = new FileChooser();
		fileChooser.getExtensionFilters().add(
			new FileChooser.ExtensionFilter("Excel Files (*xlsx)", "*xlsx"));
		File file = fileChooser.showOpenDialog(null);
		if(file != null) {
			try {
				vm.loadConfiguration(file);
			}
			catch(IOException ex) {
				ex.printStackTrace();
			}
		}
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
