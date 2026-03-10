// FILE: Admin.java

public class Admin extends User {
    private double budget;

    public Admin(int userId, String name, String department, double initialBudget) {
        super(userId, name, department);
        this.budget = initialBudget;
    }

    // Feature: Admin adds money to the club budget
    // Syllabus: Exception Handling logic
    public void allocateBudget(double amount) {
        try {
            if (amount < 0) {
                // throwing an exception if input is invalid
                throw new IllegalArgumentException("Budget amount cannot be negative!");
            }
            this.budget += amount;
            System.out.println(" > Success! Budget increased by " + amount);
            System.out.println(" > Total Current Budget: " + this.budget);
        } catch (IllegalArgumentException e) {
            // Catching the error so the program doesn't crash
            System.out.println(" > ERROR: " + e.getMessage());
        }
    }

    @Override
    public void displayDashboard() {
        System.out.println("ADMIN DASHBOARD: " + name + " (Budget: $" + budget + ")");
    }
}