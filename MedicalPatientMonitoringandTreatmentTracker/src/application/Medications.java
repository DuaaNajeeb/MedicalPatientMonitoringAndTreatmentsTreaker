package application;

public class Medications implements Comparable<Medications> {

	private String medicationsID;
	private String medicationsName;
	private String frequency;
	private String dosage;

	public Medications(String medicationsID, String medicationsName,  String dosage , String frequency) {
		setMedicationsID(medicationsID);
		setMedicationsName(medicationsName);
		setFrequency(frequency);
		setDosage(dosage);

	}

	public static boolean isValidMedicationsID(String medicationsID) {
		if (medicationsID == null) {
			return false;

		}

		if (Character.toUpperCase(medicationsID.charAt(0)) != 'M' || Character.toUpperCase(medicationsID.charAt(1)) !='D') {
			return false;
		}

		for (int i = 2; i < medicationsID.length(); i++) {
			if (!Character.isDigit(medicationsID.charAt(i))) {
				return false;
			}

		}
		return true;
	}

	public String getMedicationsID() {
		return medicationsID;
	}

	public void setMedicationsID(String medicationsID) {
		if (isValidMedicationsID(medicationsID)) {
			this.medicationsID = medicationsID;
		}

	}

	public String getMedicationsName() {
		return medicationsName;
	}

	public void setMedicationsName(String medicationsName) {
		if (isValidName(medicationsName)) {
			this.medicationsName = medicationsName;
		}

	}

	public static boolean isValidName(String name) {
		if (name == null || name.isEmpty()) {
			return false;
		}
		for (int i = 0; i < name.length(); i++) {
			if (!Character.isAlphabetic(name.charAt(i)) && name.charAt(i) != ' ' && !Character.isDigit(name.charAt(i)) ) {
				return false;

			}

		}
		return true;

	}

	public String getFrequency() {
		return frequency;
	}

	public void setFrequency(String frequency) {
		if (isValidFrequency(frequency)) {
			this.frequency = frequency;
		}

	}

	public static  boolean isValidFrequency(String frequency) {
		if (frequency == null) {
			return false;
		}
		for (int i = 0; i < frequency.length(); i++) {
			if (!Character.isAlphabetic(frequency.charAt(i)) && frequency.charAt(i) != ' ') {
				return false;
			}

		}
		return true;

	}

	public String getDosage() {
		return dosage;
	}

	public void setDosage(String dosage) {
		if(isValidDosage( dosage)) {
			this.dosage = dosage;
		}

		

	}

	public static boolean isValidDosage(String dosage) {
		if (dosage == null || dosage.isEmpty()) {
			return false;
		}

		for (int i = 0; i < dosage.length(); i++) {
			if (!Character.isLetterOrDigit(dosage.charAt(i)) && !Character.isDigit(dosage.charAt(i)) && dosage.charAt(i) != ' ') {
				return false;
			}

		}
		return true;

	}
	
	

	@Override
	public String toString() {
		return "Medications [medicationsID=" + medicationsID + "medicationsName" + medicationsName + ", frequency="
				+ frequency + ", dosage=" + dosage + "]";
	}

	@Override
	public int compareTo(Medications o) {

		return this.medicationsName.compareTo(o.medicationsName);
	}
	
//	M001,101,Insulin,10 units,Daily
//	M002,101,Metformin,500 mg,Twice Daily
//	M003,101,Insulin,15 units,Daily
//	M004,102,Amlodipine,5 mg,Daily
//	M005,102,Lisinopril,10 mg,Daily
//	M006,102,Amlodipine,10 mg,Twice Daily
//	M007,103,Salbutamol,1 puff,As Needed
//	M008,103,Montelukast,10 mg,Daily
//	M009,103,Salbutamol,2 puffs,As Needed
//	M010,104,Atorvastatin,20 mg,Daily
//	M011,104,Beta Blockers,25 mg,Daily
//	M012,104,Atorvastatin,40 mg,Daily
//	M013,105,Sumatriptan,50 mg,As Needed
//	M014,105,Ibuprofen,200 mg,As Needed
//	M015,105,Sumatriptan,100 mg,As Needed
//	M016,106,Insulin,10 units,Daily
//	M017,106,Metformin,500 mg,Twice Daily
//	M018,106,Insulin,15 units,Daily
//	M019,107,Amlodipine,5 mg,Daily
//	M020,107,Lisinopril,10 mg,Daily
//	M021,107,Amlodipine,10 mg,Twice Daily
//	M022,108,Salbutamol,1 puff,As Needed
//	M023,108,Montelukast,10 mg,Daily
//	M024,108,Salbutamol,2 puffs,As Needed
//	M025,109,Atorvastatin,20 mg,Daily
//	M026,109,Beta Blockers,25 mg,Daily
//	M027,109,Atorvastatin,40 mg,Daily
//	M028,110,Sumatriptan,50 mg,As Needed
//	M029,110,Ibuprofen,200 mg,As Needed
//	M030,110,Sumatriptan,100 mg,As Needed
//	M031,111,Insulin,10 units,Daily
//	M032,111,Metformin,500 mg,Twice Daily
//	M033,111,Insulin,15 units,Daily
//	M034,112,Amlodipine,5 mg,Daily
//	M035,112,Lisinopril,10 mg,Daily
//	M036,112,Amlodipine,10 mg,Twice Daily
//	M037,113,Salbutamol,1 puff,As Needed
//	M038,113,Montelukast,10 mg,Daily
//	M039,113,Salbutamol,2 puffs,As Needed
//	M040,114,Atorvastatin,20 mg,Daily
//	M041,114,Beta Blockers,25 mg,Daily
//	M042,114,Atorvastatin,40 mg,Daily
//	M043,115,Sumatriptan,50 mg,As Needed
//	M044,115,Ibuprofen,200 mg,As Needed
//	M045,115,Sumatriptan,100 mg,As Needed
//	M046,116,Insulin,10 units,Daily
//	M047,116,Metformin,500 mg,Twice Daily
//	M048,116,Insulin,15 units,Daily
//	M049,117,Amlodipine,5 mg,Daily
//	M050,117,Lisinopril,10 mg,Daily
//	M051,117,Amlodipine,10 mg,Twice Daily
//	M052,118,Salbutamol,1 puff,As Needed
//	M053,118,Montelukast,10 mg,Daily
//	M054,118,Salbutamol,2 puffs,As Needed
//	M055,119,Atorvastatin,20 mg,Daily
//	M056,119,Beta Blockers,25 mg,Daily
//	M057,119,Atorvastatin,40 mg,Daily
//	M058,120,Sumatriptan,50 mg,As Needed
//	M059,120,Ibuprofen,200 mg,As Needed
//	M060,120,Sumatriptan,100 mg,As Needed
//	M061,121,Insulin,10 units,Daily
//	M062,121,Metformin,500 mg,Twice Daily
//	M063,121,Insulin,15 units,Daily
//	M064,122,Amlodipine,5 mg,Daily
//	M065,122,Lisinopril,10 mg,Daily
//	M066,122,Amlodipine,10 mg,Twice Daily
//	M067,123,Salbutamol,1 puff,As Needed
//	M068,123,Montelukast,10 mg,Daily
//	M069,123,Salbutamol,2 puffs,As Needed
//	M070,124,Atorvastatin,20 mg,Daily
//	M071,124,Beta Blockers,25 mg,Daily
//	M072,124,Atorvastatin,40 mg,Daily
//	M073,125,Sumatriptan,50 mg,As Needed
//	M074,125,Ibuprofen,200 mg,As Needed
//	M075,125,Sumatriptan,100 mg,As Needed
//	M076,126,Insulin,10 units,Daily
//	M077,126,Metformin,500 mg,Twice Daily
//	M078,126,Insulin,15 units,Daily
//	M079,127,Amlodipine,5 mg,Daily
//	M080,127,Lisinopril,10 mg,Daily
//	M081,127,Amlodipine,10 mg,Twice Daily
//	M082,128,Salbutamol,1 puff,As Needed
//	M083,128,Montelukast,10 mg,Daily
//	M084,128,Salbutamol,2 puffs,As Needed
//	M085,129,Atorvastatin,20 mg,Daily
//	M086,129,Beta Blockers,25 mg,Daily
//	M087,129,Atorvastatin,40 mg,Daily
//	M088,130,Sumatriptan,50 mg,As Needed
//	M089,130,Ibuprofen,200 mg,As Needed
//	M090,130,Sumatriptan,100 mg,As Needed

}
