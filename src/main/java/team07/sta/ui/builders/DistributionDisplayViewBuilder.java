package team07.sta.ui.builders;

//Contributing Authors: Alfarzana Siddique [als], Fariha Mahmood [fa]

import java.io.File;
import java.io.IOException;

import com.graphbuilder.struc.LinkedList.Node;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.stage.FileChooser;
import team07.sta.ui.viewmodels.AreaDistributionViewModel;
import team07.sta.ui.viewmodels.MainViewModel;
import team07.sta.ui.viewmodels.RawDistributionViewModel;
import team07.sta.ui.viewmodels.AllDistributionsViewModel;

public class DistributionDisplayViewBuilder {
	
	private final MainViewModel vm; 
	
	public DistributionDisplayViewBuilder(MainViewModel vm) {
		this.vm = vm;
	}
	
	public Region build() {
		
		BorderPane pane = new BorderPane();
		pane.setPadding(new Insets(15));
		
		VBox sidebar = new VBox(15);
		//Top bar showing options related to the program configuration.
		HBox topBar = new HBox(15);
		
		sidebar.setPadding(new Insets(10));
		sidebar.setAlignment(Pos.TOP_LEFT);
		
		topBar.setPadding(new Insets(10));
		topBar.setAlignment(Pos.CENTER);
		
		Button rawButton = new Button ("Raw Distribution");
		Button areaButton = new Button("Area Distribution");
		Button allButton = new Button("Back to Home");
		
		//Button to choose the default configuration.
		Button defaultConfig = new Button("Default Configuration");
		//Button for the choose an existing configuration file.
		Button chooseConfig = new Button("Load Configuration");
		Label configLabel = new Label();
		configLabel.textProperty().bind(vm.getConfigLabelProperty());
		
		//Connecting the buttons to their respective methods
		chooseConfig.setOnAction(e -> chooseConfigurationFile());
		defaultConfig.setOnAction( e-> defaultConfigurationFile());
		
		rawButton.setOnAction(e -> pane.setCenter(buildRawPane()));
		areaButton.setOnAction(e -> pane.setCenter(buildAreaPane()));
		allButton.setOnAction(e -> pane.setCenter(buildAllPane()));
		
		sidebar.getChildren().addAll(rawButton, areaButton, allButton);
		topBar.getChildren().addAll(configLabel, defaultConfig, chooseConfig);
		
		pane.setLeft(sidebar);
		pane.setTop(topBar);
		
		return pane;
	}
	
	private void defaultConfigurationFile() {
		vm.loadDefaultConfiguration();
	}
	
	//FileChooser to select the program configuration file. Only xlsx files are allowed.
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
		
		AllDistributionsViewModel allVM = new AllDistributionssViewModel(vm);
		AllDistributionsViewBuilder allVB = new AllDistributionsViewBuilder(allVM);
		
		return allVM.build();
		
	}
	
	
}
