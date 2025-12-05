package team07.sta.ui.viewmodels;

import java.io.File;

//Contributing Author: Alfarzana Siddique[als], Fariha Mahmood [fa]

import java.util.ArrayList;

import com.graphbuilder.struc.LinkedList.Node;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import team07.sta.dataaccess.XLSXDistributionWriter;
import team07.sta.model.DistributionService;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;


public class AllDistributionsViewModel {
	
	private final MainViewModel vm; 
	
	//Observable list of all the rows that'll appear in the UI TableView
	private final ObservableList<DistributionRow> rows = FXCollections.observableArrayList();
	private final DistributionService distService;
	
	//inner class to represent one row of the table
	//can represent a row for either raw distribution or area distribution
	//structure will be: 
	// |     | EXCEEDS | MEETS | MARGINAL | FAILS | N |
	// | KEY |    0    |  0    |     0    |   0   |	  |
	public class DistributionRow{
		
		
		//TableView only works with StringProperty and IntegerProperty
		//So we need this inner class to be able to parse all the Object type rows
		//As StringProperties and IntegerProperties 
		private final StringProperty key = new SimpleStringProperty();
		private final IntegerProperty exceeds = new SimpleIntegerProperty(); 
		private final IntegerProperty meets = new SimpleIntegerProperty(); 
		private final IntegerProperty marginal = new SimpleIntegerProperty(); 
		private final IntegerProperty fails = new SimpleIntegerProperty(); 
		private final IntegerProperty total = new SimpleIntegerProperty(); 
		
		public StringProperty getKeyProperty() {
			return key; 
		}
		
		public IntegerProperty getExceedsProperty() {
			return exceeds;
		}
		
		public IntegerProperty getMeetsProperty() {
			return meets;
		}
		
		public IntegerProperty getMarginalProperty() {
			return marginal;
		}
		
		public IntegerProperty getFailsProperty() {
			return fails;
		}
		
		public IntegerProperty getTotalProperty() {
			return total;
		}
		
		//Convert one row of data stored in an ArrayList row returned by DistributionService
		// this is so that it can be built using TableView
		public void updateData(ArrayList<Object> data) {
			key.set(data.get(0).toString());
			exceeds.set((Integer) data.get(1));
			meets.set((Integer) data.get(2));
			marginal.set((Integer) data.get(3));
			fails.set((Integer) data.get(4));
			total.set((Integer) data.get(5));

		}
		
	}
	
	public AllDistributionsViewModel(MainViewModel vm) {
		this.vm = vm; 
		this.distService = vm.getDistributionService();
	}
	
	public ObservableList<DistributionRow> getRows(){
		return rows;
	}
	
	//Rebuilding table everytime its called
	public void makeRow() {
		
		//clear rows to start
		rows.clear();
		
		
		
		
		//has an array of row in an array
		ArrayList<ArrayList<Object>> table = distService.toSave();
		
		//skip header row so i = 1
		for (int i = 1; i<table.size(); i++) {
			
			//this is an Object datatype 
			ArrayList<Object> rawRow = table.get(i);
			
			//Converting to DistributionRow so it can be used for TableView 
			//in AllDistributionsViewBuilder
			DistributionRow row = new DistributionRow(); 
			
			//method in DistributionRow
			row.updateData(rawRow);
			
			rows.add(row);
		}
	}

	public Node build() {
		// TODO Auto-generated method stub
		return null;
	}
	
	//Method that allows the distributions to be saved to an excel file through
	//the use of the XLSXDistributionWriter class [fa]
	public void saveAllDistribution(File outputFile) {
		XLSXDistributionWriter writer = new XLSXDistributionWriter();
		writer.writeAllDistributions(distService, outputFile.getAbsolutePath());
	}
	
}
