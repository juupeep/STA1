package team07.sta.ui.builders;

//Contributing Author: Alfarzana Siddique[als]

import javafx.beans.property.IntegerProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.control.Label;

import team07.sta.ui.viewmodels.RawDistributionViewModel;


public class RawDistributionViewBuilder {
	
	private final RawDistributionViewModel vm;
	
	public RawDistributionViewBuilder(RawDistributionViewModel vm) {
		this.vm = vm;
	}
	
	public Region build() {
		VBox vbox = new VBox(10); 
		vbox.setPadding(new Insets(10));
		vbox.setAlignment(Pos.TOP_LEFT);
		
		Label title = new Label("Raw Distribution");
		
		TextField input = new TextField(); 
		input.setPromptText("Enter Course Number");
		
		//anything that the user types in is directly sent to the RawDistributionViewModel 
		//essentially syncing the UI and ViewModel 
		input.textProperty().bindBidirectional(vm.getCourseNumProperty());
		
		Button rawButton = new Button("Generate Raw");
		rawButton.setOnAction(e -> vm.generateRaw());
		
		TextField exceeds = updateField(vm.getExceedsProperty());
		TextField meets = updateField(vm.getMeetsProperty());
		TextField marginal = updateField(vm.getMarginalProperty());
		TextField fails = updateField(vm.getFailsProperty());
		TextField total = updateField(vm.getTotalProperty());
		
		vbox.getChildren().addAll(
				
				title, 
				makeHBox("Course: ", input, rawButton),
				makeHBox("Fails: ", fails), 
				makeHBox("Marginal: ", marginal), 
				makeHBox("Meets: ", meets),
				makeHBox("Exceeds: ", exceeds), 
				makeHBox("N: ", total)	
				
		);
		
		return vbox;
	}
	
	

	// -- Helper Methods -- 
	public TextField updateField(IntegerProperty pty) {
		TextField field = new TextField();
		field.textProperty().bind(pty.asString());
		return field; 
	}
	
	public HBox makeHBox(String label, javafx.scene.Node...nodes) {
		HBox box = new HBox(10); 
		
		box.getChildren().add(new Label(label));
		
		box.getChildren().addAll(nodes);
		return box; 
	}
	
}
