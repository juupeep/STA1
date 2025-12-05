package team07.sta.ui.builders;

//Contributing Author : Areebah Ahmed (ara) 

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import team07.sta.ui.viewmodels.CohortStatViewModel;

public class CohortStatViewBuilder {

    private final CohortStatViewModel viewModel;

    public CohortStatViewBuilder(CohortStatViewModel viewModel) {
        this.viewModel = viewModel;
    }

    public HBox build() {
        // Create the radio buttons
        RadioButton allRadio = new RadioButton("ALL");
        RadioButton yearRadio = new RadioButton("Started in:");

        // Create a ToggleGroup for the radio buttons
        ToggleGroup group = new ToggleGroup();
        allRadio.setToggleGroup(group);
        yearRadio.setToggleGroup(group);

        // Set the "ALL" radio button to be selected by default
        allRadio.setSelected(true);

        // Set up the ComboBox
        ComboBox<Integer> yearCombo = new ComboBox<>(viewModel.getAvailableYears());
        yearCombo.setDisable(true); // Disable initially (for "ALL" selection)

        // Bind ComboBox to the selected year property in the ViewModel
        yearCombo.valueProperty().bindBidirectional(viewModel.selectedYearProperty().asObject());

        // Handle RadioButton actions
        allRadio.setOnAction(e -> {
            if (allRadio.isSelected()) {
                // Disable ComboBox when "ALL" is selected
                yearCombo.setDisable(true);
                viewModel.allYearsSelectedProperty().set(true); // Set to true for "ALL"
            }
        });

        yearRadio.setOnAction(e -> {
            if (yearRadio.isSelected()) {
                // Enable ComboBox when "Started in:" is selected
                yearCombo.setDisable(false);
                viewModel.allYearsSelectedProperty().set(false); // Set to false for "Started in:"
            }
        });

        // Create the filter box that contains the radio buttons and combo box
        HBox filterBox = new HBox(10, allRadio, yearRadio, yearCombo);
        filterBox.setAlignment(Pos.CENTER_LEFT);

        // TextFields for displaying stats (unchanged)
        TextField totalStudentsField = createReadOnlyField();
        TextField engStartField = createReadOnlyField();
        TextField coopField = createReadOnlyField();
        TextField transfersField = createReadOnlyField();
        TextField frField = createReadOnlyField();
        TextField sjField = createReadOnlyField();

        // Bind text fields to the ViewModel properties
        totalStudentsField.textProperty().bind(viewModel.totalStudentsProperty().asString());
        engStartField.textProperty().bind(viewModel.engStartProperty().asString());
        coopField.textProperty().bind(viewModel.totalCoopProperty().asString());
        transfersField.textProperty().bind(viewModel.totalTransfersProperty().asString());
        frField.textProperty().bind(viewModel.frCountProperty().asString());
        sjField.textProperty().bind(viewModel.sjCountProperty().asString());

        // Create the stats grid layout
        GridPane statsGrid = new GridPane();
        statsGrid.setHgap(10);
        statsGrid.setVgap(8);
        statsGrid.setPadding(new Insets(10));

        int row = 0;
        statsGrid.add(new Label("Total Students:"), 0, row);
        statsGrid.add(totalStudentsField, 1, row++);

        statsGrid.add(new Label("ENG-1 Start:"), 0, row);
        statsGrid.add(engStartField, 1, row++);

        statsGrid.add(new Label("Total in Co-op:"), 0, row);
        statsGrid.add(coopField, 1, row++);

        statsGrid.add(new Label("Transfers:"), 0, row);
        statsGrid.add(transfersField, 1, row++);

        statsGrid.add(new Label("FR:"), 0, row);
        statsGrid.add(frField, 1, row++);

        statsGrid.add(new Label("SJ:"), 0, row);
        statsGrid.add(sjField, 1, row++);

        // Button to refresh the report
        Button refreshBtn = new Button("Recalculate");
        refreshBtn.setOnAction(e -> viewModel.refresh());

        VBox rightBox = new VBox(15, filterBox, statsGrid, refreshBtn);
        rightBox.setPadding(new Insets(20));
        rightBox.setAlignment(Pos.TOP_LEFT);

        // Main layout (HBox with left and right sections)
        HBox root = new HBox(30, rightBox);
        root.setPadding(new Insets(20));

        return root;
    }

    private TextField createReadOnlyField() {
        TextField tf = new TextField();
        tf.setEditable(false);
        tf.setMaxWidth(80);
        return tf;
    }
}
