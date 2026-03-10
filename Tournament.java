// FILE: Tournament.java
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;

public class Tournament implements Serializable {
    private String name;
    private String sportType; 
    private ArrayList<Team> teams;
    private ArrayList<Match> fixtures;

    public Tournament(String name, String sportType) {
        this.name = name;
        this.sportType = sportType;
        this.teams = new ArrayList<>();
        this.fixtures = new ArrayList<>();
    }

    public String getName() { return name; }
    public String getSportType() { return sportType; }

    public void addTeam(Team t) {
        if (t.getSportType().equalsIgnoreCase(this.sportType)) {
            teams.add(t);
            System.out.println(" > Team added: " + t.getTeamName());
        } else {
            System.out.println(" ! Sport Mismatch. Cannot add " + t.getSportType() + " team.");
        }
    }

    // --- FIX: ADDED REMOVE TEAM FEATURE ---
    public void removeTeam(String teamName) {
        boolean removed = teams.removeIf(t -> t.getTeamName().equalsIgnoreCase(teamName));
        if (removed) System.out.println(" > Team " + teamName + " removed from tournament.");
        else System.out.println(" ! Team not found.");
    }

    public void createFixture(String h, String a, String date, String time, String venue, String ref) {
        Match m = new Match(h, a, "Tournament");
        m.scheduleEvent(date, time, venue, ref);
        fixtures.add(m);
    }

    public void viewFixtures() {
        System.out.println("\n--- FIXTURES: " + name + " ---");
        boolean found = false;
        for (int i = 0; i < fixtures.size(); i++) {
            Match m = fixtures.get(i);
            if (!m.isPlayed()) {
                System.out.println("[" + i + "] " + m.getSummary(sportType));
                found = true;
            }
        }
        if (!found) System.out.println("No upcoming matches.");
    }

    // --- FIX: ADDED 'OVERS' PARAMETER FOR REAL LIFE CRICKET ---
    public void recordMatchResult(int fixtureIndex, int s1, int w1, int s2, int w2, double overs) {
        if (fixtureIndex >= 0 && fixtureIndex < fixtures.size()) {
            Match m = fixtures.get(fixtureIndex);
            Team t1 = findTeam(m.getTeamA());
            Team t2 = findTeam(m.getTeamB());

            if (sportType.equalsIgnoreCase("Cricket")) {
                m.setCricketScore(s1, w1, s2, w2, overs); // Use custom overs
                
                // ICC RULES: Win = 2 Pts
                if (s1 > s2) t1.addPoints(2);
                else if (s2 > s1) t2.addPoints(2);
                else { t1.addPoints(1); t2.addPoints(1); }
            } else {
                m.setFootballScore(s1, s2);
                
                // FIFA RULES: Win = 3 Pts
                if (s1 > s2) t1.addPoints(3);
                else if (s2 > s1) t2.addPoints(3);
                else { t1.addPoints(1); t2.addPoints(1); }
            }
            
            System.out.println(" > Result Recorded!");
            if (sportType.equalsIgnoreCase("Cricket")) m.printCricketScoreCard();
        } else {
            System.out.println(" ! Invalid Match ID.");
        }
    }

    private Team findTeam(String name) {
        for (Team t : teams) if (t.getTeamName().equalsIgnoreCase(name)) return t;
        return null;
    }

    public void showStandings() {
        // Sort descending by points
        Collections.sort(teams, (t1, t2) -> t2.getPoints() - t1.getPoints());
        
        System.out.println("\n========= " + name + " STANDINGS =========");
        System.out.printf("%-15s | PTS\n", "TEAM");
        System.out.println("-------------------------");
        for (Team t : teams) System.out.printf("%-15s | %d\n", t.getTeamName(), t.getPoints());
        System.out.println("==========================================");
    }
}