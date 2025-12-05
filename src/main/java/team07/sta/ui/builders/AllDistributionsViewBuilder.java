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
		
		//Button for generating the table for all distributions [als]
		Button generateAllButton = new Button("Generate All");
		generateAllButton.setOnAction(e -> vm.makeRow());
		
		//Button for saving all the distributions [fa].
		Button saveButton = new Button("Save to File");
		saveButton.setOnAction(e -> saveToFile());
		
		//Creating the table view [als]
		TableView<DistributionRow> table = new TableView<DistributionRow>(vm.getRows());
		
		//Setting this so the extra column does not show up [als]
		table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
		
		// |     | EXCEEDS | MEETS | MARGINAL | FAILS | N |
		// | KEY |    0    |  0    |     0    |   0   |	  |
		
		
		//Creating all table columns [als]
		TableColumn<DistributionRow, String> keyCol = new TableColumn<DistributionRow, String>("");
		TableColumn<DistributionRow, Number> exceedsCol = new TableColumn<DistributionRow, Number>("EXCEEDS");
		TableColumn<DistributionRow, Number> meetsCol = new TableColumn<DistributionRow, Number>("MEETS");
		TableColumn<DistributionRow, Number> marginalCol = new TableColumn<DistributionRow, Number>("MARGINAL");
		TableColumn<DistributionRow, Number> failsCol = new TableColumn<DistributionRow, Number>("FAILS");
		TableColumn<DistributionRow, Number> totalCol = new TableColumn<DistributionRow, Number>("N");
		
		//Binding columns to the AllDistributionsViewModel properties [als]
		keyCol.setCellValueFactory(e -> e.getValue().getKeyProperty());
		exceedsCol.setCellValueFactory(e -> e.getValue().getExceedsProperty());
		meetsCol.setCellValueFactory(e -> e.getValue().getMeetsProperty());
		marginalCol.setCellValueFactory(e -> e.getValue().getMarginalProperty());
		failsCol.setCellValueFactory(e -> e.getValue().getFailsProperty());
		totalCol.setCellValueFactory(e -> e.getValue().getTotalProperty());


		//Adding the columns to the table [als]
		table.getColumns().addAll(keyCol, exceedsCol, meetsCol, marginalCol, failsCol, totalCol);
		
		//Adding them to the VBox (including the save button) [fa] + [als]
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
