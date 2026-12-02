import java.io.*;
import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static final int MAX_CAPACITY = 100;
    static final int MAX_TRACKING = 1000;
    
    static String[][] citizenMatrix = new String[MAX_CAPACITY][5];
    static int citizenCount = 0;
    static String activeNationalID = "";
    static String activeCitizenName = "";
    
    static String[][] recoveryMatrix = new String[MAX_CAPACITY][4];
    static int recoveryCount = 0;
    
    static String[][] incidentMatrix = new String[MAX_CAPACITY][11];
    static int reportCount = 0;
    
    static String[][] candidateMatrix = new String[MAX_CAPACITY][7];
    static int candidateCount = 0;
    static int nextCandidateNumber = 101;
    
    static String[][] userVotesMatrix = new String[MAX_TRACKING][3];
    static int userVotesCount = 0;
    
    static String[][] userSupportMatrix = new String[MAX_TRACKING][2];
    static int userSupportCount = 0;
    
    static String[][] userAuditMatrix = new String[MAX_TRACKING][3];
    static int userAuditCount = 0;

    public static void main(String[] args) {
        loadDataFromFile();
        if (candidateCount == 0) {
            candidateMatrix[0] = new String[]{"POL-101", "7788", "Hon. Juan Dela Cruz", "District 1 - Batangas", "Clean Energy & Roads", "92", "Gold Tier Leader"};
            candidateMatrix[1] = new String[]{"POL-102", "1122", "Hon. Maria Santos", "District 2 - Batangas", "Youth & Healthcare", "88", "Silver Tier Leader"};
            candidateMatrix[2] = new String[]{"POL-103", "3344", "Hon. Pedro Reyes", "District 1 - Batangas", "Agriculture & Tech", "75", "Bronze Tier Leader"};
            candidateCount = 3;
            updateNextCandidateNumber();
            saveDataToFile();
        }
        
        boolean isRunning = true;
        while (isRunning) {
            System.out.println("\n=======================================================");
            System.out.println(" POLITIQ: GAMIFIED CIVIC PLATFORM FOR VOTERS ");
            System.out.println("=======================================================");
            System.out.println("Select Portal Entry:");
            System.out.println("1. Citizen / Voter Portal");
            System.out.println("2. Politician / Candidate Portal");
            System.out.println("3. System Administrator Portal");
            System.out.println("4. Exit System");
            System.out.print("Select Choice (1-4): ");
            int choice = readIntInput();
            switch (choice) {
                case 1 -> openCitizenPortal();
                case 2 -> openPoliticianPortal();
                case 3 -> openAdminPortal();
                case 4 -> {
                    System.out.println("\nExiting PolitiQ System. Thank you for empowering civic engagement!");
                    isRunning = false;
                }
                default -> System.out.println("[ERROR] Invalid choice. Select 1 to 4.");
            }
        }
    }

    private static int readIntInput() {
        while (!scanner.hasNextInt()) {
            System.out.println("[ERROR] Please enter a valid numeric choice.");
            scanner.nextLine();
            System.out.print("Enter choice: ");
        }
        int val = scanner.nextInt();
        scanner.nextLine();
        return val;
    }

    private static boolean isValidPIN(String pin) {
        return pin != null && pin.trim().matches("\\d{4}");
    }

    private static boolean isNationalIDRegistered(String nationalID) {
        for (int i = 0; i < citizenCount; i++) {
            if (citizenMatrix[i][2].equalsIgnoreCase(nationalID)) return true;
        }
        return false;
    }

    public static void openCitizenPortal() {
        boolean back = false;
        while (!back) {
            System.out.println("\n==========================================");
            System.out.println(" CITIZEN / VOTER PORTAL ");
            System.out.println("==========================================");
            System.out.println("1. Login to Account");
            System.out.println("2. Register New Account");
            System.out.println("3. File Account Recovery Request");
            System.out.println("4. Back to Main Menu");
            System.out.print("Select Option (1-4): ");
            int choice = readIntInput();
            switch (choice) {
                case 1 -> { if (loginCitizen()) openCitizenDashboard(); }
                case 2 -> registerCitizen();
                case 3 -> fileAccountRecoveryRequest();
                case 4 -> back = true;
                default -> System.out.println("[ERROR] Invalid choice.");
            }
        }
    }

    public static void registerCitizen() {
        System.out.println("\n--- CITIZEN REGISTRATION ---");
        if (citizenCount >= MAX_CAPACITY) { System.out.println("[ERROR] Capacity full."); return; }
        System.out.print("Enter Full Legal Name: "); String name = scanner.nextLine().trim();
        System.out.print("Enter National ID Number: "); String nationalID = scanner.nextLine().trim();
        System.out.print("Enter District / City: "); String district = scanner.nextLine().trim();
        System.out.print("Set Secret 4-Digit PIN: "); String pin = scanner.nextLine().trim();
        
        if (name.isEmpty() || nationalID.isEmpty() || district.isEmpty() || !isValidPIN(pin)) {
            System.out.println("[ERROR] Invalid input fields or PIN format.");
            return;
        }
        if (isNationalIDRegistered(nationalID)) {
            System.out.println("[ERROR] National ID already registered.");
            return;
        }
        
        String accID = "CIT-" + (101 + citizenCount);
        citizenMatrix[citizenCount++] = new String[]{accID, name, nationalID, district, pin};
        saveDataToFile();
        System.out.println("[SUCCESS] Account created: " + accID);
    }

    public static boolean loginCitizen() {
        System.out.print("Enter National ID: "); String id = scanner.nextLine().trim();
        System.out.print("Enter PIN: "); String pin = scanner.nextLine().trim();
        for (int i = 0; i < citizenCount; i++) {
            if (citizenMatrix[i][2].equalsIgnoreCase(id) && citizenMatrix[i][4].equals(pin)) {
                activeNationalID = citizenMatrix[i][2];
                activeCitizenName = citizenMatrix[i][1];
                System.out.println("[SUCCESS] Welcome back, " + activeCitizenName + "!");
                return true;
            }
        }
        System.out.println("[DENIED] Invalid credentials.");
        return false;
    }

    public static void fileAccountRecoveryRequest() {
        System.out.print("Enter National ID: "); String id = scanner.nextLine().trim();
        System.out.print("Enter Full Legal Name: "); String name = scanner.nextLine().trim();
        if (!isNationalIDRegistered(id)) { System.out.println("[INFO] ID not found."); return; }
        recoveryMatrix[recoveryCount++] = new String[]{"REC-" + (501 + recoveryCount), id, name, "PENDING_ADMIN_REVIEW"};
        saveDataToFile();
        System.out.println("[SUCCESS] Recovery request filed.");
    }

    private static void openCitizenDashboard() {
        Citizen citizen = new Citizen("CIT-ACTIVE", activeCitizenName, activeNationalID, "Batangas", "0000");
        boolean logout = false;
        while (!logout) {
            citizen.displayPortalMenu(); // Polymorphism in action
            System.out.print("Select Action (1-6): ");
            int choice = readIntInput();
            switch (choice) {
                case 1 -> submitReport();
                case 2 -> voteOnReport();
                case 3 -> supportOngoingProject();
                case 4 -> auditFinishedProject();
                case 5 -> displayCandidatesAndLeaderboard();
                case 6 -> { activeNationalID = ""; activeCitizenName = ""; logout = true; }
                default -> System.out.println("[ERROR] Invalid selection.");
            }
        }
    }

    private static void submitReport() {
        System.out.print("Enter Location: "); String loc = scanner.nextLine().trim();
        System.out.print("Enter Description (min 10 chars): "); String desc = scanner.nextLine().trim();
        if (loc.isEmpty() || desc.length() < 10) { System.out.println("[ERROR] Invalid description length."); return; }
        
        String rptID = "RPT-" + (1001 + reportCount);
        incidentMatrix[reportCount++] = new String[]{rptID, loc, desc, "1", "0", "COMMUNITY_VOTING", "UNASSIGNED", "0", "0", "0", "NONE"};
        userVotesMatrix[userVotesCount++] = new String[]{activeNationalID, rptID, "UP"};
        saveDataToFile();
        System.out.println("[SUCCESS] Report submitted: " + rptID);
    }

    private static void voteOnReport() {
        viewAllReports();
        System.out.print("Enter Report ID to Vote On: "); String id = scanner.nextLine().trim();
        int idx = findReportIndex(id);
        if (idx == -1) { System.out.println("[ERROR] Report not found."); return; }
        
        System.out.print("Vote -> (1) Upvote | (2) Downvote: ");
        int choice = readIntInput();
        int ups = Integer.parseInt(incidentMatrix[idx][3]);
        int downs = Integer.parseInt(incidentMatrix[idx][4]);
        if (choice == 1) ups++; else downs++;
        incidentMatrix[idx][3] = String.valueOf(ups);
        incidentMatrix[idx][4] = String.valueOf(downs);
        saveDataToFile();
        System.out.println("[SUCCESS] Vote recorded.");
    }

    private static void supportOngoingProject() {
        viewAllReports();
        System.out.print("Enter Report ID to support: "); String id = scanner.nextLine().trim();
        int idx = findReportIndex(id);
        if (idx != -1 && "IN_PROGRESS".equals(incidentMatrix[idx][5])) {
            int exp = Integer.parseInt(incidentMatrix[idx][7]) + 1;
            incidentMatrix[idx][7] = String.valueOf(exp);
            saveDataToFile();
            System.out.println("[SUCCESS] Support tracked.");
        } else { System.out.println("[ERROR] Invalid project state."); }
    }

    private static void auditFinishedProject() {
        viewAllReports();
        System.out.print("Enter Finished Report ID to Audit: "); String id = scanner.nextLine().trim();
        int idx = findReportIndex(id);
        if (idx != -1 && "FINISHED".equals(incidentMatrix[idx][5])) {
            System.out.print("Satisfied? (1=Yes, 2=No): ");
            int choice = readIntInput();
            int sat = Integer.parseInt(incidentMatrix[idx][8]);
            int unsat = Integer.parseInt(incidentMatrix[idx][9]);
            if (choice == 1) sat++; else unsat++;
            incidentMatrix[idx][8] = String.valueOf(sat);
            incidentMatrix[idx][9] = String.valueOf(unsat);
            recalculateCandidateScore(incidentMatrix[idx][6]);
            saveDataToFile();
            System.out.println("[SUCCESS] Audit recorded.");
        } else { System.out.println("[ERROR] Project not finished or found."); }
    }

    public static void openPoliticianPortal() {
        System.out.print("Enter Politician ID (e.g., POL-101): "); String id = scanner.nextLine().trim();
        System.out.print("Enter PIN: "); String pin = scanner.nextLine().trim();
        int polIdx = -1;
        for (int i = 0; i < candidateCount; i++) {
            if (candidateMatrix[i][0].equalsIgnoreCase(id) && candidateMatrix[i][1].equals(pin)) {
                polIdx = i; break;
            }
        }
        if (polIdx == -1) { System.out.println("[ERROR] Authentication failed."); return; }
        openPoliticianDashboard(polIdx);
    }

    private static void openPoliticianDashboard(int polIdx) {
        Politician pol = new Politician(candidateMatrix[polIdx][0], candidateMatrix[polIdx][1], candidateMatrix[polIdx][2], candidateMatrix[polIdx][3], candidateMatrix[polIdx][4], Integer.parseInt(candidateMatrix[polIdx][5]), candidateMatrix[polIdx][6]);
        boolean logout = false;
        while (!logout) {
            pol.displayPortalMenu(); // Polymorphism
            System.out.print("Select Option (1-4): ");
            int choice = readIntInput();
            switch (choice) {
                case 1 -> claimProject(pol.getName());
                case 2 -> uploadCompletionProof(pol.getName());
                case 3 -> System.out.println("Score: " + pol.getTrustScore() + " | Tier: " + pol.getTier());
                case 4 -> logout = true;
                default -> System.out.println("[ERROR] Invalid selection.");
            }
        }
    }

    private static void claimProject(String polName) {
        viewAllReports();
        System.out.print("Enter Report ID to claim: "); String id = scanner.nextLine().trim();
        int idx = findReportIndex(id);
        if (idx != -1 && "COMMUNITY_VOTING".equals(incidentMatrix[idx][5])) {
            incidentMatrix[idx][5] = "IN_PROGRESS";
            incidentMatrix[idx][6] = polName;
            saveDataToFile();
            System.out.println("[SUCCESS] Project claimed.");
        } else { System.out.println("[ERROR] Cannot claim report."); }
    }

    private static void uploadCompletionProof(String polName) {
        System.out.print("Enter completed Report ID: "); String id = scanner.nextLine().trim();
        int idx = findReportIndex(id);
        if (idx != -1 && "IN_PROGRESS".equals(incidentMatrix[idx][5]) && polName.equalsIgnoreCase(incidentMatrix[idx][6])) {
            System.out.print("Enter Proof File Name: "); String proof = scanner.nextLine().trim();
            incidentMatrix[idx][5] = "FINISHED";
            incidentMatrix[idx][10] = proof;
            saveDataToFile();
            System.out.println("[SUCCESS] Project marked as FINISHED.");
        } else { System.out.println("[ERROR] Invalid reference."); }
    }

    public static void openAdminPortal() {
        System.out.print("Enter Admin Password: ");
        if (!"password".equals(scanner.nextLine().trim())) { System.out.println("[DENIED] Wrong password."); return; }
        Admin admin = new Admin("ADM-01", "System Admin", "0000");
        boolean back = false;
        while (!back) {
            admin.displayPortalMenu(); // Polymorphism
            System.out.print("Choice: ");
            int choice = readIntInput();
            switch (choice) {
                case 1 -> insertCandidate();
                case 2 -> removeCandidate();
                case 3 -> processAccountRecovery();
                case 4 -> back = true;
            }
        }
    }

    private static void insertCandidate() {
        System.out.print("Name: "); String name = scanner.nextLine().trim();
        System.out.print("District: "); String district = scanner.nextLine().trim();
        System.out.print("Platform: "); String platform = scanner.nextLine().trim();
        System.out.print("4-Digit PIN: "); String pin = scanner.nextLine().trim();
        if (!isValidPIN(pin)) { System.out.println("[ERROR] Invalid PIN."); return; }
        
        String polID = "POL-" + nextCandidateNumber++;
        candidateMatrix[candidateCount++] = new String[]{polID, pin, name, district, platform, "75", "Bronze Tier Leader"};
        saveDataToFile();
        System.out.println("[SUCCESS] Candidate added: " + polID);
    }

    private static void removeCandidate() {
        displayCandidatesAndLeaderboard();
        System.out.print("Enter Politician ID to remove: "); String id = scanner.nextLine().trim();
        int target = -1;
        for (int i = 0; i < candidateCount; i++) {
            if (candidateMatrix[i][0].equalsIgnoreCase(id)) { target = i; break; }
        }
        if (target == -1) { System.out.println("[ERROR] Not found."); return; }
        
        String remName = candidateMatrix[target][2];
        for (int i = target; i < candidateCount - 1; i++) candidateMatrix[i] = candidateMatrix[i + 1];
        candidateMatrix[--candidateCount] = null;
        saveDataToFile();
        System.out.println("[SUCCESS] Removed candidate: " + remName);
    }

    private static void processAccountRecovery() {
        if (recoveryCount == 0) { System.out.println("No pending requests."); return; }
        for (int i = 0; i < recoveryCount; i++) {
            if ("PENDING_ADMIN_REVIEW".equals(recoveryMatrix[i][3])) {
                System.out.println("Recovery ID: " + recoveryMatrix[i][0] + " | Name: " + recoveryMatrix[i][2]);
                System.out.print("Approve? (1=Yes, 2=No): ");
                if (readIntInput() == 1) {
                    System.out.print("Set New 4-Digit PIN: ");
                    String newPin = scanner.nextLine().trim();
                    if (!isValidPIN(newPin)) { System.out.println("[ERROR] Invalid PIN format."); continue; }
                    
                    for (int j = 0; j < citizenCount; j++) {
                        if (citizenMatrix[j][2].equalsIgnoreCase(recoveryMatrix[i][1])) {
                            citizenMatrix[j][4] = newPin;
                            break;
                        }
                    }
                    recoveryMatrix[i][3] = "APPROVED";
                    saveDataToFile();
                    System.out.println("[SUCCESS] Account recovered with new PIN: " + newPin);
                }
            }
        }
    }

    private static void recalculateCandidateScore(String candidateName) {
        int sat = 0, unsat = 0;
        for (int i = 0; i < reportCount; i++) {
            if (incidentMatrix[i][6].equalsIgnoreCase(candidateName) && "FINISHED".equals(incidentMatrix[i][5])) {
                sat += Integer.parseInt(incidentMatrix[i][8]);
                unsat += Integer.parseInt(incidentMatrix[i][9]);
            }
        }
        int total = sat + unsat;
        for (int i = 0; i < candidateCount; i++) {
            if (candidateMatrix[i][2].equalsIgnoreCase(candidateName)) {
                int score = (total == 0) ? Integer.parseInt(candidateMatrix[i][5]) : (int)Math.round(((double)sat / total) * 100);
                candidateMatrix[i][5] = String.valueOf(score);
                if (score >= 90) candidateMatrix[i][6] = "Gold Tier Leader";
                else if (score >= 75) candidateMatrix[i][6] = "Silver Tier Leader";
                else if (score >= 60) candidateMatrix[i][6] = "Bronze Tier Leader";
                else candidateMatrix[i][6] = "Needs Improvement";
                break;
            }
        }
    }

    private static void displayCandidatesAndLeaderboard() {
        System.out.println("\n--- LEADERBOARD ---");
        for (int i = 0; i < candidateCount; i++) {
            System.out.println(candidateMatrix[i][0] + " | " + candidateMatrix[i][2] + " | " + candidateMatrix[i][5] + " Pts [" + candidateMatrix[i][6] + "]");
        }
    }

    private static void viewAllReports() {
        System.out.println("\n--- ALL REPORTS ---");
        for (int i = 0; i < reportCount; i++) {
            System.out.println("ID: " + incidentMatrix[i][0] + " | Status: " + incidentMatrix[i][5] + " | Loc: " + incidentMatrix[i][1]);
        }
    }

    private static int findReportIndex(String id) {
        for (int i = 0; i < reportCount; i++) {
            if (incidentMatrix[i][0].equalsIgnoreCase(id)) return i;
        }
        return -1;
    }

    private static void saveDataToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FileManage.DATA_FILE))) {
            writer.println("===CITIZENS===" + citizenCount);
            for (int i = 0; i < citizenCount; i++) writer.println(FileManage.encodeRecord(citizenMatrix[i]));
            writer.println("===RECOVERIES===" + recoveryCount);
            for (int i = 0; i < recoveryCount; i++) writer.println(FileManage.encodeRecord(recoveryMatrix[i]));
            writer.println("===INCIDENTS===" + reportCount);
            for (int i = 0; i < reportCount; i++) writer.println(FileManage.encodeRecord(incidentMatrix[i]));
            writer.println("===CANDIDATES===" + candidateCount);
            for (int i = 0; i < candidateCount; i++) writer.println(FileManage.encodeRecord(candidateMatrix[i]));
            writer.println("===VOTES===" + userVotesCount);
            for (int i = 0; i < userVotesCount; i++) writer.println(FileManage.encodeRecord(userVotesMatrix[i]));
            writer.println("===SUPPORTS===" + userSupportCount);
            for (int i = 0; i < userSupportCount; i++) writer.println(FileManage.encodeRecord(userSupportMatrix[i]));
            writer.println("===AUDITS===" + userAuditCount);
            for (int i = 0; i < userAuditCount; i++) writer.println(FileManage.encodeRecord(userAuditMatrix[i]));
            writer.println("===NEXT_CANDIDATE_NUMBER===");
            writer.println(nextCandidateNumber);
        } catch (IOException e) {
            System.out.println("[WARNING] Save failed.");
        }
    }

    private static void loadDataFromFile() {
        File file = new File(FileManage.DATA_FILE);
        if (!file.exists()) return;
        String currentSection = "";
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isEmpty()) continue;
                if (line.startsWith("===")) { currentSection = line.replaceAll("\\d+$", ""); continue; }
                String[] parts = line.split(";;", -1);
                for (int i = 0; i < parts.length; i++) parts[i] = FileManage.decodeField(parts[i]);
                
                switch (currentSection) {
                    case "===CITIZENS===" -> citizenMatrix[citizenCount++] = parts;
                    case "===RECOVERIES===" -> recoveryMatrix[recoveryCount++] = parts;
                    case "===INCIDENTS===" -> incidentMatrix[reportCount++] = parts;
                    case "===CANDIDATES===" -> candidateMatrix[candidateCount++] = parts;
                    case "===VOTES===" -> userVotesMatrix[userVotesCount++] = parts;
                    case "===SUPPORTS===" -> userSupportMatrix[userSupportCount++] = parts;
                    case "===AUDITS===" -> userAuditMatrix[userAuditCount++] = parts;
                    case "===NEXT_CANDIDATE_NUMBER===" -> nextCandidateNumber = Integer.parseInt(line.trim());
                }
            }
        } catch (IOException e) {
            System.out.println("[WARNING] Load failed.");
        }
    }

    private static void updateNextCandidateNumber() {
        int highest = 100;
        for (int i = 0; i < candidateCount; i++) {
            try { highest = Math.max(highest, Integer.parseInt(candidateMatrix[i][0].substring(4))); } catch (Exception ignored) {}
        }
        nextCandidateNumber = Math.max(nextCandidateNumber, highest + 1);
    }
}
