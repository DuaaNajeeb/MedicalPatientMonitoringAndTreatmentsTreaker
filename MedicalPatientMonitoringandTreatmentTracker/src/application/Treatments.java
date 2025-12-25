package application;

public class Treatments implements Comparable<Treatments> {

	private String treatmentID;
	private String type;
	private String startDate;
	private String endDate;

	public Treatments(String treatmentID, String type, String startDate, String endDate) {
		setTreatmentID(treatmentID);
		setType(type);
		setStartDate(startDate);
		setEndDate(endDate);

	}

	public String getTreatmentID() {
		return treatmentID;
	}

	public void setTreatmentID(String treatmentID) {
		if (isValidTreatmentID(treatmentID)) {
			this.treatmentID = treatmentID;
		}

	}

	public static boolean isValidTreatmentID(String treatmentID) {
		if (treatmentID == null) {
			return false;

		}

		if (Character.toUpperCase(treatmentID.charAt(0)) != 'T' ||
		        Character.toUpperCase(treatmentID.charAt(1)) != 'R' ) {
			return false;
		}

		for (int i = 2; i < treatmentID.length(); i++) {
			if (!Character.isDigit(treatmentID.charAt(i))) {
				return false;
			}

		}
		return true;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		if (isValidType(type)) {
			this.type = type;
		}

	}

	public static  boolean isValidType(String type) {
		if (type == null) {
			return false;
		}
		for (int i = 0; i < type.length(); i++) {
			if (!Character.isAlphabetic(type.charAt(i)) && !Character.isDigit(type.charAt(i)) && type.charAt(i) != ' ') {
				return false;
			}

		}
		return true;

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

	public String getStartDate() {
		return startDate;
	}

	public void setStartDate(String startDate) {
		if (isValidDate(startDate)) {
			this.startDate = startDate;
		}

	}

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		if (isValidDate(endDate)) {
			this.endDate = endDate;
		}

	}
	
	

	@Override
	public String toString() {
		return "Treatments [treatmentID=" + treatmentID + ", type=" + type + ", startDate=" + startDate + ", endDate="
				+ endDate + "]";
	}

	@Override
	public int compareTo(Treatments o) {
		// TODO Auto-generated method stub
		return this.type.compareTo(o.type);
	}
	
	
//	T001,101,Insulin Therapy,01.10.2025,31.10.2025
//	T002,101,Diet Counseling,05.10.2025,20.10.2025
//	T003,101,Exercise Plan,10.10.2025,10.11.2025
//	T004,101,Insulin Therapy,15.11.2025,15.12.2025
//	T005,101,Diet Counseling,01.01.2026,30.01.2026
//	T006,102,Blood Pressure Monitoring,03.10.2025,18.10.2025
//	T007,102,Stress Relief,10.10.2025,10.11.2025
//	T008,102,Blood Pressure Monitoring,15.11.2025,30.11.2025
//	T009,102,Stress Relief,01.12.2025,31.12.2025
//	T010,102,Blood Pressure Monitoring,01.01.2026,30.01.2026
//	T011,103,Inhaler Use,01.10.2025,31.10.2025
//	T012,103,Allergy Testing,05.10.2025,05.11.2025
//	T013,103,Inhaler Use,10.11.2025,10.12.2025
//	T014,103,Allergy Testing,15.12.2025,15.01.2026
//	T015,103,Inhaler Use,01.02.2026,28.02.2026
//	T016,104,Cardiac Rehab,01.10.2025,30.10.2025
//	T017,104,Medication Adjustment,05.10.2025,05.11.2025
//	T018,104,Cardiac Rehab,10.11.2025,10.12.2025
//	T019,104,Medication Adjustment,15.12.2025,15.01.2026
//	T020,104,Cardiac Rehab,01.02.2026,28.02.2026
//	T021,105,Rest,01.10.2025,07.10.2025
//	T022,105,Avoid Triggers,01.10.2025,31.10.2025
//	T023,105,Rest,08.10.2025,15.10.2025
//	T024,105,Avoid Triggers,01.11.2025,30.11.2025
//	T025,105,Rest,16.10.2025,23.10.2025
//	T026,106,Insulin Therapy,01.10.2025,31.10.2025
//	T027,106,Diet Counseling,05.10.2025,20.10.2025
//	T028,106,Exercise Plan,10.10.2025,10.11.2025
//	T029,106,Insulin Therapy,15.11.2025,15.12.2025
//	T030,106,Diet Counseling,01.01.2026,30.01.2026
//	T031,107,Blood Pressure Monitoring,03.10.2025,18.10.2025
//	T032,107,Stress Relief,10.10.2025,10.11.2025
//	T033,107,Blood Pressure Monitoring,15.11.2025,30.11.2025
//	T034,107,Stress Relief,01.12.2025,31.12.2025
//	T035,107,Blood Pressure Monitoring,01.01.2026,30.01.2026
//	T036,108,Inhaler Use,01.10.2025,31.10.2025
//	T037,108,Allergy Testing,05.10.2025,05.11.2025
//	T038,108,Inhaler Use,10.11.2025,10.12.2025
//	T039,108,Allergy Testing,15.12.2025,15.01.2026
//	T040,108,Inhaler Use,01.02.2026,28.02.2026
//	T041,109,Cardiac Rehab,01.10.2025,30.10.2025
//	T042,109,Medication Adjustment,05.10.2025,05.11.2025
//	T043,109,Cardiac Rehab,10.11.2025,10.12.2025
//	T044,109,Medication Adjustment,15.12.2025,15.01.2026
//	T045,109,Cardiac Rehab,01.02.2026,28.02.2026
//	T046,110,Rest,01.10.2025,07.10.2025
//	T047,110,Avoid Triggers,01.10.2025,31.10.2025
//	T048,110,Rest,08.10.2025,15.10.2025
//	T049,110,Avoid Triggers,01.11.2025,30.11.2025
//	T050,110,Rest,16.10.2025,23.10.2025
//	T051,111,Insulin Therapy,01.10.2025,31.10.2025
//	T052,111,Diet Counseling,05.10.2025,20.10.2025
//	T053,111,Exercise Plan,10.10.2025,10.11.2025
//	T054,111,Insulin Therapy,15.11.2025,15.12.2025
//	T055,111,Diet Counseling,01.01.2026,30.01.2026
//	T056,112,Blood Pressure Monitoring,03.10.2025,18.10.2025
//	T057,112,Stress Relief,10.10.2025,10.11.2025
//	T058,112,Blood Pressure Monitoring,15.11.2025,30.11.2025
//	T059,112,Stress Relief,01.12.2025,31.12.2025
//	T060,112,Blood Pressure Monitoring,01.01.2026,30.01.2026
//	T061,113,Inhaler Use,01.10.2025,31.10.2025
//	T062,113,Allergy Testing,05.10.2025,05.11.2025
//	T063,113,Inhaler Use,10.11.2025,10.12.2025
//	T064,113,Allergy Testing,15.12.2025,15.01.2026
//	T065,113,Inhaler Use,01.02.2026,28.02.2026
//	T066,114,Cardiac Rehab,01.10.2025,30.10.2025
//	T067,114,Medication Adjustment,05.10.2025,05.11.2025
//	T068,114,Cardiac Rehab,10.11.2025,10.12.2025
//	T069,114,Medication Adjustment,15.12.2025,15.01.2026
//	T070,114,Cardiac Rehab,01.02.2026,28.02.2026
//	T071,115,Rest,01.10.2025,07.10.2025
//	T072,115,Avoid Triggers,01.10.2025,31.10.2025
//	T073,115,Rest,08.10.2025,15.10.2025
//	T074,115,Avoid Triggers,01.11.2025,30.11.2025
//	T075,115,Rest,16.10.2025,23.10.2025
//	T076,116,Insulin Therapy,01.10.2025,31.10.2025
//	T077,116,Diet Counseling,05.10.2025,20.10.2025
//	T078,116,Exercise Plan,10.10.2025,10.11.2025
//	T079,116,Insulin Therapy,15.11.2025,15.12.2025
//	T080,116,Diet Counseling,01.01.2026,30.01.2026
//	T081,117,Blood Pressure Monitoring,03.10.2025,18.10.2025
//	T082,117,Stress Relief,10.10.2025,10.11.2025
//	T083,117,Blood Pressure Monitoring,15.11.2025,30.11.2025
//	T084,117,Stress Relief,01.12.2025,31.12.2025
//	T085,117,Blood Pressure Monitoring,01.01.2026,30.01.2026
//	T086,118,Inhaler Use,01.10.2025,31.10.2025
//	T087,118,Allergy Testing,05.10.2025,05.11.2025
//	T088,118,Inhaler Use,10.11.2025,10.12.2025
//	T089,118,Allergy Testing,15.12.2025,15.01.2026
//	T090,118,Inhaler Use,01.02.2026,28.02.2026
//	T091,119,Cardiac Rehab,01.10.2025,30.10.2025
//	T092,119,Medication Adjustment,05.10.2025,05.11.2025
//	T093,119,Cardiac Rehab,10.11.2025,10.12.2025
//	T094,119,Medication Adjustment,15.12.2025,15.01.2026
//	T095,119,Cardiac Rehab,01.02.2026,28.02.2026
//	T096,120,Rest,01.10.2025,07.10.2025
//	T097,120,Avoid Triggers,01.10.2025,31.10.2025
//	T098,120,Rest,08.10.2025,15.10.2025
//	T099,120,Avoid Triggers,01.11.2025,30.11.2025
//	T100,120,Rest,16.10.2025,23.10.2025
//	T101,121,Insulin Therapy,01.10.2025,31.10.2025
//	T102,121,Diet Counseling,05.10.2025,20.10.2025
//	T103,121,Exercise Plan,10.10.2025,10.11.2025
//	T104,121,Insulin Therapy,15.11.2025,15.12.2025
//	T105,121,Diet Counseling,01.01.2026,30.01.2026
//	T106,122,Blood Pressure Monitoring,03.10.2025,18.10.2025
//	T107,122,Stress Relief,10.10.2025,10.11.2025
//	T108,122,Blood Pressure Monitoring,15.11.2025,30.11.2025
//	T109,122,Stress Relief,01.12.2025,31.12.2025
//	T110,122,Blood Pressure Monitoring,01.01.2026,30.01.2026
//	T111,123,Inhaler Use,01.10.2025,31.10.2025
//	T112,123,Allergy Testing,05.10.2025,05.11.2025
//	T113,123,Inhaler Use,10.11.2025,10.12.2025
//	T114,123,Allergy Testing,15.12.2025,15.01.2026
//	T115,123,Inhaler Use,01.02.2026,28.02.2026
//	T116,124,Cardiac Rehab,01.10.2025,30.10.2025
//	T117,124,Medication Adjustment,05.10.2025,05.11.2025
//	T118,124,Cardiac Rehab,10.11.2025,10.12.2025
//	T119,124,Medication Adjustment,15.12.2025,15.01.2026
//	T120,124,Cardiac Rehab,01.02.2026,28.02.2026
//	T121,125,Rest,01.10.2025,07.10.2025
//	T122,125,Avoid Triggers,01.10.2025,31.10.2025
//	T123,125,Rest,08.10.2025,15.10.2025
//	T124,125,Avoid Triggers,01.11.2025,30.11.2025
//	T125,125,Rest,16.10.2025,23.10.2025
//	T126,126,Insulin Therapy,01.10.2025,31.10.2025
//	T127,126,Diet Counseling,05.10.2025,20.10.2025
//	T128,126,Exercise Plan,10.10.2025,10.11.2025
//	T129,126,Insulin Therapy,15.11.2025,15.12.2025
//	T130,126,Diet Counseling,01.01.2026,30.01.2026
//	T131,127,Blood Pressure Monitoring,03.10.2025,18.10.2025
//	T132,127,Stress Relief,10.10.2025,10.11.2025
//	T133,127,Blood Pressure Monitoring,15.11.2025,30.11.2025
//	T134,127,Stress Relief,01.12.2025,31.12.2025
//	T135,127,Blood Pressure Monitoring,01.01.2026,30.01.2026
//	T136,128,Inhaler Use,01.10.2025,31.10.2025
//	T137,128,Allergy Testing,05.10.2025,05.11.2025
//	T138,128,Inhaler Use,10.11.2025,10.12.2025
//	T139,128,Allergy Testing,15.12.2025,15.01.2026
//	T140,128,Inhaler Use,01.02.2026,28.02.2026
//	T141,129,Cardiac Rehab,01.10.2025,30.10.2025
//	T142,129,Medication Adjustment,05.10.2025,05.11.2025
//	T143,129,Cardiac Rehab,10.11.2025,10.12.2025
//	T144,129,Medication Adjustment,15.12.2025,15.01.2026
//	T145,129,Cardiac Rehab,01.02.2026,28.02.2026
//	T146,130,Rest,01.10.2025,07.10.2025
//	T147,130,Avoid Triggers,01.10.2025,31.10.2025
//	T148,130,Rest,08.10.2025,15.10.2025
//	T149,130,Avoid Triggers,01.11.2025,30.11.2025
//	T150,130,Rest,16.10.2025,23.10.2025

}
