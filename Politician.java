public class Politician extends User {
    private String district;
    private String platform;
    private int trustScore;
    private String tier;

    public Politician(String id, String pin, String name, String district, String platform, int trustScore, String tier) {
        super(id, name, pin);
        this.district = district;
        this.platform = platform;
        this.trustScore = trustScore;
        this.tier = tier;
    }

    public String getDistrict() { return district; }
    public String getPlatform() { return platform; }
    public int getTrustScore() { return trustScore; }
    public String getTier() { return tier; }
    
    public void setTrustScore(int score) { 
        this.trustScore = score; 
        updateTier();
    }

    private void updateTier() {
        if (trustScore >= 90) tier = "Gold Tier Leader";
        else if (trustScore >= 75) tier = "Silver Tier Leader";
        else if (trustScore >= 60) tier = "Bronze Tier Leader";
        else tier = "Needs Improvement";
    }

    @Override
    public void displayPortalMenu() {
        System.out.println("\n🎮 ==================================================================== 🎮");
        System.out.println(" WELCOME, " + getName().toUpperCase() + "! ");
        System.out.println(" REGION : " + district);
        System.out.println(" TRUST SCORE : " + trustScore + " / 100 PTS [" + tier + "] ");
        System.out.println("🎮 ==================================================================== 🎮");
        System.out.println("1. View Quest Board & Claim Community Project");
        System.out.println("2. Upload Quest Completion Proof");
        System.out.println("3. View Personal Score Breakdown");
        System.out.println("4. Logout of Command Center");
    }
}
