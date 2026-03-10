// FILE: SearchSystem.java

public class SearchSystem {

    // Method 1: Search by ID (Integer)
    public void searchPlayer(Player[] players, int id) {
        System.out.println("Searching for ID: " + id + "...");
        for (Player p : players) {
            // Check if p is not null (to avoid crashes on empty slots)
            // accessing protected 'userId' because we are in the same package
            if (p != null && p.userId == id) { 
                System.out.println("FOUND: ");
                p.displayDashboard();
                return;
            }
        }
        System.out.println(" > Player with ID " + id + " not found.");
    }

    // Method 2: Search by Name (String) - THIS IS OVERLOADING
    public void searchPlayer(Player[] players, String name) {
        System.out.println("Searching for Name: " + name + "...");
        for (Player p : players) {
            if (p != null && p.getName().equalsIgnoreCase(name)) {
                System.out.println("FOUND: ");
                p.displayDashboard();
                return;
            }
        }
        System.out.println(" > Player with Name " + name + " not found.");
    }
}