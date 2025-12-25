package application;

public class Condition implements Comparable<Condition> {
	private String ConditionName;
	private DCDoubleLinkedList<String> recommendedTreatments = new DCDoubleLinkedList<String>();
	private DCDoubleLinkedList<String> recommendedMedication = new DCDoubleLinkedList<String>();

	public Condition(String conditionName) {
		super();
		setConditionName(conditionName);

	}

	public String getConditionName() {
		return ConditionName;
	}

	@Override
	public String toString() {
		return "Condition [ConditionName=" + ConditionName + ", recommendedTreatments="
				+ recommendedTreatments.toString() + ", recommendedMedication=" + recommendedMedication.toString()
				+ "]";
	}

	public void setConditionName(String conditionName) {
		if (isValidConditionName(conditionName)) {
			ConditionName = conditionName;
		}

	}

	public static boolean isValidConditionName(String conditionName) {
		for (int i = 0; i < conditionName.length(); i++) {
			if (!Character.isAlphabetic(conditionName.charAt(i)) && !Character.isDigit(conditionName.charAt(i))
					&& conditionName.charAt(i) != ' ') {
				return false;
			}

		}
		return true;
	}

	public DCDoubleLinkedList<String> getRecommendedTreatments() {
		return recommendedTreatments;
	}

	public void setRecommendedTreatments(DCDoubleLinkedList<String> recommendedTreatments) {
		this.recommendedTreatments = recommendedTreatments;
	}

	public DCDoubleLinkedList<String> getRecommendedMedication() {
		return recommendedMedication;
	}

	public void setRecommendedMedication(DCDoubleLinkedList<String> recommendedMedication) {
		this.recommendedMedication = recommendedMedication;
	}

	public void addTreatments(String treatment) {
		recommendedTreatments.insertSorted(treatment);
	}

	public void addMedication(String medication) {
		recommendedMedication.insertSorted(medication);
	}

	@Override
	public int compareTo(Condition o) {
		// TODO Auto-generated method stub
		return this.ConditionName.compareTo(o.ConditionName);
	}

	// Diabetes|Insulin Therapy,Diet Counseling,Exercise Plan|Insulin,Metformin
//	Hypertension|Blood Pressure Monitoring,Stress Relief|Amlodipine,Lisinopril
//	Asthma|Inhaler Use,Allergy Testing|Salbutamol,Montelukast
//	Heart Disease|Cardiac Rehab,Medication Adjustment|Atorvastatin,Beta Blockers
//	Migraine|Rest,Avoid Triggers|Sumatriptan,Ibuprofen

}
