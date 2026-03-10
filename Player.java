// FILE: Player.java
public class Player extends User {
    private String position;
    private int age;
    private double height;
    private MedicalReport medicalReport; 

    // Constructor (Same as before)
    public Player(int userId, String name, String department, String position, int age, double height, MedicalReport report) {
        super(userId, name, department);
        this.position = position;
        this.age = age;
        this.height = height;
        this.medicalReport = report;
    }

    // --- FEATURE: VIEW STATS (Player View) ---
    public void viewMyStats() {
        System.out.println("\n========================================");
        System.out.println("       PLAYER PROFILE CARD");
        System.out.println("========================================");
        System.out.println(" Name:     " + name);
        System.out.println(" ID:       " + userId);
        System.out.println(" Dept:     " + department);
        System.out.println(" Position: " + position);
        System.out.println(" Age:      " + age + " | Height: " + height + "ft");
        System.out.println("----------------------------------------");
        System.out.println(" MEDICAL STATUS: " + medicalReport.getSummary());
        System.out.println(" DOCTOR NOTE:    " + medicalReport.getDoctorNote());
        System.out.println("========================================");
    }
    
    // Getter for ID (Crucial for Login)
    public int getId() { return userId; }
    
    // Abstract method implementation
    @Override
    public void displayDashboard() { viewMyStats(); }
}