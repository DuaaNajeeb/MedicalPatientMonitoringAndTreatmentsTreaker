package application;

public class MedicationAdherenceReport {
	private String patientName;
	private String medication;
	private String frequancy;
	private String LastRefill;
	public MedicationAdherenceReport(String patientName, String medication, String frequancy, String lastRefill) {
		super();
		this.patientName = patientName;
		this.medication = medication;
		this.frequancy = frequancy;
		this.LastRefill = lastRefill;
	}
	public String getPatientName() {
		return patientName;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}
	public String getMedication() {
		return medication;
	}
	public void setMedication(String medication) {
		this.medication = medication;
	}
	public String getFrequancy() {
		return frequancy;
	}
	public void setFrequancy(String frequancy) {
		this.frequancy = frequancy;
	}
	public String getLastRefill() {
		return LastRefill;
	}
	public void setLastRefill(String lastRefill) {
		LastRefill = lastRefill;
	}
	@Override
	public String toString() {
		return "MedicationAdherenceReport [patientName=" + patientName + ", medication=" + medication + ", frequancy="
				+ frequancy + ", LastRefill=" + LastRefill + "]";
	}
	
	
	
	

}
