package team07.sta.ui.builders;

//Contributing Author: Alfarzana Siddique [als]

import javafx.beans.property.IntegerProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.control.Label;
import team07.sta.ui.viewmodels.AreaDistributionViewModel;

public class AreaDistributionViewBuilder {
	
	private final AreaDistributionViewModel vm;
	
	public AreaDistributionViewBuilder(AreaDistributionViewModel vm) {
		this.vm = vm;
	}
	
	public Region build() {
		
		VBox vbox = new VBox(15);
		vbox.setPadding(new Insets(20));
		vbox.setAlignment(Pos.TOP_LEFT);
		
		Label areaLabel = new Label ("Course Area: ");
		TextField input = new TextField(); 
		input.setPromptText("Enter Course Area");
		input.setMaxWidth(150);
		
		//anything that the user types in is directly sent to the AreaDistributionViewModel 
		//essentially syncing the UI and ViewModel 
		input.textProperty().bindBidirectional(vm.getCourseAreaProperty());
		
		HBox areaRow = new HBox(10, areaLabel, input);
		areaRow.setAlignment(Pos.CENTER_LEFT);
		
		Button areaButton = new Button("Generate Area");
		areaButton.setOnAction(e -> vm.generateArea());
		
		GridPane grid = new GridPane(); 
		grid.setHgap(10);
		grid.setVgap(8);
		grid.setPadding(new Insets(10, 0, 0, 0));
		
		grid.add(new Label(""), 0, 0);
		grid.add(new Label("EXCEEDS"), 1, 0);
		grid.add(new Label("MEETS"), 2, 0);
		grid.add(new Label("MARGINAL"), 3, 0);
		grid.add(new Label("FAILS"), 4, 0);
		grid.add(new Label("N"), 5, 0);
		grid.add(new Label("Count"), 0, 1);


		TextField exceeds = makeBoundField(vm.getExceedsProperty());
        TextField meets = makeBoundField(vm.getMeetsProperty());
        TextField marginal= makeBoundField(vm.getMarginalProperty());
        TextField fails = makeBoundField(vm.getFailsProperty());
        TextField total = makeBoundField(vm.getTotalProperty());
		
		
        grid.add(exceeds,1, 1);
        grid.add(meets, 2, 1);
        grid.add(marginal,3, 1);
        grid.add(fails, 4, 1);
        grid.add(total, 5, 1);

        vbox.getChildren().addAll(areaButton, areaRow, grid);
		
		return vbox;
	}
	
	  private TextField makeBoundField(IntegerProperty pty) {
	        TextField field = new TextField();
	        field.setEditable(false);
	        field.textProperty().bind(pty.asString());
	        field.setMaxWidth(60);
	        return field;
	    }
	
	
}
