package application;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class ViewAllPatientsWithaSpecificCondition extends BorderPane {
	private TableView<PatientNode> patientNode = new TableView<PatientNode>();

	public ViewAllPatientsWithaSpecificCondition(Stage stage) {
		
		
		Button btback=new Button(" back ");
		btback.setPrefWidth(250);
		btback.setPrefHeight(70);

		btback.setStyle("-fx-background-color: #B0E0E6; " + "-fx-border-color: #6A5ACD; " + "-fx-border-width: 2; "
				+ "-fx-background-radius: 10; " + "-fx-border-radius: 10;");

		btback.setTextFill(Color.web("#8A2BE2"));

		btback.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.ITALIC, 18));
		
		btback.setOnAction(e->{
			Report m = new Report(stage);
			Scene s = new Scene(m);

			stage.setScene(s);

			stage.setMaximized(true);
			stage.setFullScreen(true);
			stage.show();
		});
		

		ComboBox<String> conditionList = new ComboBox<String>();
		conditionList.getItems().addAll("Diabetes", "Hypertension", "Asthma", "Heart Disease", "Migraine" , "C1" , "C2");

		TableColumn<PatientNode, String> patientID = new TableColumn<PatientNode, String>("patientID");
		TableColumn<PatientNode, String> name = new TableColumn<PatientNode, String>("name");
		TableColumn<PatientNode, String> age = new TableColumn<PatientNode, String>("age");
		TableColumn<PatientNode, String> condiationName = new TableColumn<PatientNode, String>("condiationName");

		patientID.setCellValueFactory(new PropertyValueFactory<>("patientID"));
		name.setCellValueFactory(new PropertyValueFactory<>("name"));
		age.setCellValueFactory(new PropertyValueFactory<>("age"));
		condiationName.setCellValueFactory(new PropertyValueFactory<>("condiationName"));

		patientNode.getColumns().addAll(patientID, name, age, condiationName);
		conditionList.setOnAction(e->{
			showPatientByCondition(conditionList.getSelectionModel().getSelectedItem());
		});
		
		
		
		
		
		VBox vbAttr = new VBox(10,btback, conditionList, patientNode);

		this.setCenter(vbAttr);

	}
	
	
	public void showPatientByCondition(String selection) {
		ObservableList<PatientNode>observablePatient=FXCollections.observableArrayList();
		for (PatientNode patientNode : MainDashboard.patientList) {
			if(patientNode.getCondiationName().trim().equalsIgnoreCase(selection)) {
				observablePatient.add(patientNode);
			}
			
		}
		
		patientNode.setItems(observablePatient);
		
	}

}
