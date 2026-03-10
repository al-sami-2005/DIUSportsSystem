
// FILE: Match.java
import java.io.Serializable;

public class Match implements Serializable {
    // --- BASIC DETAILS ---
    private String teamA;
    private String teamB;
    private String matchType; // "Friendly" or "Tournament"

    // --- SCHEDULE DETAILS ---
    private String date;
    private String time;
    private String venue;
    private String referee = "TBD";
    private boolean isPlayed = false;

    // --- SCORECARD (UNIVERSAL) ---
    private int scoreA; // Football: Goals | Cricket: Runs
    private int scoreB;

    // --- CRICKET SPECIFIC STATS ---
    private int wicketsA;
    private int wicketsB;
    private double oversPlayed;
    private String matchResult;

    public Match(String teamA, String teamB, String matchType) {
        this.teamA = teamA;
        this.teamB = teamB;
        this.matchType = matchType;
    }

    // Friendly Schedule (Simple)
    public void scheduleEvent(String date, String time, String venue) {
        this.date = date;
        this.time = time;
        this.venue = venue;
        System.out.println(" > Friendly Scheduled: " + teamA + " vs " + teamB);
    }

    // Tournament Schedule (Detailed with Referee)
    public void scheduleEvent(String date, String time, String venue, String referee) {
        this.date = date;
        this.time = time;
        this.venue = venue;
        this.referee = referee;
        System.out.println(" > Match Scheduled: " + teamA + " vs " + teamB + " (Ref: " + referee + ")");
    }

    // --- SCORING METHODS ---

    public void setFootballScore(int goalsA, int goalsB) {
        this.scoreA = goalsA;
        this.scoreB = goalsB;
        this.isPlayed = true;
        if (scoreA > scoreB)
            this.matchResult = teamA + " Won";
        else if (scoreB > scoreA)
            this.matchResult = teamB + " Won";
        else
            this.matchResult = "Draw";
    }

    public void setCricketScore(int runsA, int wicketsA, int runsB, int wicketsB, double overs) {
        this.scoreA = runsA;
        this.wicketsA = wicketsA;
        this.scoreB = runsB;
        this.wicketsB = wicketsB;
        this.oversPlayed = overs;
        this.isPlayed = true;

        if (runsA > runsB) {
            this.matchResult = teamA + " WON by " + (runsA - runsB) + " Runs";
        } else if (runsB > runsA) {
            this.matchResult = teamB + " WON by " + (10 - wicketsB) + " Wickets";
        } else {
            this.matchResult = "TIED";
        }
    }

    // --- DISPLAY ---
    public void printCricketScoreCard() {
        if (!isPlayed)
            return;
        System.out.println("\n==============================================");
        System.out.println("          OFFICIAL MATCH SCORECARD            ");
        System.out.println("==============================================");
        System.out.println(" MATCH:   " + teamA + " vs " + teamB);
        System.out.println(" RESULT:  " + matchResult);
        System.out.println("----------------------------------------------");
        System.out.printf(" %-15s: %d/%d  (%.1f Ov)\n", teamA, scoreA, wicketsA, oversPlayed);
        System.out.printf(" %-15s: %d/%d  (%.1f Ov)\n", teamB, scoreB, wicketsB, oversPlayed);
        System.out.println("==============================================\n");
    }

    // Summary for Tournament (Uses Sport Type)
    public String getSummary(String sport) {
        if (!isPlayed)
            return String.format("%-10s | %s vs %s (Date: %s)", matchType, teamA, teamB, date);

        if (sport.equalsIgnoreCase("Cricket")) {
            return String.format("%-10s | %s vs %s : %d/%d vs %d/%d (%s)",
                    matchType, teamA, teamB, scoreA, wicketsA, scoreB, wicketsB, matchResult);
        } else {
            return String.format("%-10s | %s vs %s : %d - %d (%s)",
                    matchType, teamA, teamB, scoreA, scoreB, matchResult);
        }
    }

    // Summary for Friendly (Default)
    public String getSummary() {
        return getSummary("Football"); // Default fallback to avoid errors
    }

    // Getters
    public String getTeamA() {
        return teamA;
    }

    public String getTeamB() {
        return teamB;
    }

    public boolean isPlayed() {
        return isPlayed;
    }
}