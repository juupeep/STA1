package fchoose;
/*
 This class tests out how the file chooser in javafx can be implemented 
 to allow the users of the STA to upload '.xlsx' files to the GUI [FM]. 
 Here however, for testing purposes we will simply open the file 
 to show case successful utilization of the file chooser function [FM]. 
 @author Fariha Mahmood 3786179 - [FM].
 @author Adeeba Ahmed 3783784 - [ADA].
*/

//[FM]
import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.stage.FileChooser;
import javafx.scene.Scene;
import javafx.scene.layout.FlowPane;
import javafx.scene.control.Button;
import javafx.scene.text.Text;
import javafx.event.ActionEvent;
import javafx.geometry.*;

public class FileBrowser extends Application{
	
	//These attributes are outside the start method so that the action of 
	//clicking the button can be done outside the start method [FM].
	
	//Interacts with the user's operating system. [FM].
	private Desktop desktop = Desktop.getDesktop();
	
	//Button to open the file directories to be able to choose the '.xlsx' file [FM].
	private Button choose;
	
	//Navigation of the file directories [FM].
	private FileChooser fileChooser;
	private Stage primaryStage;
	
	//Text under the button to display instructions and messages of success or failure in
	//opening the file [FM].
	private Text under;
	
	@Override 
	public void start(Stage primaryStage) {
		primaryStage.setTitle("File Chooser Test");
		fileChooser = new FileChooser();
		
		//Linking the button to the action of opening the file directories [FM].
		choose = new Button("Select Transcript");
		choose.setOnAction(this::chooseAction);
		
		//Limiting the file choosing to only '.xlsx' files [FM].
		fileChooser.getExtensionFilters().add(
			new FileChooser.ExtensionFilter("Excel Files (*.xlsx)", "*.xlsx"));
		
		under = new Text("Allowed extensions: '*xlsx'");
	}
	
	//Method used in the chooseAction event to handle exceptions when trying to open the file [FM].
	public void openFile(File file) {
		try {
			//Opening the '.xlsx' file on the users operating system [FM].
			desktop.open(file);
			under.setText("Successfully opened file");
		}
		catch(IOException e) {
			//Could not open file, set text in GUI to let user know [FM].
			under.setText("Error opening the file");
			e.printStackTrace();
		}
	}
	
	//Event after clicking the button to upload the '.xlsx' file [FM]. 
	public void chooseAction(ActionEvent e) {
		//Opens the file directory navigation [FM].
		File selectedFile = fileChooser.showOpenDialog(primaryStage);
		if(selectedFile != null && selectedFile.getName().endsWith(".xlsx")){
			openFile(selectedFile);
		}
		else if(!selectedFile.getName().endsWith(".xlsx")) {
			under.setText("Wrong file type");
		}
	}
}
