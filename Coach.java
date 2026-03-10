// FILE: Coach.java
public class Coach extends User {
    
    public Coach(int userId, String name, String department) {
        super(userId, name, department);
    }

    // Feature: Request Equipment
    public void requestEquipment(String itemName) {
        System.out.println("REQ: Coach " + this.name + " has requested: " + itemName);
        System.out.println(" > Status: Sent to Admin for approval.");
    }

    @Override
    public void displayDashboard() {
        System.out.println("COACH DASHBOARD: " + this.name + " (" + this.department + ")");
    }
}
