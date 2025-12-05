package team07.sta.ui.builders;
	
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import team07.sta.ui.viewmodels.CohortStatViewModel.CohortStatsViewModel;

public class CohortStatViewBuilder {

	    private final CohortStatsViewModel viewModel;

	    public CohortStatViewBuilder(CohortStatsViewModel viewModel) {
	        this.viewModel = viewModel;
	    }

	    public Parent build() {

	        Button generateButtonLeft = new Button("Generate General Report");
	        generateButtonLeft.setMaxWidth(Double.MAX_VALUE);

	        VBox leftBox = new VBox(10, generateButtonLeft);
	        leftBox.setAlignment(Pos.TOP_CENTER);
	        leftBox.setPadding(new Insets(20));

	        RadioButton allRadio = new RadioButton("ALL");
	        RadioButton yearRadio = new RadioButton("Started in:");

	        ToggleGroup group = new ToggleGroup();
	        allRadio.setToggleGroup(group);
	        yearRadio.setToggleGroup(group);

	        // Bind radio buttons to ViewModel
	        allRadio.selectedProperty().bindBidirectional(viewModel.allYearsSelectedProperty());
	        yearRadio.selectedProperty().bind(viewModel.allYearsSelectedProperty().not());

	        ComboBox<Integer> yearCombo =
	                new ComboBox<>(viewModel.getAvailableYears());
	        yearCombo.valueProperty()
	                .bindBidirectional(viewModel.selectedYearProperty().asObject());

	        HBox filterBox = new HBox(10, allRadio, yearRadio, yearCombo);
	        filterBox.setAlignment(Pos.CENTER_LEFT);

	        TextField totalStudentsField = createReadOnlyField();
	        TextField engStartField     = createReadOnlyField();
	        TextField coopField          = createReadOnlyField();
	        TextField transfersField     = createReadOnlyField();
	        TextField frField            = createReadOnlyField();
	        TextField sjField            = createReadOnlyField();

	        // Bind text fields
	        totalStudentsField.textProperty().bind(viewModel.totalStudentsProperty().asString());
	        engStartField.textProperty().bind(viewModel.engStartProperty().asString());
	        coopField.textProperty().bind(viewModel.totalCoopProperty().asString());
	        transfersField.textProperty().bind(viewModel.totalTransfersProperty().asString());
	        frField.textProperty().bind(viewModel.frCountProperty().asString());
	        sjField.textProperty().bind(viewModel.sjCountProperty().asString());

	        GridPane statsGrid = new GridPane();
	        statsGrid.setHgap(10);
	        statsGrid.setVgap(8);
	        statsGrid.setPadding(new Insets(10));

	        int row = 0;
	        statsGrid.add(new Label("Total Students:"), 0, row);
	        statsGrid.add(totalStudentsField,          1, row++);

	        statsGrid.add(new Label("ENG-1 Start:"),   0, row);
	        statsGrid.add(engStartField,              1, row++);

	        statsGrid.add(new Label("Total in Co-op:"),0, row);
	        statsGrid.add(coopField,                   1, row++);

	        statsGrid.add(new Label("Transfers:"),     0, row);
	        statsGrid.add(transfersField,              1, row++);

	        statsGrid.add(new Label("FR:"),            0, row);
	        statsGrid.add(frField,                     1, row++);

	        statsGrid.add(new Label("SJ:"),            0, row);
	        statsGrid.add(sjField,                     1, row++);

	        Button refreshBtn = new Button("Generate General Report");
	        refreshBtn.setOnAction(e -> viewModel.refresh());

	        VBox rightBox = new VBox(15, filterBox, statsGrid, refreshBtn);
	        rightBox.setPadding(new Insets(20));
	        rightBox.setAlignment(Pos.TOP_LEFT);

	        HBox root = new HBox(30, leftBox, rightBox);
	        root.setPadding(new Insets(20));

	        return root;
	    }


	    // helper method to create read-only text fields
	    private TextField createReadOnlyField() {
	        TextField tf = new TextField();
	        tf.setEditable(false);
	        tf.setMaxWidth(80);
	        return tf;
	    }
}
