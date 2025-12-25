package application;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class Report extends BorderPane {
	private TableView<ConditionReport> conditionReport = new TableView<ConditionReport>();
	private TableView<TreatmentsPatientReport> treatmentsReport = new TableView<TreatmentsPatientReport>();

	public Report(Stage stage) {

		Button btpatientBasedCondition = new Button(" patientBased condition ");

		btpatientBasedCondition.setPrefWidth(250);
		btpatientBasedCondition.setPrefHeight(70);

		btpatientBasedCondition.setStyle("-fx-background-color: #B0E0E6; " + "-fx-border-color: #6A5ACD; "
				+ "-fx-border-width: 2; " + "-fx-background-radius: 10; " + "-fx-border-radius: 10;");

		btpatientBasedCondition.setTextFill(Color.web("#8A2BE2"));

		btpatientBasedCondition.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.ITALIC, 18));
		btpatientBasedCondition.setOnAction(q -> {

			ViewAllPatientsWithaSpecificCondition soso = new ViewAllPatientsWithaSpecificCondition(stage);
			Scene s = new Scene(soso);

			stage.setScene(s);

			stage.setMaximized(true);
			stage.setFullScreen(true);
			stage.show();

		});

		Label lbCondReport = new Label(" Condition Report sorting in ascending order ");
		lbCondReport.setTextFill(Color.web("#6A0DAD"));
		lbCondReport.setFont(Font.font("Verdana", FontWeight.BOLD, 28));

		TableColumn<ConditionReport, String> condition = new TableColumn<ConditionReport, String>("condition");
		TableColumn<ConditionReport, String> patientCounter = new TableColumn<ConditionReport, String>(
				"patientCounter");
		TableColumn<ConditionReport, String> treatments = new TableColumn<ConditionReport, String>("treatments");
		TableColumn<ConditionReport, String> mediciation = new TableColumn<ConditionReport, String>("mediciation");

		condition.setCellValueFactory(new PropertyValueFactory<>("condition"));
		patientCounter.setCellValueFactory(new PropertyValueFactory<>("patientCounter"));
		treatments.setCellValueFactory(new PropertyValueFactory<>("treatments"));
		mediciation.setCellValueFactory(new PropertyValueFactory<>("mediciation"));

		conditionReport.getColumns().addAll(condition, patientCounter, treatments, mediciation);

		Button btBack = new Button(" Back");

		btBack.setPrefWidth(250);
		btBack.setPrefHeight(70);

		btBack.setStyle("-fx-background-color: #B0E0E6; " + "-fx-border-color: #6A5ACD; " + "-fx-border-width: 2; "
				+ "-fx-background-radius: 10; " + "-fx-border-radius: 10;");

		btBack.setTextFill(Color.web("#8A2BE2"));

		btBack.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.ITALIC, 18));
		btBack.setOnAction(u -> {
			MainDashboard m = new MainDashboard(stage);
			Scene s = new Scene(m);

			stage.setScene(s);

			stage.setMaximized(true);
			stage.setFullScreen(true);
			stage.show();
		});
		condReport();
		tretReport();

		TableColumn<TreatmentsPatientReport, String> patientName = new TableColumn<TreatmentsPatientReport, String>(
				"patientName");
		TableColumn<TreatmentsPatientReport, String> conditionName = new TableColumn<TreatmentsPatientReport, String>(
				"conditionName");
		TableColumn<TreatmentsPatientReport, String> treatmentsName = new TableColumn<TreatmentsPatientReport, String>(
				"treatmentsName");
		TableColumn<TreatmentsPatientReport, String> medicationName = new TableColumn<TreatmentsPatientReport, String>(
				"medicationName");

		patientName.setCellValueFactory(new PropertyValueFactory<>("patientName"));
		conditionName.setCellValueFactory(new PropertyValueFactory<>("conditionName"));
		treatmentsName.setCellValueFactory(new PropertyValueFactory<>("treatmentsName"));
		medicationName.setCellValueFactory(new PropertyValueFactory<>("medicationName"));

		treatmentsReport.getColumns().addAll(patientName, conditionName, treatmentsName, medicationName);

		btBack.setOnAction(o -> {
			MainDashboard m = new MainDashboard(stage);
			Scene s = new Scene(m);

			stage.setScene(s);

			stage.setMaximized(true);
			stage.setFullScreen(true);
			stage.show();
		});
		HBox hbbasedCondtion=new HBox(20,btBack , btpatientBasedCondition );
		

		VBox vbattr = new VBox(10, hbbasedCondtion, lbCondReport, conditionReport, treatmentsReport);

		this.setLeft(vbattr);

	}

	public void tretReport() {
		ObservableList<TreatmentsPatientReport> observableTreatReport = FXCollections.observableArrayList();

		for (PatientNode patients : MainDashboard.patientList) {
			String patientName = patients.getName();
			String conditionName = patients.getCondiationName();
			String medName = getMedicationAndNamefortreatmentsReport(patients.getMedications());
			String treatName = getTreatmentsNamefortreatmentsReport(patients.getTreatments());

			observableTreatReport.add(new TreatmentsPatientReport(patientName, conditionName, treatName, medName));
		}
		treatmentsReport.setItems(observableTreatReport);

	}

	public void condReport() {
		ObservableList<ConditionReport> observableConditionReport = FXCollections.observableArrayList();
		for (Condition repPatientNode : MainDashboard.conditionList) {

			String condName = repPatientNode.getConditionName();
			String treatName = getMedicationAndTreatmentsName(repPatientNode.getRecommendedTreatments());
			String medicationName = getMedicationAndTreatmentsName(repPatientNode.getRecommendedMedication());
			int patientCounter = 0;

			for (PatientNode patient : MainDashboard.patientList) {
				if (patient.getCondiationName().trim().equalsIgnoreCase(condName.trim())) {
					patientCounter++;
				}

			}
			observableConditionReport.add(new ConditionReport(condName, Integer.valueOf(patientCounter).toString(),
					treatName, medicationName));

		}

		conditionReport.setItems(observableConditionReport);

	}

	public String getMedicationAndNamefortreatmentsReport(DCDoubleLinkedList<Medications> medicationInfo) {
		if (medicationInfo == null || medicationInfo.isEmpty()) {
			return null;

		}
		StringBuilder medicationname = new StringBuilder();
		for (Medications name : medicationInfo) {

			medicationname.append(name.getMedicationsName()).append(", ");

		}

		if (medicationname.length() > 2) {
			medicationname.setLength(medicationname.length() - 2);

		}
		return medicationname.toString();

	}

	public String getTreatmentsNamefortreatmentsReport(DCDoubleLinkedList<Treatments> treatmentsInfo) {
		if (treatmentsInfo == null || treatmentsInfo.isEmpty()) {
			return null;

		}
		StringBuilder Treatmentsname = new StringBuilder();
		for (Treatments name : treatmentsInfo) {

			Treatmentsname.append(name.getType()).append(", ");

		}

		if (Treatmentsname.length() > 2) {
			Treatmentsname.setLength(Treatmentsname.length() - 2);

		}
		return Treatmentsname.toString();

	}

	public String getMedicationAndTreatmentsName(DCDoubleLinkedList<String> getInfo) {
		if (getInfo == null || getInfo.isEmpty()) {
			return null;

		}
		StringBuilder medicationname = new StringBuilder();
		for (String name : getInfo) {

			medicationname.append(name).append(", ");

		}

		if (medicationname.length() > 2) {
			medicationname.setLength(medicationname.length() - 2);

		}
		return medicationname.toString();

	}

}