package team07.sta.ui;

//Contribution Authors: Fariha Mahmood [fa]

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import team07.sta.dataaccess.CSVTranscriptReader;
import team07.sta.dataaccess.XLSXConfigurationReader;
import team07.sta.ui.builders.MainViewBuilder;
import team07.sta.ui.viewmodels.MainViewModel;

public class Main extends Application{
	
	public void start(Stage primaryStage) {
		XLSXConfigurationReader configReader = new XLSXConfigurationReader();
		CSVTranscriptReader transReader = new CSVTranscriptReader();
		MainViewModel vm = new MainViewModel(configReader, transReader);
		MainViewBuilder vb = new MainViewBuilder(vm);
		
		Scene scene = new Scene(vb.build(), 800, 367);
		primaryStage.setTitle("Student Transcript Analyser");
		primaryStage.setScene(scene);
		primaryStage.show();
	}

	public static void main(String[] args) {
		launch(args);
	}

}
