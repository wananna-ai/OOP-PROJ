public class Citizen extends User {
    private String nationalID;
    private String district;

    public Citizen(String id, String name, String nationalID, String district, String pin) {
        super(id, name, pin); // Calls parent constructor
        this.nationalID = nationalID;
        this.district = district;
    }

    public String getNationalID() { return nationalID; }
    public String getDistrict() { return district; }

    @Override
    public void displayPortalMenu() {
        System.out.println("\n==========================================");
        System.out.println(" CITIZEN COMMAND BOARD (" + getName() + ")");
        System.out.println("==========================================");
        System.out.println("1. Submit Crowdsourced Incident Report");
        System.out.println("2. Upvote / Downvote Community Issues");
        System.out.println("3. Support Ongoing Projects");
        System.out.println("4. Grade Finished Projects (Satisfaction Audit)");
        System.out.println("5. View Candidate Profiles & Leaderboard");
        System.out.println("6. Logout");
    }
}
