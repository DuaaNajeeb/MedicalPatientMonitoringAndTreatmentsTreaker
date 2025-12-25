package application;

public class PatientNode implements Comparable<PatientNode> {

	private String patientID;
	private String name;
	private String age;
	private Condition condition;
	private DCDoubleLinkedList<Treatments> treatments = new DCDoubleLinkedList<>();
	private DCDoubleLinkedList<Symptoms> symptoms = new DCDoubleLinkedList<>();
	private DCDoubleLinkedList<Medications> medications = new DCDoubleLinkedList<>();
    private String condiationName;
	public PatientNode(String patientID, String name, String age, String condition) {

		setPatientID(patientID);
		setName(name);
		setAge(age);
		setCondiationName(condition);

	}

	public String getCondiationName() {
		return condiationName;
	}

	public void setCondiationName(String condiationName) {
		this.condiationName = condiationName;
	}

	public String getPatientID() {
		return patientID;
	}

	public void setPatientID(String patientID) {
		if (isValidIDPatient(patientID)) {
			this.patientID = patientID;
		}

	}

	public static boolean isValidIDPatient(String id) {
		if (id == null) {
			return false;
		}

		for (int i = 0; i < id.length(); i++) {
			if (!Character.isDigit(id.charAt(i))) {
				return false;
			}

		}
		return true;

	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		if (isValidName(name)) {
			this.name = name;
		}

	}

	public static boolean isValidName(String name) {
		if (name == null) {
			return false;
		}
		for (int i = 0; i < name.trim().length(); i++) {
			if (!Character.isAlphabetic(name.charAt(i))) {
				return false;

			}

		}
		return true;

	}

	public String getAge() {
		return age;
	}

	public void setAge(String age) {
		if (isValidAge(age)) {
			this.age = age;
		}

	}

	public static boolean isValidAge(String age) {
		if (age == null) {
			return false;
		}
		for (int i = 0; i < age.length(); i++) {
			if (!Character.isDigit(age.charAt(i))) {
				return false;
			}

		}
		return true;

	}

	public Condition getCondition() {
		return condition;
	}

	public void setCondition(Condition condition) {

		this.condition = condition;

	}

	public static boolean isValidCondition(String condition) {
		if (condition == null) {
			return false;
		}
		for (int i = 0; i < condition.length(); i++) {
			if (!Character.isAlphabetic(condition.charAt(i)) && !Character.isDigit(condition.charAt(i)) && condition.charAt(i) != ' ') {
				return false;
			}

		}
		return true;

	}

	public DCDoubleLinkedList<Treatments> getTreatments() {
		return treatments;
	}

	public void setTreatments(DCDoubleLinkedList<Treatments> treatments) {
		this.treatments = treatments;
	}

	public DCDoubleLinkedList<Symptoms> getSymptoms() {
		return symptoms;
	}

	public void setSymptoms(DCDoubleLinkedList<Symptoms> symptoms) {
		this.symptoms = symptoms;
	}

	public DCDoubleLinkedList<Medications> getMedications() {
		return medications;
	}

	public void setMedications(DCDoubleLinkedList<Medications> medications) {
		this.medications = medications;
	}

	public void addTreatments(Treatments treatment) {
		treatments.insertSorted(treatment);

	}

	public void addMedication(Medications med) {
		medications.insertSorted(med);

	}

	public void addSymptoms(Symptoms symptom) {
		symptoms.insertSorted(symptom);
	}

	
	
	

	@Override
	public String toString() {
		return "PatientNode [patientID=" + patientID + ", name=" + name + ", age=" + age + ", condition=" + condition
				+ ", treatments=" + treatments + ", symptoms=" + symptoms + ", medications=" + medications + "]";
	}

	@Override
	public int compareTo(PatientNode o) {// في حال انا حبيت استخدم ميثود الانسيرت سورت و لاني مطبق الجينيرك لازم اعمل
											// امبليينت للكومبارابيل

		return this.name.compareTo(o.name);
	}
	
	public  boolean duplicateid(String id) {
		return patientID != null && id != null &&patientID.trim().equalsIgnoreCase(id.trim());

	}
	
	
//	101, Lina, 34, Diabetes
//	102, Omar, 45, Hypertension
//	103, Sara, 29, Asthma
//	104, Bilal, 52, Heart Disease
//	105, Ali, 22, Migraine
//	106, Huda, 60, Diabetes
//	107, Ahmad, 38, Hypertension
//	108, Rawan, 31, Asthma
//	109, Khalid, 65, Heart Disease
//	110, Mona, 40, Migraine
//	111, Fadi, 55, Diabetes
//	112, Yara, 28, Hypertension
//	113, Sami, 47, Asthma
//	114, Diana, 70, Heart Disease
//	115, Ziad, 19, Migraine
//	116, Noor, 41, Diabetes
//	117, Majed, 33, Hypertension
//	118, Salma, 26, Asthma
//	119, Tarek, 58, Heart Disease
//	120, Reem, 35, Migraine
//	121, Ghassan, 50, Diabetes
//	122, Laila, 49, Hypertension
//	123, Basel, 25, Asthma
//	124, Nadine, 62, Heart Disease
//	125, Emad, 37, Migraine
//	126, Fatma, 43, Diabetes
//	127, Walid, 53, Hypertension
//	128, Noha, 36, Asthma
//	129, Hassan, 75, Heart Disease
//	130, Ola, 24, Migraine

}
