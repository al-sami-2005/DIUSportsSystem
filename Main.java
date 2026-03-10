
// FILE: Main.java (FIXED: Friendly shows for both Home & Away teams)
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    // GLOBAL DATABASE
    static ArrayList<Team> allTeams = new ArrayList<>();
    static ArrayList<Tournament> allTournaments = new ArrayList<>();

    // OVERLAP PREVENTION SYSTEM
    static ArrayList<String> bookedSlots = new ArrayList<>();

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println("   UNIVERSITY SPORTS MANAGEMENT SYSTEM (PRO)");
        System.out.println("=================================================");

        // --- DATA PERSISTENCE ---
        System.out.println("1. Load Previous Data");
        System.out.println("2. Start Fresh System");
        System.out.print("Choice: ");
        int startChoice = scanner.nextInt();
        scanner.nextLine();

        if (startChoice == 1) {
            if (DataHandler.loadData(allTournaments, allTeams)) {
                System.out.println(" > Data Loaded Successfully!");
            } else {
                System.out.println(" ! No save file found. Starting fresh.");
                preloadData();
            }
        } else {
            preloadData();
        }

        while (true) {
            // STEP 1: SELECT SPORT
            System.out.println("\n--- SELECT SPORT TO MANAGE ---");
            System.out.println("1. Football (EPL Style)");
            System.out.println("2. Cricket (ICC Style)");
            System.out.println("3. Save & Exit");
            System.out.print("Choice: ");
            int sportChoice = scanner.nextInt();
            scanner.nextLine();

            if (sportChoice == 3) {
                DataHandler.saveData(allTournaments, allTeams);
                break;
            }

            String currentSport = (sportChoice == 1) ? "Football" : "Cricket";

            // --- ROLE LOGIN ---
            System.out.println("\n--- IDENTIFY YOURSELF ---");
            System.out.println("1. Admin / Organizer (Full Access)");
            System.out.println("2. Coach / Player (Restricted Access)");
            System.out.print("Enter Role: ");
            int roleChoice = scanner.nextInt();
            scanner.nextLine();

            if (roleChoice == 2) {
                manageTeamSquad(currentSport);
            } else {
                boolean inDashboard = true;
                while (inDashboard) {
                    System.out.println("\n--- " + currentSport.toUpperCase() + " ADMIN DASHBOARD ---");
                    System.out.println("1. View Registered Teams");
                    System.out.println("2. Manage Tournament (League Table/Fixtures)");
                    System.out.println("3. Add New Team to System");
                    System.out.println("4. Schedule Friendly Fixture (Set Time/Venue)");
                    System.out.println("5. Play Friendly Match (Enter Score)");
                    System.out.println("6. View Friendly Match Results (History)");
                    System.out.println("7. View Upcoming Friendly Schedule");
                    System.out.println("8. MANAGE TEAM SQUAD (Coach/Player Login)");
                    System.out.println("9. Back to Home Page");
                    System.out.print("Enter Choice: ");
                    int menuChoice = scanner.nextInt();
                    scanner.nextLine();

                    switch (menuChoice) {
                        case 1: // View Teams
                            System.out.println("\nList of " + currentSport + " Teams:");
                            for (Team t : allTeams) {
                                if (t.getSportType().equalsIgnoreCase(currentSport)) {
                                    System.out.println(" - " + t.getTeamName());
                                }
                            }
                            break;

                        case 2:
                            manageTournament(currentSport);
                            break;

                        case 3: // Add Team
                            System.out.print("Enter New Team Name: ");
                            String newName = scanner.nextLine();
                            allTeams.add(new Team(newName, currentSport, 15));
                            System.out.println(" > Success! Team Added.");
                            break;

                        case 4: // Schedule Friendly (WITH FIX)
                            scheduleFriendly(currentSport);
                            break;

                        case 5: // Play Friendly
                            System.out.print("Enter Team Name: ");
                            Team tPlay = findGlobalTeam(scanner.nextLine());
                            if (tPlay != null) {
                                tPlay.showSchedule();
                                System.out.print("Enter Match Index to Play: ");
                                int idx = scanner.nextInt();
                                System.out.print("Enter Your Score: ");
                                int s1 = scanner.nextInt();
                                System.out.print("Enter Opponent Score: ");
                                int s2 = scanner.nextInt();
                                tPlay.playFriendlyMatch(idx, s1, s2, currentSport);
                            } else
                                System.out.println(" ! Team not found.");
                            break;

                        case 6: // View History
                            System.out.print("Enter Team Name: ");
                            Team tView = findGlobalTeam(scanner.nextLine());
                            if (tView != null)
                                tView.viewFriendlyResults();
                            else
                                System.out.println(" ! Team not found.");
                            break;

                        case 7: // View Schedule
                            System.out.print("Enter Team Name: ");
                            Team tSched = findGlobalTeam(scanner.nextLine());
                            if (tSched != null)
                                tSched.showSchedule();
                            else
                                System.out.println(" ! Team not found.");
                            break;

                        case 8:
                            manageTeamSquad(currentSport);
                            break;

                        case 9:
                            inDashboard = false;
                            break;
                    }
                }
            }
        }
    }

    // =========================================================
    // HELPER METHOD: SCHEDULE FRIENDLY (FIXED FOR BOTH TEAMS)
    // =========================================================
    public static void scheduleFriendly(String sport) {
        System.out.println("\n--- SCHEDULE FRIENDLY (" + sport + ") ---");
        System.out.print("Home Team: ");
        String f1 = scanner.nextLine();
        System.out.print("Away Team: ");
        String f2 = scanner.nextLine();

        System.out.print("Date (DD/MM): ");
        String fDate = scanner.nextLine();
        System.out.print("Time (e.g. 16:00): ");
        String fTime = scanner.nextLine();
        System.out.print("Venue (e.g. MainField): ");
        String fVenue = scanner.nextLine();

        // OVERLAP CHECK
        String bookingKey = fDate + "-" + fTime + "-" + fVenue;

        if (bookedSlots.contains(bookingKey)) {
            System.out.println("\n!!! SCHEDULE CONFLICT !!!");
            System.out.println("The " + fVenue + " is already booked at " + fTime + " on " + fDate);
            return;
        }

        Team home = findGlobalTeam(f1);
        Team away = findGlobalTeam(f2); // FIX: Find the away team too

        if (home != null && away != null) {
            // Validate Sport Type
            if (!home.getSportType().equalsIgnoreCase(sport) || !away.getSportType().equalsIgnoreCase(sport)) {
                System.out.println(" ! Error: One of the teams does not play " + sport);
                return;
            }

            Match m = new Match(f1, f2, "Friendly");
            m.scheduleEvent(fDate, fTime, fVenue, "TBD");

            // FIX: Add match to BOTH teams
            home.addMatch(m, false);
            away.addMatch(m, false);

            bookedSlots.add(bookingKey);
            System.out.println(" > Success! Match Scheduled for both " + f1 + " and " + f2);
        } else {
            System.out.println(" ! Error: One or both teams not found.");
        }
    }

    // =========================================================
    // SECTION 2: TOURNAMENT MANAGEMENT
    // =========================================================
    public static void manageTournament(String sport) {
        System.out.print("\nEnter Tournament Name (Create/Manage): ");
        String tName = scanner.nextLine();

        Tournament activeTour = null;
        for (Tournament t : allTournaments) {
            if (t.getName().equalsIgnoreCase(tName))
                activeTour = t;
        }
        if (activeTour == null) {
            activeTour = new Tournament(tName, sport);
            allTournaments.add(activeTour);
            System.out.println(" > New Tournament Created.");
        }

        boolean managing = true;
        while (managing) {
            System.out.println("\n--- " + activeTour.getName() + " (" + sport + ") ---");
            System.out.println("1. Add Team to League");
            System.out.println("2. Remove Team");
            System.out.println("3. Create Fixture (Schedule)");
            System.out.println("4. WATCH FIXTURES (View Schedule)");
            System.out.println("5. Play Match (Enter Score)");
            System.out.println("6. View Professional Standings");
            System.out.println("7. Back");
            System.out.print("Choice: ");
            int c = scanner.nextInt();
            scanner.nextLine();

            switch (c) {
                case 1:
                    System.out.print("Team Name to Add: ");
                    Team t = findGlobalTeam(scanner.nextLine());
                    if (t != null)
                        activeTour.addTeam(t);
                    else
                        System.out.println(" ! Team not registered globally.");
                    break;
                case 2:
                    System.out.print("Team Name to Remove: ");
                    activeTour.removeTeam(scanner.nextLine());
                    break;
                case 3: // CREATE FIXTURE
                    System.out.print("Home: ");
                    String h = scanner.nextLine();
                    System.out.print("Away: ");
                    String a = scanner.nextLine();
                    System.out.print("Date: ");
                    String d = scanner.nextLine();
                    System.out.print("Time: ");
                    String tm = scanner.nextLine();
                    System.out.print("Venue: ");
                    String v = scanner.nextLine();
                    System.out.print("Referee: ");
                    String r = scanner.nextLine();

                    String key = d + "-" + tm + "-" + v;
                    if (bookedSlots.contains(key)) {
                        System.out.println(" ! ERROR: Venue Conflict!");
                    } else {
                        activeTour.createFixture(h, a, d, tm, v, r);
                        bookedSlots.add(key);
                    }
                    break;
                case 4:
                    activeTour.viewFixtures();
                    break;
                case 5: // PLAY MATCH
                    activeTour.viewFixtures();
                    System.out.println("Enter Match Index (0, 1...) to Play (-1 to cancel):");
                    int idx = scanner.nextInt();
                    if (idx != -1) {
                        if (sport.equalsIgnoreCase("Cricket")) {
                            System.out.print("Home Runs: ");
                            int s1 = scanner.nextInt();
                            System.out.print("Home Wickets: ");
                            int w1 = scanner.nextInt();
                            System.out.print("Away Runs: ");
                            int s2 = scanner.nextInt();
                            System.out.print("Away Wickets: ");
                            int w2 = scanner.nextInt();
                            System.out.print("Overs: ");
                            double ov = scanner.nextDouble();
                            activeTour.recordMatchResult(idx, s1, w1, s2, w2, ov);
                        } else {
                            System.out.print("Home Goals: ");
                            int s1 = scanner.nextInt();
                            System.out.print("Away Goals: ");
                            int s2 = scanner.nextInt();
                            activeTour.recordMatchResult(idx, s1, 0, s2, 0, 90.0);
                        }
                    }
                    break;
                case 6:
                    activeTour.showStandings();
                    break;
                case 7:
                    managing = false;
                    break;
            }
        }
    }

    // --- SQUAD MANAGEMENT ---
    public static void manageTeamSquad(String sport) {
        System.out.print("\nEnter Team Name to Login: ");
        String name = scanner.nextLine();
        Team activeTeam = findGlobalTeam(name);

        if (activeTeam != null && activeTeam.getSportType().equalsIgnoreCase(sport)) {
            System.out.println("\n--- SELECT SQUAD ROLE ---");
            System.out.println("1. Coach / Manager");
            System.out.println("2. Player");
            System.out.print("Choice: ");
            int role = scanner.nextInt();
            scanner.nextLine();

            if (role == 1)
                coachMenu(activeTeam);
            else if (role == 2)
                playerMenu(activeTeam);
            else
                System.out.println("Invalid Role.");
        } else {
            System.out.println(" ! Team not found or does not match sport.");
        }
    }

    public static void coachMenu(Team t) {
        Coach sessionCoach = new Coach(99, "Session Coach", "Management");
        boolean managing = true;
        while (managing) {
            System.out.println("\n=== COACH DASHBOARD: " + t.getTeamName().toUpperCase() + " ===");
            System.out.println("1. Register New Player");
            System.out.println("2. Request Equipment");
            System.out.println("3. View Match Schedule");
            System.out.println("4. Post Team Announcement");
            System.out.println("5. Search Player (by Name)");
            System.out.println("6. View Full Roster");
            System.out.println("7. Logout");
            System.out.print("Enter Choice: ");
            int c = scanner.nextInt();
            scanner.nextLine();

            switch (c) {
                case 1:
                    addPlayerToTeam(t);
                    break;
                case 2:
                    System.out.print("Item: ");
                    sessionCoach.requestEquipment(scanner.nextLine());
                    break;
                case 3:
                    t.showSchedule();
                    break;
                case 4:
                    System.out.print("Notice: ");
                    t.postAnnouncement(scanner.nextLine());
                    break;
                case 5:
                    System.out.print("Search Name: ");
                    t.searchPlayerByName(scanner.nextLine());
                    break;
                case 6:
                    t.showTeamList();
                    break;
                case 7:
                    managing = false;
                    break;
            }
        }
    }

    public static void playerMenu(Team t) {
        System.out.print("Enter Your Player ID to Login: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        Player loggedInPlayer = t.findPlayerById(id);

        if (loggedInPlayer != null) {
            System.out.println(" > Login Successful. Welcome, " + loggedInPlayer.getName());
            boolean active = true;
            while (active) {
                System.out.println("\n--- PLAYER PORTAL ---");
                System.out.println("1. View My Stats (Profile)");
                System.out.println("2. View Match Schedule");
                System.out.println("3. Check Announcements");
                System.out.println("4. Logout");
                System.out.print("Choice: ");
                int c = scanner.nextInt();
                scanner.nextLine();

                switch (c) {
                    case 1:
                        loggedInPlayer.viewMyStats();
                        break;
                    case 2:
                        t.showSchedule();
                        break;
                    case 3:
                        System.out.println("\n📢 LATEST NOTICE: " + t.getLastAnnouncement());
                        break;
                    case 4:
                        active = false;
                        break;
                }
            }
        } else {
            System.out.println(" ! Login Failed. ID not found.");
        }
    }

    public static void addPlayerToTeam(Team t) {
        System.out.println("\n--- NEW PLAYER REGISTRATION ---");
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Dept: ");
        String dept = scanner.nextLine();
        System.out.print("Position: ");
        String pos = scanner.nextLine();
        System.out.print("Age: ");
        int age = scanner.nextInt();
        System.out.print("Height (ft): ");
        double height = scanner.nextDouble();
        scanner.nextLine();

        System.out.println("- Medical Check -");
        System.out.print("Injury (None/Type): ");
        String inj = scanner.nextLine();
        System.out.print("Fitness (0-100): ");
        int fit = scanner.nextInt();
        System.out.print("Weight (kg): ");
        double w = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Dr. Note: ");
        String note = scanner.nextLine();

        MedicalReport mr = new MedicalReport(inj, fit, w, note);
        int id = 1000 + (int) (Math.random() * 9000);
        Player p = new Player(id, name, dept, pos, age, height, mr);

        t.addPlayer(p);
        System.out.println(" > Player Registered! Assigned ID: " + id);
    }

    public static void preloadData() {
        Team t1 = new Team("CSE Tigers", "Cricket", 15);
        Team t2 = new Team("EEE Sharks", "Cricket", 15);
        Team t3 = new Team("SWE Strikers", "Football", 15);
        allTeams.add(t1);
        allTeams.add(t2);
        allTeams.add(t3);
    }

    public static Team findGlobalTeam(String name) {
        for (Team t : allTeams) {
            if (t.getTeamName().equalsIgnoreCase(name))
                return t;
        }
        return null;
    }
}