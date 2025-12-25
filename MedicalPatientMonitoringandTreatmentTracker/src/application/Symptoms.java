package application;

public class Symptoms implements Comparable<Symptoms> {

	private String symptomDescription;
	private String DateOfSymptomOnset;

	public Symptoms(String symptomDescription, String dateOfSymptomOnset) {
		super();
		setSymptomDescription( symptomDescription);
		setDateOfSymptomOnset( dateOfSymptomOnset);
	}

	@Override
	public String toString() {
		return "Symptoms [symptomDescription=" + symptomDescription + ", DateOfSymptomOnset=" + DateOfSymptomOnset
				+ "]";
	}

	public String getSymptomDescription() {
		return symptomDescription;
	}

	public void setSymptomDescription(String symptomDescription) {
		if (isValidSymptomDescription(symptomDescription)) {
			this.symptomDescription = symptomDescription;
		}

	}

	public static boolean isValidSymptomDescription(String symptomDescription) {
		if (symptomDescription == null || symptomDescription.isEmpty()) {
			return false;
		}
		for (int i = 0; i < symptomDescription.length(); i++) {
			if (!Character.isAlphabetic(symptomDescription.charAt(i)) && symptomDescription.charAt(i) != ' ') {
				return false;

			}

		}
		return true;

	}

	public String getDateOfSymptomOnset() {
		return DateOfSymptomOnset;
	}

	public void setDateOfSymptomOnset(String dateOfSymptomOnset) {
		if (isValidDate(dateOfSymptomOnset)) {
			DateOfSymptomOnset = dateOfSymptomOnset;
		}

	}

	public static boolean isValidDate(String date) {
		if (date == null || date.isEmpty()) {
			return false;

		}

		for (int i = 0; i < date.length(); i++) {
			if (!Character.isDigit(date.charAt(i)) && date.charAt(i) != '.') {
				return false;
			}

		}

		String[] array = date.split("\\.");
		if (array.length == 3) {

			return true;

		}

		return false;

	}
	
	

	@Override
	public int compareTo(Symptoms o) {
		// TODO Auto-generated method stub
		return this.symptomDescription.compareTo(o.symptomDescription);
	}
	
	
//	101,Fatigue,15.10.2025
//	101,Blurred Vision,18.10.2025
//	102,Headache,10.10.2025
//	102,Dizziness,12.10.2025
//	103,Shortness of Breath,01.10.2025
//	103,Wheezing,05.10.2025
//	104,Chest Pain,03.10.2025
//	104,Palpitations,05.10.2025
//	105,Severe Throbbing Head Pain,01.10.2025
//	105,Sensitivity to Light,01.10.2025
//	106,Fatigue,15.10.2025
//	106,Blurred Vision,18.10.2025
//	107,Headache,10.10.2025
//	107,Dizziness,12.10.2025
//	108,Shortness of Breath,01.10.2025
//	108,Wheezing,05.10.2025
//	109,Chest Pain,03.10.2025
//	109,Palpitations,05.10.2025
//	110,Severe Throbbing Head Pain,01.10.2025
//	110,Sensitivity to Light,01.10.2025
//	111,Fatigue,15.10.2025
//	111,Blurred Vision,18.10.2025
//	112,Headache,10.10.2025
//	112,Dizziness,12.10.2025
//	113,Shortness of Breath,01.10.2025
//	113,Wheezing,05.10.2025
//	114,Chest Pain,03.10.2025
//	114,Palpitations,05.10.2025
//	115,Severe Throbbing Head Pain,01.10.2025
//	115,Sensitivity to Light,01.10.2025
//	116,Fatigue,15.10.2025
//	116,Blurred Vision,18.10.2025
//	117,Headache,10.10.2025
//	117,Dizziness,12.10.2025
//	118,Shortness of Breath,01.10.2025
//	118,Wheezing,05.10.2025
//	119,Chest Pain,03.10.2025
//	119,Palpitations,05.10.2025
//	120,Severe Throbbing Head Pain,01.10.2025
//	120,Sensitivity to Light,01.10.2025
//	121,Fatigue,15.10.2025
//	121,Blurred Vision,18.10.2025
//	122,Headache,10.10.2025
//	122,Dizziness,12.10.2025
//	123,Shortness of Breath,01.10.2025
//	123,Wheezing,05.10.2025
//	124,Chest Pain,03.10.2025
//	124,Palpitations,05.10.2025
//	125,Severe Throbbing Head Pain,01.10.2025
//	125,Sensitivity to Light,01.10.2025
//	126,Fatigue,15.10.2025
//	126,Blurred Vision,18.10.2025
//	127,Headache,10.10.2025
//	127,Dizziness,12.10.2025
//	128,Shortness of Breath,01.10.2025
//	128,Wheezing,05.10.2025
//	129,Chest Pain,03.10.2025
//	129,Palpitations,05.10.2025
//	130,Severe Throbbing Head Pain,01.10.2025
//	130,Sensitivity to Light,01.10.2025

}
