package application;

public class ConditionReport {
	private String condition;
	private String treatments;
	private String mediciation;
	private String patientCounter;

	public ConditionReport(String condition, String patientCounter, String treatments, String medication) {
		setCondition(condition);
		setPatientCounter(patientCounter);
		setTreatments(treatments);
		setMediciation(medication);

	}

	public String getCondition() {
		return condition;
	}

	public void setCondition(String condition) {
		this.condition = condition;
	}

	public String getTreatments() {
		return treatments;
	}

	public void setTreatments(String treatments) {
		this.treatments = treatments;
	}

	public String getMediciation() {
		return mediciation;
	}

	public void setMediciation(String mediciation) {
		this.mediciation = mediciation;
	}

	public String getPatientCounter() {
		return patientCounter;
	}

	public void setPatientCounter(String patientCounter) {
		this.patientCounter = patientCounter;
	}

	@Override
	public String toString() {
		return "ConditionReport [condition=" + condition + ", treatments=" + treatments + ", mediciation=" + mediciation
				+ ", patientCounter=" + patientCounter + "]";
	}

}
