
// FILE: DataHandler.java
import java.io.*;
import java.util.ArrayList;

public class DataHandler {

    // Save everything to a file
    public static void saveData(ArrayList<Tournament> tourneys, ArrayList<Team> teams) {
        try {
            FileOutputStream fileOut = new FileOutputStream("sports_db.ser");
            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            out.writeObject(tourneys);
            out.writeObject(teams);
            out.close();
            fileOut.close();
            System.out.println(">>> DATA SAVED SUCCESSFULLY! See you tomorrow! <<<");
        } catch (IOException i) {
            i.printStackTrace();
        }
    }

    // Load everything from file
    // The line below fixes the Yellow Warnings!
    @SuppressWarnings("unchecked")
    public static boolean loadData(ArrayList<Tournament> tourneys, ArrayList<Team> teams) {
        try {
            FileInputStream fileIn = new FileInputStream("sports_db.ser");
            ObjectInputStream in = new ObjectInputStream(fileIn);

            // We must read in the EXACT order we wrote
            ArrayList<Tournament> loadedT = (ArrayList<Tournament>) in.readObject();
            ArrayList<Team> loadedTeams = (ArrayList<Team>) in.readObject();

            tourneys.clear();
            tourneys.addAll(loadedT);

            teams.clear();
            teams.addAll(loadedTeams);

            in.close();
            fileIn.close();
            return true;
        } catch (Exception i) {
            return false; // File not found (first time running)
        }
    }
}
