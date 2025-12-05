package team07.sta.ui.builders;

import java.io.File;

//Contributing Author: Alfarzana Siddique[als], Fariha Mahmood [fa]

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import team07.sta.ui.viewmodels.AllDistributionsViewModel;
import team07.sta.ui.viewmodels.AllDistributionsViewModel.DistributionRow;

public class AllDistributionsViewBuilder {
	
	private final AllDistributionsViewModel vm; 
	
	public AllDistributionsViewBuilder(AllDistributionsViewModel vm) {
		this.vm = vm;
	}
	
	public Region build() {
		
		
		VBox vbox = new VBox(10);
		vbox.setPadding(new Insets(10));
		
		Button generateAllButton = new Button("Generate All");
		generateAllButton.setOnAction(e -> vm.makeRow());
		
		//Button for saving all the distributions [fa].
		Button saveButton = new Button("Save to File");
		saveButton.setOnAction(e -> saveToFile());
		
		//als: Creating the table view 
		TableView<DistributionRow> table = new TableView<DistributionRow>(vm.getRows());
		
		//als: Setting this so the extra column does not show up
		table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
		
		// |     | EXCEEDS | MEETS | MARGINAL | FAILS | N |
		// | KEY |    0    |  0    |     0    |   0   |	  |
		
		
		// als: Creating all table columns 
		TableColumn<DistributionRow, String> keyCol = new TableColumn<DistributionRow, String>("");
		TableColumn<DistributionRow, Number> exceedsCol = new TableColumn<DistributionRow, Number>("EXCEEDS");
		TableColumn<DistributionRow, Number> meetsCol = new TableColumn<DistributionRow, Number>("MEETS");
		TableColumn<DistributionRow, Number> marginalCol = new TableColumn<DistributionRow, Number>("MARGINAL");
		TableColumn<DistributionRow, Number> failsCol = new TableColumn<DistributionRow, Number>("FAILS");
		TableColumn<DistributionRow, Number> totalCol = new TableColumn<DistributionRow, Number>("N");
		
		// als: Binding columns to the AllDistributionsViewModel properties
		keyCol.setCellValueFactory(e -> e.getValue().getKeyProperty());
		exceedsCol.setCellValueFactory(e -> e.getValue().getExceedsProperty());
		meetsCol.setCellValueFactory(e -> e.getValue().getMeetsProperty());
		marginalCol.setCellValueFactory(e -> e.getValue().getMarginalProperty());
		failsCol.setCellValueFactory(e -> e.getValue().getFailsProperty());
		totalCol.setCellValueFactory(e -> e.getValue().getTotalProperty());


		//als: Adding the columns to the table
		table.getColumns().addAll(keyCol, exceedsCol, meetsCol, marginalCol, failsCol, totalCol);
		
		//als: Adding them to the VBox (including the save button) [fa] + [als]
		vbox.getChildren().addAll(generateAllButton, saveButton, table);

		return vbox;

	}
	
	//Method that uses fileChooser to save the file as an excel file [fa]
	private void saveToFile() {
		FileChooser chooser = new FileChooser();
		chooser.setTitle("Save Distribution File");
		chooser.getExtensionFilters().add(
				new FileChooser.ExtensionFilter("Excel Files (*.xlsx)", "*xlsx"));
		
		File file = chooser.showSaveDialog(null);
		if(file != null) {
			vm.saveAllDistribution(file);
		}
	}
}
