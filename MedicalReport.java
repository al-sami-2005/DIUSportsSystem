// FILE: MedicalReport.java
public class MedicalReport {
    private String injuryType;      // e.g., "ACL Tear", "None"
    private int fitnessPercentage;  // 0 to 100
    private double weight;          // in kg
    private String doctorNote;      // e.g., "Needs 2 weeks rest"

    public MedicalReport(String injuryType, int fitnessPercentage, double weight, String doctorNote) {
        this.injuryType = injuryType;
        this.fitnessPercentage = fitnessPercentage;
        this.weight = weight;
        this.doctorNote = doctorNote;
    }

    // Professional Feature: Automated Match Eligibility Logic
    public boolean isMatchReady() {
        // If fitness is below 80% or there is an active injury, they cannot play
        return fitnessPercentage >= 85 && injuryType.equalsIgnoreCase("None");
    }

    public String getSummary() {
        String status = isMatchReady() ? "[MATCH READY]" : "[BANNED BY MEDICAL STAFF]";
        return status + " Fitness: " + fitnessPercentage + "% | Injury: " + injuryType;
    }

    // Getters for detailed view
    public double getWeight() { return weight; }
    public String getDoctorNote() { return doctorNote; }
}
