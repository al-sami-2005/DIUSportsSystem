// FILE: User.java

public abstract class User {
    
    // Encapsulation: Fields are protected so child classes (Player/Admin) can use them
    protected int userId;
    protected String name;
    protected String department; 
    
    // Constructor
    public User(int userId, String name, String department) {
        this.userId = userId;
        this.name = name;
        this.department = department;
    }

    // Abstract Method
    public abstract void displayDashboard();

    // --- GETTERS (Encapsulation) ---
    
    public String getName() {
        return name;
    }

    // I ADDED THIS METHOD BELOW so Team.java can work:
    public String getDepartment() {
        return department;
    }
}