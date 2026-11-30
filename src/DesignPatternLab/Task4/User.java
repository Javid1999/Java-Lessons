package DesignPatternLab.Task4;

public class User {

    private String name;
    private String phoneNumber;
    private UserRole role;

    public User(String name, String phoneNumber, UserRole role) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.role = role;
    }

    public String getName() {
        return name;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public UserRole getRole() {
        return role;
    }
}
