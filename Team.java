// FILE: Team.java (FINAL MASTER VERSION - ALL FEATURES INCLUDED)
import java.util.ArrayList;

public class Team {
    private String teamName;
    private String sportType; // "Football" or "Cricket"
    
    // Roster (Using Array as per syllabus requirement)
    private Player[] players; 
    private int playerCount = 0;
    
    // Match History (Using ArrayList for infinite match history)
    private ArrayList<Match> friendlyMatches; 
    private ArrayList<Match> tournamentMatches;
    
    // Announcements
    private String lastAnnouncement = "No announcements yet.";

    // Tournament Stats (Ranking System)
    private int matchesPlayed = 0;
    private int wins = 0;
    private int draws = 0;
    private int losses = 0;
    private int points = 0;
    private int goalDiff = 0;

    // Constructor
    public Team(String teamName, String sportType, int maxSize) {
        this.teamName = teamName;
        this.sportType = sportType;
        this.players = new Player[maxSize]; 
        this.friendlyMatches = new ArrayList<>();
        this.tournamentMatches = new ArrayList<>();
    }

    // --- FEATURE 1: ROSTER MANAGEMENT ---
    public void addPlayer(Player p) {
        if (playerCount < players.length) {
            players[playerCount] = p;
            playerCount++;
            System.out.println(" + Added " + p.getName() + " to " + teamName);
        } else {
            System.out.println(" ! Team Full. Cannot add player.");
        }
    }

    public Player[] getPlayers() {
        return players;
    }

    // --- FEATURE 2: ANNOUNCEMENTS ---
    public void postAnnouncement(String message) {
        this.lastAnnouncement = message;
        System.out.println("📢 POSTED: " + message);
    }

    // New Getter for Player View
    public String getLastAnnouncement() { 
        return lastAnnouncement; 
    }

    public void showTeamList() {
        System.out.println("\n--- " + teamName.toUpperCase() + " ROSTER ---");
        System.out.println("📢 NOTICE: " + lastAnnouncement);
        for (int i = 0; i < playerCount; i++) {
            System.out.println((i+1) + ". " + players[i].getName() + " (" + players[i].getDepartment() + ")");
        }
    }

    // --- FEATURE 3: MATCH SCHEDULING (Friendly vs Tournament) ---
    public void addMatch(Match m, boolean isTournament) {
        if (isTournament) {
            tournamentMatches.add(m);
        } else {
            friendlyMatches.add(m);
        }
    }

    public void showSchedule() {
        System.out.println("\n=== " + teamName.toUpperCase() + " MATCH SCHEDULE ===");
        
        System.out.println("--- TOURNAMENT FIXTURES ---");
        if (tournamentMatches.isEmpty()) System.out.println(" (No matches yet)");
        for (Match m : tournamentMatches) {
            System.out.println(m.getSummary());
        }

        System.out.println("--- FRIENDLY FIXTURES ---");
        if (friendlyMatches.isEmpty()) System.out.println(" (No matches yet)");
        for (Match m : friendlyMatches) {
            System.out.println(m.getSummary());
        }
    }

    // --- FEATURE 4: RANKING STATS UPDATE ---
    public void recordTournamentResult(int scored, int conceded) {
        matchesPlayed++;
        goalDiff += (scored - conceded);

        if (scored > conceded) {
            wins++;
            points += 3; // Win = 3 Pts
        } else if (scored == conceded) {
            draws++;
            points += 1; // Draw = 1 Pt
        } else {
            losses++;
            // Loss = 0 Pts
        }
    }

    // --- FEATURE 5: SEARCH & LOGIN UTILITIES (NEW) ---
    
    // Search by ID (For Player Login)
    public Player findPlayerById(int id) {
        for (Player p : players) {
            if (p != null && p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    // Search by Name (For Coach)
    public void searchPlayerByName(String name) {
        boolean found = false;
        System.out.println("\n--- SEARCH RESULTS ---");
        for (Player p : players) {
            // Using contains() so "Sakib" finds "Sakib Al Hasan"
            if (p != null && p.getName().toLowerCase().contains(name.toLowerCase())) {
                p.viewMyStats(); // This calls the method in Player.java
                found = true;
            }
        }
        if (!found) System.out.println("No player found with name: " + name);
    }



    // --- MISSING METHOD FOR TOURNAMENT SCORING ---
    public void addPoints(int p) {
        this.points += p;
    }



    // Getters for Main.java and Tournament.java
    public String getTeamName() { return teamName; }
    public String getSportType() { return sportType; }
    public int getPoints() { return points; }
    
    // Formatting for the Leaderboard Table
    public String getStatsLine() {
        return String.format("%-15s | %-2d | %-2d | %-2d | %-2d | %-3d | %-3d", 
            teamName, matchesPlayed, wins, draws, losses, goalDiff, points);
    }



    // --- NEW FEATURE: PLAY FRIENDLY ---
    public void playFriendlyMatch(int index, int s1, int s2, String sport) {
        if (index >= 0 && index < friendlyMatches.size()) {
            Match m = friendlyMatches.get(index);
            if (sport.equalsIgnoreCase("Cricket")) {
                // Simplified T20 Friendly Logic (Runs/Wickets)
                // Assuming s1=Runs, s2=Wickets for both teams for simplicity in Friendly
                m.setCricketScore(s1, 2, s2, 5, 20.0); 
            } else {
                m.setFootballScore(s1, s2);
            }
            System.out.println(" > Friendly Result Recorded!");
        } else {
            System.out.println(" ! Invalid Match ID.");
        }
    }

    // --- NEW FEATURE: VIEW ONLY RESULTS (HISTORY) ---
    public void viewFriendlyResults() {
        System.out.println("\n--- " + teamName.toUpperCase() + " MATCH HISTORY ---");
        boolean found = false;
        for (Match m : friendlyMatches) {
            if (m.isPlayed()) { // Only show finished games
                System.out.println(m.getSummary());
                found = true;
            }
        }
        if (!found) System.out.println("No played matches found.");
    }

    // Helper to check size
    public int getFriendlyCount() { return friendlyMatches.size(); }


}