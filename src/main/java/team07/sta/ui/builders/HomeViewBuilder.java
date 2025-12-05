package team07.sta.ui.builders;

//Contributing Authors: Fariha Mahmood [fa]

import javafx.stage.DirectoryChooser;

import java.io.File;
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
	//Label for the name of the folder chosen of transcripts.
	private final Label lbl;
	
	public HomeViewBuilder(MainViewModel vm) {
		this.vm = vm;
		this.lbl = new Label();
		//lbl.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
	}
	
	@Override
	public Region build() {
		lbl.setStyle("-fx-font-colour: blue;");
		VBox root = new VBox(30);
		root.setPadding(new Insets(20));
		root.setAlignment(Pos.CENTER);
		
		//Side menu for all the three buttons
		root.getChildren().addAll(
				buildLoadCohortButton(), buildReportButton(), 
				buildDistributionButton(), lbl);
		
		return root;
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
	
	//Method for when choosing the folder of transcripts of a specific year
	private void chooseCohortFolder() {
		DirectoryChooser chooser = new DirectoryChooser();
		chooser.setTitle("Select Transcript Folder");
		File folder = chooser.showDialog(null);
		if(folder != null) {
			vm.loadTranscriptFolder(folder);
			//Will display the name of the folder.
			lbl.setText("Loaded transcripts from: " + folder.getName());
		}
	}
}
