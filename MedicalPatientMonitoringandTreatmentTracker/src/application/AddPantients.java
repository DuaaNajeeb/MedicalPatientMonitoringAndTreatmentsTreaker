package application;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class AddPantients extends BorderPane {

	public AddPantients(Stage stage) {
		this.setStyle("-fx-background-color: #D8BFD8;");
		Label lbPatientId = new Label(" patient Id : ");
		lbPatientId.setPrefWidth(150);
		lbPatientId.setPrefHeight(30);

		lbPatientId.setStyle("-fx-background-color: #B0E0E6; " + "-fx-border-color: #6A5ACD; " + "-fx-border-width: 2; "
				+ "-fx-background-radius: 10; " + "-fx-border-radius: 10;");

		lbPatientId.setTextFill(Color.web("#8A2BE2"));

		lbPatientId.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.ITALIC, 12));
		TextField txpatientID = new TextField();

		Label lbPatientName = new Label(" patient Name : ");
		lbPatientName.setPrefWidth(150);
		lbPatientName.setPrefHeight(30);

		lbPatientName.setStyle("-fx-background-color: #B0E0E6; " + "-fx-border-color: #6A5ACD; "
				+ "-fx-border-width: 2; " + "-fx-background-radius: 10; " + "-fx-border-radius: 10;");

		lbPatientName.setTextFill(Color.web("#8A2BE2"));

		lbPatientName.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.ITALIC, 12));

		TextField txpatientName = new TextField();

		Label lbPatientAge = new Label(" patient age : ");
		lbPatientAge.setPrefWidth(150);
		lbPatientAge.setPrefHeight(30);

		lbPatientAge.setStyle("-fx-background-color: #B0E0E6; " + "-fx-border-color: #6A5ACD; "
				+ "-fx-border-width: 2; " + "-fx-background-radius: 10; " + "-fx-border-radius: 10;");

		lbPatientAge.setTextFill(Color.web("#8A2BE2"));

		lbPatientAge.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.ITALIC, 12));

		TextField txpatientAge = new TextField();

		Label lbPatientCondition = new Label(" Conditions : ");
		lbPatientCondition.setPrefWidth(150);
		lbPatientCondition.setPrefHeight(30);

		lbPatientCondition.setStyle("-fx-background-color: #B0E0E6; " + "-fx-border-color: #6A5ACD; "
				+ "-fx-border-width: 2; " + "-fx-background-radius: 10; " + "-fx-border-radius: 10;");

		lbPatientCondition.setTextFill(Color.web("#8A2BE2"));

		lbPatientCondition.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.ITALIC, 12));

		TextField txpatientCondition = new TextField();

		Button add = new Button(" ADD ");
		add.setPrefWidth(150);
		add.setPrefHeight(30);

		add.setStyle("-fx-background-color: #B0E0E6; " + "-fx-border-color: #6A5ACD; " + "-fx-border-width: 2; "
				+ "-fx-background-radius: 10; " + "-fx-border-radius: 10;");

		add.setTextFill(Color.web("#8A2BE2"));

		add.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.ITALIC, 12));
		add.setOnAction(x -> {
			int errorCounter = 0;

			if (!PatientNode.isValidIDPatient(txpatientID.getText().trim()) ) {
				errorCounter++;
				MainDashboard.alertType(" in valid paitent id or duplicated ", " loooook!!!");
			}
			else if (duplicateid(txpatientID.getText().trim())) {
				errorCounter++;
				MainDashboard.alertType("  duplicated ID ", " loooook!!!");
			}
			if (!PatientNode.isValidName(txpatientName.getText().trim())) {
				errorCounter++;
				MainDashboard.alertType(" in valid paitent Name ", " loooook!!!");
			}
			if (!PatientNode.isValidAge(txpatientAge.getText().trim())) {
				errorCounter++;
				MainDashboard.alertType(" in valid paitent age ", " loooook!!!");
			}

			if (!PatientNode.isValidCondition(txpatientCondition.getText().trim())) {
				errorCounter++;
				MainDashboard.alertType(" in valid paitent Condition ", " loooook!!!");
			}

			if (errorCounter == 0) {
				if(matchCondition(txpatientCondition.getText().trim())) {
					PatientNode patient = new PatientNode(txpatientID.getText().trim(), txpatientName.getText().trim(),
							txpatientAge.getText().trim(), txpatientCondition.getText().trim());
					MainDashboard.patientList.insertSorted(patient);
					MainDashboard.alertType(" add patient succefullt operation :)  ", " good job !!!");
				}
				else
					MainDashboard.alertType(" this condiation does not exisit  ", " Yeeeeeeeeeeeeeee!!!");
				

			}
			errorCounter = 0;

		});

		Button btback = new Button(" BACK ");
		btback.setPrefWidth(250);
		btback.setPrefHeight(70);

		btback.setStyle("-fx-background-color: #B0E0E6; " + "-fx-border-color: #6A5ACD; " + "-fx-border-width: 2; "
				+ "-fx-background-radius: 10; " + "-fx-border-radius: 10;");

		btback.setTextFill(Color.web("#8A2BE2"));

		btback.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.ITALIC, 18));

		btback.setOnAction(i -> {
			MainDashboard momo = new MainDashboard(stage);

			Scene s = new Scene(momo);

			stage.setScene(s);

			stage.setMaximized(true);
			stage.setFullScreen(true);
			stage.show();

		});

		VBox vblable = new VBox(20, lbPatientId, lbPatientName, lbPatientAge, lbPatientCondition);
		vblable.setAlignment(Pos.CENTER);
		VBox vbTextField = new VBox(20, txpatientID, txpatientName, txpatientAge, txpatientCondition);
		vbTextField.setAlignment(Pos.CENTER);
		HBox hbox = new HBox(20, vblable, vbTextField, add);
		hbox.setAlignment(Pos.CENTER);

		this.setCenter(hbox);
		this.setLeft(btback);

	}
	public boolean matchCondition(String condName) {
		for (Condition condition : MainDashboard.conditionList) {
			if (condition.getConditionName().trim().equals(condName)) {
				return true;
			}

		}

		return false;

	}
	
	public boolean duplicateid(String id) {
		
		for (PatientNode check : MainDashboard.patientList) {
			if(check.getPatientID().trim().equalsIgnoreCase(id)) {
				return true;
			}
			
		}
		return false;
		

	}

}
