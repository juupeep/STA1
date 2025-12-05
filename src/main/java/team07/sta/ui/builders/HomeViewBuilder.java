package team07.sta.ui.builders;

//Contributing Authors: Fariha Mahmood [fa]

import javafx.stage.DirectoryChooser;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.IOException;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.util.Builder;
import team07.sta.ui.viewmodels.MainViewModel;

public class HomeViewBuilder implements Builder<Region>{
	
	private final MainViewModel vm;
	
	public HomeViewBuilder(MainViewModel vm) {
		this.vm = vm;
	}
	
	@Override
	public Region build() {
		
		VBox root = new VBox(20);
		root.setPadding(new Insets(20));
		root.setAlignment(Pos.CENTER);
		
		root.getChildren().addAll(
				buildConfigLabel(), buildCohortLabel(), buildLoadConfigButton(),
				buildLoadCohortButton(), buildDistributionButton(),
				buildReportButton());
		
		return root;
	}
	
	private Node buildConfigLabel() {
		Label configLabel = new Label();
		configLabel.textProperty().bind(vm.getConfigLabelProperty());
		return configLabel;
	}
	
	private Node buildCohortLabel() {
		Label cohortLabel = new Label();
		cohortLabel.textProperty().bind(vm.cohortLabelProperty());
		return cohortLabel;
	}
	
	private Node buildLoadConfigButton() {
		Button btn = new Button("Load Configuration");
		btn.setOnAction(e -> chooseConfigurationFile());
		return btn;
	}
	
	private Node buildLoadCohortButton() {
		Button btn = new Button("Load Transcript Folder");
		btn.setOnAction(e -> chooseCohortFolder());
		return btn;
	}
	
	private Node buildDistributionButton() {
		Button btn = new Button("Generate Distributions");
		btn.setOnAction(e -> vm.goTo("Distributions"));
		return btn;
	}
	
	private Node buildReportButton() {
		Button btn = new Button("Generate General Report");
		btn.setOnAction((e -> vm.goTo("Reports")));
		return btn;
	}
	
	private void chooseConfigurationFile() {
		FileChooser fileChooser = new FileChooser();
		fileChooser.getExtensionFilters().add(
			new FileChooser.ExtensionFilter("Excel FIles (*xlsx)", "*xlsx"));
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
	
	private void chooseCohortFolder() {
		DirectoryChooser chooser = new DirectoryChooser();
		chooser.setTitle("Select Transcript Folder");
		File folder = chooser.showDialog(null);
		if(folder != null) {
			vm.loadTranscriptFolder(folder);
		}
		
	}
}
