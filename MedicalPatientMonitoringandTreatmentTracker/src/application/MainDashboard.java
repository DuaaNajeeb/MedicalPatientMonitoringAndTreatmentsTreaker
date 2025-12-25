package application;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.LinkedList;
import java.util.Scanner;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class MainDashboard extends BorderPane {
	static DCDoubleLinkedList<Condition> conditionList = new DCDoubleLinkedList<Condition>();
	static  DCDoubleLinkedList<PatientNode> patientList = new DCDoubleLinkedList<PatientNode>();

	public MainDashboard(Stage stage) {
		this.setStyle("-fx-background-color: #87CEFA;");

		Button btCondition = new Button("read condition File");

		btCondition.setPrefWidth(250);
		btCondition.setPrefHeight(70);

		btCondition.setStyle("-fx-background-color: #B0E0E6; " + "-fx-border-color: #6A5ACD; " + "-fx-border-width: 2; "
				+ "-fx-background-radius: 10; " + "-fx-border-radius: 10;");

		btCondition.setTextFill(Color.web("#8A2BE2"));

		btCondition.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.ITALIC, 18));
		btCondition.setOnAction(e -> {

			ReadConditionFile(stage);
			System.out.println(conditionList.isEmpty());

		});

		Button btReadPatient = new Button("Patient File");
		btReadPatient.setPrefWidth(250);
		btReadPatient.setPrefHeight(70);

		btReadPatient.setStyle("-fx-background-color: #B0E0E6; " + "-fx-border-color: #6A5ACD; "
				+ "-fx-border-width: 2; " + "-fx-background-radius: 10; " + "-fx-border-radius: 10;");

		btReadPatient.setTextFill(Color.web("#8A2BE2"));

		btReadPatient.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.ITALIC, 18));

		btReadPatient.setOnAction(r -> {
			readPatientFile(stage);
		});

		Button btReadTreatments = new Button(" Treatments File ");
		btReadTreatments.setPrefWidth(250);
		btReadTreatments.setPrefHeight(70);

		btReadTreatments.setStyle("-fx-background-color: #B0E0E6; " + "-fx-border-color: #6A5ACD; "
				+ "-fx-border-width: 2; " + "-fx-background-radius: 10; " + "-fx-border-radius: 10;");

		btReadTreatments.setTextFill(Color.web("#8A2BE2"));

		btReadTreatments.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.ITALIC, 18));

		btReadTreatments.setOnAction(i -> {
			readTreatmentsFile(stage);
		});

		Button btReadMedicationFile = new Button(" Read Mediciation File");
		btReadMedicationFile.setPrefWidth(250);
		btReadMedicationFile.setPrefHeight(70);

		btReadMedicationFile.setStyle("-fx-background-color: #B0E0E6; " + "-fx-border-color: #6A5ACD; "
				+ "-fx-border-width: 2; " + "-fx-background-radius: 10; " + "-fx-border-radius: 10;");

		btReadMedicationFile.setTextFill(Color.web("#8A2BE2"));

		btReadMedicationFile.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.ITALIC, 18));

		btReadMedicationFile.setOnAction(i -> {
			ReadMedicationFile(stage);
		});

		Button btreadFileSymptoms = new Button(" read Symptoms File ");
		btreadFileSymptoms.setPrefWidth(250);
		btreadFileSymptoms.setPrefHeight(70);

		btreadFileSymptoms.setStyle("-fx-background-color: #B0E0E6; " + "-fx-border-color: #6A5ACD; "
				+ "-fx-border-width: 2; " + "-fx-background-radius: 10; " + "-fx-border-radius: 10;");

		btreadFileSymptoms.setTextFill(Color.web("#8A2BE2"));

		btreadFileSymptoms.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.ITALIC, 18));

		btreadFileSymptoms.setOnAction(q -> {
			ReadSymptomsFile(stage);
		});
		
		
		Button btViewPatientButton=new Button(" view Paitent ");
		btViewPatientButton.setPrefWidth(250);
		btViewPatientButton.setPrefHeight(70);

		btViewPatientButton.setStyle("-fx-background-color: #B0E0E6; " + "-fx-border-color: #6A5ACD; "
				+ "-fx-border-width: 2; " + "-fx-background-radius: 10; " + "-fx-border-radius: 10;");

		btViewPatientButton.setTextFill(Color.web("#8A2BE2"));

		btViewPatientButton.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.ITALIC, 18));
		
		btViewPatientButton.setOnAction(y->{
			ViewPatient m = new ViewPatient(stage);
			Scene s = new Scene(m);

		
			stage.setScene(s);

			stage.setMaximized(true);
			stage.setFullScreen(true);
			stage.show();
		});
		
		
		Button btAddPatints=new Button(" Add Patient ");
		btAddPatints.setPrefWidth(250);
		btAddPatints.setPrefHeight(70);

		btAddPatints.setStyle("-fx-background-color: #B0E0E6; " + "-fx-border-color: #6A5ACD; "
				+ "-fx-border-width: 2; " + "-fx-background-radius: 10; " + "-fx-border-radius: 10;");

		btAddPatints.setTextFill(Color.web("#8A2BE2"));

		btAddPatints.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.ITALIC, 18));
//		btAddPatints.setOnAction(t->{
//			AddPantients toto=new AddPantients(stage);
//			 Scene s = new Scene(toto);
//
//				
//				stage.setScene(s);
//
//				stage.setMaximized(true);
//				stage.setFullScreen(true);
//				stage.show();
//			
//		});
		
		
		
		Button btReprt=new Button(" Report");
		btReprt.setPrefWidth(250);
		btReprt.setPrefHeight(70);

		btReprt.setStyle("-fx-background-color: #B0E0E6; " + "-fx-border-color: #6A5ACD; "
				+ "-fx-border-width: 2; " + "-fx-background-radius: 10; " + "-fx-border-radius: 10;");

		btReprt.setTextFill(Color.web("#8A2BE2"));

		btReprt.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, FontPosture.ITALIC, 18));
		 btReprt.setOnAction(t->{
			 Report rep=new Report(stage);
			 Scene s = new Scene(rep);

				
				stage.setScene(s);

				stage.setMaximized(true);
				stage.setFullScreen(true);
				stage.show();
			 
		 });
		

		VBox vbmainButton = new VBox(20, btCondition, btReadPatient, btReadTreatments, btReadMedicationFile ,btreadFileSymptoms ,btViewPatientButton , btReprt , btAddPatints);
		vbmainButton.setAlignment(Pos.CENTER);
		this.setCenter(vbmainButton);

	}

	

	public void ReadSymptomsFile(Stage stage) {
		File symptomsFile=new File("symptoms.txt");
		if(symptomsFile.exists()) {
			try(Scanner symptomsScanner=new Scanner(symptomsFile)) {
				
				
				int lineCounter=1;
				while(symptomsScanner.hasNextLine()) {
					String arrayOfLine=symptomsScanner.nextLine();
					String []arraySymInfo=arrayOfLine.split(",");
					
					
					int errorCounter=0;
					if(!PatientNode.isValidIDPatient(arraySymInfo[0].trim())) {
						errorCounter++;
						alertType(" patient ID not valid :( in line : "+lineCounter, " Error !!!!!");
					}
					
					if(!Symptoms.isValidSymptomDescription(arraySymInfo[1].trim())) {
						errorCounter++;
						alertType("in valid symptomDescription :( in line : "+lineCounter, "Errooor!!!!!!");
					}
					
					if(!Symptoms.isValidDate(arraySymInfo[2].trim())) {
						errorCounter++;
						alertType("this Date not valid Date :(", "EROOOR !!!!");
						
					}
					
					if(errorCounter==0) {
						PatientNode patient=matchID(arraySymInfo[0].trim());
						
						if(patient!=null) {
							Symptoms symptoms=new Symptoms(arraySymInfo[1].trim(),arraySymInfo[2].trim() );
							patient.addSymptoms(symptoms);
						}
						else {
							alertType(" this id patient does not match with patient attrbuite", " wrong entery !!!");
						}
						
						
					}
					else {
						alertType(" there is some errors fix it and run again :(", " EROOR !!!");
					}
					lineCounter++;
					
				}
				System.out.println(" \n finalllly!!!!!!!!!!!!!!!!!!!");
				for (PatientNode patient : patientList) {
					System.out.println(patient);
					
				}
				
				
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			
		}
		else {
			alertType("symptoms File does Not exist : ( ", " ERROR !!!");
		}
		

	}

	public void ReadMedicationFile(Stage stage) {
		File medicationFile = new File("Medications.txt");
		if (medicationFile.exists()) {
			try (Scanner medicationScanner = new Scanner(medicationFile)) {
				int lineCounter = 1;

				while (medicationScanner.hasNextLine()) {
					String arrayOfLine = medicationScanner.nextLine();
					String[] arrayOfMedication = arrayOfLine.split(",");

					int errorCounter = 0;
					if (!Medications.isValidMedicationsID(arrayOfMedication[0].trim())) {
						errorCounter++;
						alertType(" Invalid medication id :( in line : "+lineCounter, " EROOR !!");
					}

					if (!PatientNode.isValidIDPatient(arrayOfMedication[1].trim())) {
						errorCounter++;
						alertType(" Invalid patient Id :( in line : "+lineCounter, " Error!!");

					}

					if (!Medications.isValidName(arrayOfMedication[2].trim())) {
						errorCounter++;
						alertType(" Invalid medication Name :( in line : "+lineCounter, "Error!!");
					}

					if (!Medications.isValidDosage(arrayOfMedication[3].trim())) {
						errorCounter++;
						alertType(" Invalid dosage  in line : "+lineCounter, "Error !!!");
						

					}

					if (!Medications.isValidFrequency(arrayOfMedication[4].trim())) {
						errorCounter++;
						alertType(" inVlaid frequancy in line : "+lineCounter, " Error!!!");

					}

					if (errorCounter == 0) {
						PatientNode patient = matchID(arrayOfMedication[1].trim());
						if (patient != null) {
							DCDoubleLinkedList<String> matchMedication = patient.getCondition()
									.getRecommendedMedication();
							if (matchMedication != null && matchMedication.search(arrayOfMedication[2].trim())) {
								Medications medication = new Medications(arrayOfMedication[0].trim(),
										arrayOfMedication[2].trim(), arrayOfMedication[3].trim(),
										arrayOfMedication[4].trim());
								patient.addMedication(medication);

							} else {
								alertType("this medication does not reccomended for this patient ", " Miss match");
							}

						} else {
							alertType("this id Not Found", " Erorr !!");
						}

					}
					lineCounter++;

				}

			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		} else {
			alertType(" medication file does not exist :(", " ERROR !!!!!!!");
		}
		/////////////////////////////
	   

	}

	public void readTreatmentsFile(Stage stage) {
		File TreatmentsFile = new File("Treatments.txt");
		if (!conditionList.isEmpty() && !patientList.isEmpty()) {
			if (TreatmentsFile.exists()) {
				try (Scanner treatmentsScanner = new Scanner(TreatmentsFile)) {
					int lineCounter = 1;
					System.out.println(" \n tratemets file");

					while (treatmentsScanner.hasNextLine()) {
						System.out.println();
						String arrayOfLine = treatmentsScanner.nextLine().trim();
						System.out.println(arrayOfLine);
						String[] treatInfo = arrayOfLine.split(",");
//						for(int i=0;i<treatInfo.length;i++) {
//							System.out.println(treatInfo[i]);
//							
//						}

						int errorCounter = 0;
						if (!Treatments.isValidTreatmentID(treatInfo[0].trim())) {
							errorCounter++;
							alertType(" treatments ID not valid :( ", " look !!");
						}

						if (!PatientNode.isValidIDPatient(treatInfo[1].trim())) {
							errorCounter++;
							alertType(" patient Id not valid :( in line :  " + lineCounter, " look!  ");
						}
						if (!Treatments.isValidType(treatInfo[2].trim())) {
							errorCounter++;
							alertType(" Treatments type not valid :( in line :  " + lineCounter, " look !!");
						}
						if (!Treatments.isValidDate(treatInfo[3].trim())) {
							errorCounter++;
							alertType(" start date not valid :( in line : " + lineCounter, " look !!");

						}
						if (!Treatments.isValidDate(treatInfo[4].trim())) {
							errorCounter++;
							alertType(" end date not valid :( in line : " + lineCounter, " look !!");

						}

						if (errorCounter == 0) {
							PatientNode patient = matchID(treatInfo[1].trim());
							if (patient != null) {
								DCDoubleLinkedList<String> matchTreatments = patient.getCondition()
										.getRecommendedTreatments();
								System.out.println("بسم الله ");

								for (String soso : matchTreatments) {
									System.out.println(soso);

								}

								// عشان اتاكد اذا تخرن التريتمنت صح من بيشنت الفايل
//								for ( PatientNode p : patientList) {
//									System.out.println(p.getCondition().getRecommendedTreatments().toString());
//									
//									
//								}
//								System.out.print(" يلي المفروض يعمل معها ماتش"+treatInfo[2].trim()+"\n");
//								System.out.println( matchTreatments.search(treatInfo[2].trim()));

								if (matchTreatments != null && matchTreatments.search(treatInfo[2].trim())) {
									Treatments newTreatObject = new Treatments(treatInfo[0].trim(), treatInfo[2].trim(),
											treatInfo[3].trim(), treatInfo[4].trim());
									patient.addTreatments(newTreatObject);

								} else {
									alertType(
											" Treatments type" + treatInfo[0].trim()
													+ " not recommended for patient id :" + treatInfo[1].trim(),
											" LOOK !!" + treatInfo[2].trim());
								}

							} else {
								alertType(" paitent id not found :(", " look !!");
							}

						} else {
							alertType("folow the previous alert to solve the problem ", " validation error");
						}
						lineCounter++;

					}

//					System.out.println(" \n  after reading treatments File : ");
//					for (PatientNode soso : patientList) {
//						System.out.println(soso);
//						
//					}

				} catch (FileNotFoundException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

			} else {
				alertType(" treatments File does not exist :(", "look!!");
			}
		} else {
			alertType(" first read condtions File if you not read it then read patient file ", " look!!");
		}

	}

	// عشان اعمل ماتش منيح منيح و ما تتخربط الامر ببني الكونديشن ليست اول و بناء
	// عليها يوم بقرا فايل البيشينت اقرر اذا نعمل ماتش مع الترتيمينت و الميديكيشن
	public void ReadConditionFile(Stage stage) {
		//
		File file = new File("conditions.txt");
		if (file.exists()) {
			try (Scanner scan = new Scanner(file)) {
				int lineCounter = 1;
				while (scan.hasNextLine()) {
					String arrayOfLine = scan.nextLine();
					// add this // to | to split it in good way if i just split it in | it will
					// treate with it a regular expression
					String[] arrayOfMainNode = arrayOfLine.split("\\|");

					int errorCounter = 0;
					if (!Condition.isValidConditionName(arrayOfMainNode[0].trim())) {
						errorCounter++;
						alertType(" In valid conditions Name in line : " + lineCounter, " Yeeeeeeee");

					}
					String[] treatArray = arrayOfMainNode[1].split(",");
					if (errorCounter == 0) {
						Condition coco = new Condition(arrayOfMainNode[0].trim());
						for (String treatments : treatArray) {
							if (!Treatments.isValidType(treatments.trim())) {
								errorCounter++;
								alertType(" In valid Treatments Type in line : " + lineCounter, " Yeeeeeeee");

							} else {
								coco.addTreatments(treatments.trim());
							}

						}

						String[] medicationArray = arrayOfMainNode[2].split(",");
						for (String medication : medicationArray) {
							if (!Medications.isValidName(medication.trim())) {
								errorCounter++;
								alertType(" In valid Medication Name in line : " + lineCounter, " Yeeeeeeee");

							} else {
								coco.addMedication(medication.trim());

							}

						}
						lineCounter++;

						if (errorCounter == 0) {

							conditionList.insertSorted(coco);

						}
						errorCounter = 0;

					} else {
						alertType(" something about condition file is not worked  ", " check!");
						errorCounter = 0;
					}

				}
				for (Condition coco : conditionList) {
					System.out.println(coco);

				}

			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		} else {
			alertType(" this file does not exist :(", " Yeeeeeeeeeeeeeeee");
		}

	}

	public void readPatientFile(Stage stage) {
		///////////////////
		File file = new File("Patients.txt");
		if (!conditionList.isEmpty()) {
			try (Scanner scan = new Scanner(file)) {

				int lineCounter = 1;
				while (scan.hasNextLine()) {
					String arrayLine = scan.nextLine();
					String[] patientInfo = arrayLine.split(",");
                /////////////////////////////////////////////////
					int errorCounter = 0;
					if (!PatientNode.isValidIDPatient(patientInfo[0].trim())) {
						errorCounter++;
						alertType(" Invalid ID patient :( in line " + lineCounter, "LOOK !!");

					}

					if (!PatientNode.isValidName(patientInfo[1].trim())) {
						errorCounter++;
						alertType(" Invalid patient Name :( in line : " + lineCounter, "LOOK !!");

					}

					if (!PatientNode.isValidAge(patientInfo[2].trim())) {
						errorCounter++;
						alertType(" Invalid patient Age  :( in line " + lineCounter, "LOOK !!");

					}

					if (!PatientNode.isValidCondition(patientInfo[3].trim())) {
						errorCounter++;
						alertType(
								" Invalid condition name or this condtion does not exisit :( in line : " + lineCounter,
								" Look !!!");

					}

					if (errorCounter == 0) {
						PatientNode patient = new PatientNode(patientInfo[0].trim(), patientInfo[1].trim(),
								patientInfo[2].trim(), patientInfo[3].trim());

						/// خطوة مهمةةةةةةة هون بدي اربط الكونديشن اوبجيكت مع كل بيشنت
						Condition specificCond = matchCondition(patientInfo[3].trim());

						if (specificCond != null) {
							// هون في حال لقيت الكونديشن بضيفه على البيشنت
							patient.setCondition(specificCond);
							patientList.insertSorted(patient);

						} else {
							alertType("this condition does not exists in line " + lineCounter, "Condition Error");// في
																													// حال
																													// الكونديشن
																													// اصلا
																													// مش
							// موجود ما بضيف
						}

					}
					lineCounter++;

				}

				System.out.println(" \n now print patient with the condition to check !");
				if (!patientList.isEmpty()) {

					for (PatientNode paitent : patientList) {
						System.out.println(paitent.toString());

					}
					alertType("all file patient have been read :)", "Good Job :)");
				} else {
					System.out.println(" the list is empty");
				}

			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			;

		} else {
			alertType(" First ! please read condition file !", "look !! ");
		}

	}

	///
	public PatientNode matchID(String id) {
		for (PatientNode patients : patientList) {
			if (patients.getPatientID().trim().equals(id.trim())) {
				return patients;
			}

		}
		return null;

	}

	public Condition matchCondition(String condName) {
		for (Condition condition : conditionList) {
			if (condition.getConditionName().trim().equals(condName)) {
				return condition;
			}

		}

		return null;

	}
	
	public static DCDoubleLinkedList<Condition> getConditionList() {
		return conditionList;
	}

	public static void setConditionList(DCDoubleLinkedList<Condition> conditionList) {
		MainDashboard.conditionList = conditionList;
	}

	public static DCDoubleLinkedList<PatientNode> getPatientList() {
		return patientList;
	}

	public static void setPatientList(DCDoubleLinkedList<PatientNode> patientList) {
		MainDashboard.patientList = patientList;
	}
	
	

	public static void alertType(String massege, String header) {

		Alert alert = new Alert(Alert.AlertType.ERROR);
		alert.setTitle(" look !!! ");
		alert.setHeaderText(header);
		alert.setContentText(massege);
		Image image = new Image(
				"file:/C:/Users/HP/eclipse-workspace/MedicalPatientMonitoringandTreatmentTracker/src/Screenshot%202025-11-13%20202533.png");

		ImageView imageView = new ImageView(image);
		imageView.setFitHeight(100);
		imageView.setFitWidth(100);
		imageView.setPreserveRatio(true);

		alert.getDialogPane().setGraphic(imageView);

		alert.showAndWait();

	}

}
