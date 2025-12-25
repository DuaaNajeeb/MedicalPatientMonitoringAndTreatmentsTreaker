package application;

import javafx.stage.Stage;

public class TreatmentsPatientReport {

	private String patientName;
	private String conditionName;
	private String treatmentsName;
	private String medicationName;

	public TreatmentsPatientReport(String patientName, String condition, String treatments, String medication) {
		super();
		this.patientName = patientName;
		this.conditionName = condition;
		this.treatmentsName = treatments;
		this.medicationName = medication;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public String getConditionName() {
		return conditionName;
	}

	public void setConditionName(String conditionName) {
		this.conditionName = conditionName;
	}

	public String getTreatmentsName() {
		return treatmentsName;
	}

	public void setTreatmentsName(String treatmentsName) {
		this.treatmentsName = treatmentsName;
	}

	public String getMedicationName() {
		return medicationName;
	}

	public void setMedicationName(String medicationName) {
		this.medicationName = medicationName;
	}

	@Override
	public String toString() {
		return "TreatmentsPatientReport [patientName=" + patientName + ", conditionName=" + conditionName
				+ ", treatmentsName=" + treatmentsName + ", medicationName=" + medicationName + "]";
	}

	
}
