package fchoose;
/*
 This class tests out how the file chooser in javafx can be implemented 
 to allow the users of the STA to upload '.csv' files to the GUI [FM]. 
 Here however, for testing purposes we will simply open the file on the system
 to show case successful utilization of the file chooser function [FM]. 
 @author Fariha Mahmood 3786179 - [FM].
 @author Adeeba Ahmed 3783784 - [ADA].
*/

//[FM]
import java.io.File;
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.stage.FileChooser;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.control.Button;
import javafx.scene.text.Text;
import javafx.event.ActionEvent;
import javafx.geometry.*;

public class FileBrowser extends Application{
	
	//These attributes are outside the start method so that the action of 
	//clicking the button can be done outside the start method [FM].
	
	//Button to open the file directories to be able to choose the '.csv' file [FM].
	private Button choose;
	
	//Navigation of the file directories [FM].
	private FileChooser fileChooser;
	private Stage primaryStage;
	
	//Text under the button to display instructions and messages of success or failure in
	//opening the file [FM].
	private Text under;
	
	@Override 
	public void start(Stage primaryStage) {
		this.primaryStage = primaryStage;
		
		primaryStage.setTitle("File Chooser Test");
		fileChooser = new FileChooser();
		
		//Linking the button to the action of opening the file directories [FM].
		choose = new Button("Select Transcript");
		choose.setOnAction(this::chooseAction);
		
		//Limiting the file choosing to only '.csv' files [FM].
		fileChooser.getExtensionFilters().add(
			new FileChooser.ExtensionFilter("CSV Files (*.csv)", "*.csv"));
		
		under = new Text("Allowed extensions: '*.csv'");
		
		//[ADA]
		GridPane pane = new GridPane();
		pane.setPadding(new Insets(5));
		pane.setHgap(5);
		pane.setVgap(8);
		
		//Adding the button to the Grid [ADA].
		pane.add(choose, 0, 0);
		pane.add(under, 0, 1);

		//Using static GridPane Methods to centralize the Button and Text [ADA].
		GridPane.setHalignment(choose, HPos.CENTER);
		GridPane.setValignment(choose, VPos.CENTER);
		GridPane.setHalignment(under, HPos.CENTER);
		GridPane.setValignment(under, VPos.CENTER);
		
		//Aligning the table to the center of the GUI [ADA]. 
		pane.setAlignment(Pos.CENTER);
		
		Scene sc = new Scene(pane, 350, 150); 
		primaryStage.setScene(sc);
		primaryStage.show();
	}
	
	//[FA]
	//Method used in the chooseAction event to open the file on the users system [FM].
	public void openFile(File file) {
		if(file.exists()){
			//Opening the '.csv' file on the users system [FM].
			getHostServices().showDocument(file.toURI().toString());
			under.setText("Successfully opened file");
		}
		else {
			//Display message of that file does not exist on the GUI [FM].
			under.setText("File does not exist");
		}
	}
	
	//Event after clicking the button to upload the '.csv' file [FM]. 
	public void chooseAction(ActionEvent e) {
		//Opens the file directory navigation [FM].
		File selectedFile = fileChooser.showOpenDialog(primaryStage);
		if(selectedFile != null && selectedFile.getName().endsWith(".csv")){
			openFile(selectedFile);
		}
		else if(!selectedFile.getName().endsWith(".csv")) {
			//If the user brute forces a file, the GUI will display a wrong file type message [FM].
			under.setText("Wrong file type");
		}
	}
	
	//To be able to run and test the program on Eclipse. Does not serve any other purpose [FM].
	public static void main(String[] args) {
		launch(args);
	}
}
