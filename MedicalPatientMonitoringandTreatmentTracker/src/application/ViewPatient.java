package application;

import java.util.Observable;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class ViewPatient extends BorderPane {
	private TableView<PatientNode> patientsTable = new TableView<PatientNode>();
	private TableView<Medications> medication = new TableView<Medications>();
	private TableView<Treatments> treatments = new TableView<Treatments>();
	private TableView<Symptoms> symptoms = new TableView<Symptoms>();

	public ViewPatient(Stage stage) {
		this.setStyle("-fx-background-color: #87CEFA;");
		Button btBack = new Button(" Back");

		btBack.setPrefWidth(250);
		btBack.setPrefHeight(70);

		btBack.setStyle("-fx-background-color: #B0E0E6; " + "-fx-border-color: #6A5ACD; " + "-fx-border-width: 2; "
				+ "-fx-background-radius: 10; " + "-fx-border-radius: 10;");

		btBack.setTextFill(Color.web("#8A2BE2"));

		btBack.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.ITALIC, 18));
		btBack.setOnAction(o -> {
			MainDashboard m = new MainDashboard(stage);
			Scene s = new Scene(m);

			stage.setScene(s);

			stage.setMaximized(true);
			stage.setFullScreen(true);
			stage.show();
		});

		TableColumn<PatientNode, String> patientID = new TableColumn<PatientNode, String>("patientID");
		TableColumn<PatientNode, String> name = new TableColumn<PatientNode, String>("name");
		TableColumn<PatientNode, String> age = new TableColumn<PatientNode, String>("age");
		TableColumn<PatientNode, String> condiationName = new TableColumn<PatientNode, String>("condiationName");

		patientID.setCellValueFactory(new PropertyValueFactory<>("patientID"));
		name.setCellValueFactory(new PropertyValueFactory<>("name"));
		age.setCellValueFactory(new PropertyValueFactory<>("age"));
		condiationName.setCellValueFactory(new PropertyValueFactory<>("condiationName"));

		patientsTable.getColumns().addAll(patientID, name, age, condiationName);
		transDatatoobservable(MainDashboard.patientList);

		TableColumn<Medications, String> medicationsID = new TableColumn<Medications, String>("medicationsID");
		TableColumn<Medications, String> medicationsName = new TableColumn<Medications, String>("medicationsName");
		TableColumn<Medications, String> dosage = new TableColumn<Medications, String>("dosage");
		TableColumn<Medications, String> frequency = new TableColumn<Medications, String>("frequency");

		medicationsID.setCellValueFactory(new PropertyValueFactory<>("medicationsID"));
		medicationsName.setCellValueFactory(new PropertyValueFactory<>("medicationsName"));
		frequency.setCellValueFactory(new PropertyValueFactory<>("frequency"));
		dosage.setCellValueFactory(new PropertyValueFactory<>("dosage"));

		medication.getColumns().addAll(medicationsID, medicationsName, dosage, frequency);

		TableColumn<Treatments, String> treatmentID = new TableColumn<Treatments, String>("treatmentID");
		TableColumn<Treatments, String> type = new TableColumn<Treatments, String>("type");
		TableColumn<Treatments, String> startDate = new TableColumn<Treatments, String>("startDate");
		TableColumn<Treatments, String> endDate = new TableColumn<Treatments, String>("endDate");

		treatmentID.setCellValueFactory(new PropertyValueFactory<>("treatmentID"));
		type.setCellValueFactory(new PropertyValueFactory<>("type"));
		startDate.setCellValueFactory(new PropertyValueFactory<>("startDate"));
		endDate.setCellValueFactory(new PropertyValueFactory<>("endDate"));

		treatments.getColumns().addAll(treatmentID, type, startDate, endDate);

		// patientsTable.getSelectionModel().

		TableColumn<Symptoms, String> symptomDescription = new TableColumn<Symptoms, String>("symptomDescription");
		TableColumn<Symptoms, String> DateOfSymptomOnset = new TableColumn<Symptoms, String>("DateOfSymptomOnset");
		symptomDescription.setCellValueFactory(new PropertyValueFactory<>("symptomDescription"));
		DateOfSymptomOnset.setCellValueFactory(new PropertyValueFactory<>("DateOfSymptomOnset"));
		symptoms.getColumns().addAll(symptomDescription, DateOfSymptomOnset);

		patientsTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {

			if (newSelection != null) {

				showMedicationAndTreatments(newSelection);
			} else {

				treatments.getItems().clear();
				medication.getItems().clear();
			}
		});

		// delete add update search
//		TextField txEnterId=new TextField();
//		Button btdelete=new Button("delete");
//		btdelete.setPrefWidth(70);
//		btdelete.setPrefHeight(70);
//
//		btdelete.setStyle("-fx-background-color: #B0E0E6; " + "-fx-border-color: #6A5ACD; " + "-fx-border-width: 2; "
//				+ "-fx-background-radius: 10; " + "-fx-border-radius: 10;");
//
//		btdelete.setTextFill(Color.web("#8A2BE2"));
//
//		btdelete.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.ITALIC, 12));
//        VBox vbbt=new VBox(txEnterId ,btdelete );

		ComboBox<String> entityOfPatient = new ComboBox<String>();
		// entityOfPatient.settex

		VBox vbbtDelete = new VBox(10);
		VBox vbbtSearch = new VBox(10);
		VBox vbbtAdd = new VBox(10);
		HBox hbbuttonControl = new HBox(10, btBack);
		HBox hbTabel = new HBox(10, patientsTable, medication, treatments, symptoms);

		VBox vbattr = new VBox(10, hbbuttonControl, entityOfPatient, hbTabel, vbbtDelete, vbbtSearch);

		entityOfPatient.getItems().addAll("ADD", "DELETE", "UPDATE", "SEARCH");

		entityOfPatient.setOnAction(N -> {
			// String resultOfCombo=entityOfPatient.getValue();

			switch (entityOfPatient.getValue()) {

			case "ADD": {
				vbbtDelete.setVisible(false);
				vbbtSearch.setVisible(false);
				vbbtAdd.setVisible(true);
				
				AddPantients addpat=new AddPantients(stage);
			
				Scene s = new Scene(addpat);

			
				stage.setScene(s);

				stage.setMaximized(true);
				stage.setFullScreen(true);
				stage.show();
			}
				break;

			case "DELETE": {
				vbbtSearch.setVisible(false);
				vbbtDelete.setVisible(true);
				vbbtAdd.setVisible(false);
				TextField txEnterId = new TextField();
				Button btdelete = new Button("delete");
				btdelete.setPrefWidth(70);
				btdelete.setPrefHeight(70);

				btdelete.setStyle("-fx-background-color: #B0E0E6; " + "-fx-border-color: #6A5ACD; "
						+ "-fx-border-width: 2; " + "-fx-background-radius: 10; " + "-fx-border-radius: 10;");

				btdelete.setTextFill(Color.web("#8A2BE2"));

				btdelete.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.ITALIC, 12));

				btdelete.setOnAction(o -> {
					if ((!txEnterId.getText().trim().isEmpty())
							&& PatientNode.isValidIDPatient(txEnterId.getText().trim())) {
						matchID(txEnterId.getText().trim());

					} else {
						MainDashboard.alertType(" the text field is empty or in valid ", " error");

					}

				});

				vbbtDelete.getChildren().addAll(txEnterId, btdelete);

			}
				break;

			case "UPDATE": {
				vbbtDelete.setVisible(false);
				vbbtSearch.setVisible(false);
				vbbtAdd.setVisible(false);

			}
				break;

			case "SEARCH": {
				vbbtDelete.setVisible(false);
				vbbtSearch.setVisible(true);
				vbbtAdd.setVisible(false);
				TextField txSearch = new TextField();
				TextField txresultSearch = new TextField();

				Button btsearch = new Button("search by id");
				btsearch.setPrefWidth(70);
				btsearch.setPrefHeight(70);

				btsearch.setStyle("-fx-background-color: #B0E0E6; " + "-fx-border-color: #6A5ACD; "
						+ "-fx-border-width: 2; " + "-fx-background-radius: 10; " + "-fx-border-radius: 10;");

				btsearch.setTextFill(Color.web("#8A2BE2"));

				btsearch.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.ITALIC, 12));

				btsearch.setOnAction(r -> {
					boolean isfound = false;
					if ((!txSearch.getText().trim().isEmpty())
							&& PatientNode.isValidIDPatient(txSearch.getText().trim())) {
						for (PatientNode searchPatient : MainDashboard.patientList) {
							if (searchPatient.getPatientID().trim().equals(txSearch.getText().trim())) {
								txresultSearch.setText(searchPatient.toString());
								isfound = true;
								return;
							}
						}
						if (!isfound) {
							MainDashboard.alertType(" patient id does not found" + txSearch.getText().trim(), " error");

						}
					} else {
						MainDashboard.alertType(" the text field is empty or in valid ", " error");

					}

				});

				vbbtSearch.getChildren().addAll(txSearch, btsearch, txresultSearch);

			}
				break;

			default: {
				MainDashboard.alertType("this case dosnt exisit :(", "Error");
			}

			}

		});

		vbattr.setAlignment(Pos.TOP_LEFT);
		// this.setCenter(hbbuttonControl);
		this.setLeft(vbattr);

	}

	public void matchID(String id) {
		PatientNode deletePatient = null;
		for (PatientNode patients : MainDashboard.patientList) {
			if (patients.getPatientID().trim().equals(id.trim())) {
				deletePatient = patients;
				break;
			}

		}
		if (deletePatient != null) {
			MainDashboard.patientList.delete(deletePatient);
			transDatatoobservable(MainDashboard.patientList);
			MainDashboard.alertType(" delete Patinet with id : " + id, " woooow");

		} else

			MainDashboard.alertType(" THIS ID PATIENT DOES NT EXISIT", " Error");

	}

	private void showMedicationAndTreatments(PatientNode patient) {

		ObservableList<Treatments> observableTreatments = FXCollections.observableArrayList();
		if(patient.getTreatments()!=null) {
			for (Treatments treatments : patient.getTreatments()) {
				observableTreatments.add(treatments);

			}
			treatments.setItems(observableTreatments);
		}
		else {
			MainDashboard.alertType("this patient does not have ay treatments !", "looooook !!!");
		}
		

		ObservableList<Medications> observableMedication = FXCollections.observableArrayList();
		
		if(patient.getMedications()!=null) {
			for (Medications med : patient.getMedications()) {

				observableMedication.add(med);
			}
			medication.setItems(observableMedication);

		}
		else {
			MainDashboard.alertType("this patient doesnot have any mediacation yet :(", "loook!!!!");
		}

	
		ObservableList<Symptoms> observableSymptoms = FXCollections.observableArrayList();
		if(patient.getSymptoms()!=null) {
			for (Symptoms symptoms : patient.getSymptoms()) {
				observableSymptoms.add(symptoms);

			}

			symptoms.setItems(observableSymptoms);
		}
		else
			MainDashboard.alertType("this patient does not have any symptoms :(", " looook!!!");

	

	}

	private void transDatatoobservable(DCDoubleLinkedList<PatientNode> list) {
		ObservableList<PatientNode> observablePatient = FXCollections.observableArrayList();
		for (PatientNode patientNode : list) {
			observablePatient.add(patientNode);

		}

		patientsTable.setItems(observablePatient);

	}

}
