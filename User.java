public abstract class User {
    private String id;
    private String name;
    private String pin;

    public User(String id, String name, String pin) {
        this.id = id;
        this.name = name;
        this.pin = pin;
    }

    // Encapsulated Getters and Setters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getPin() { return pin; }
    public void setPin(String pin) { this.pin = pin; }

    // Abstract method enforcing Polymorphism in subclasses
    public abstract void displayPortalMenu();
}
