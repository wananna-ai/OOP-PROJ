public class Admin extends User {
    public Admin(String id, String name, String pin) {
        super(id, name, pin);
    }

    @Override
    public void displayPortalMenu() {
        System.out.println("\n==========================================");
        System.out.println(" SYSTEM ADMINISTRATOR DASHBOARD ");
        System.out.println("==========================================");
        System.out.println("1. Insert New Candidate Profile & Credentials");
        System.out.println("2. Remove Existing Candidate Profile");
        System.out.println("3. Process Account Recovery Requests");
        System.out.println("4. Back to Main Menu");
    }
}
