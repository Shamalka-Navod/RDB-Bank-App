package model;

public class Admin extends User {
    public Admin() {
    }

    public Admin(String userId, String username, String password) {
        super(userId, username, password, "ADMIN");
    }

    @Override
    public String toString() {
        return getUserId() + "," + getUsername() + "," + getPassword() + "," + getRole();
    }
}