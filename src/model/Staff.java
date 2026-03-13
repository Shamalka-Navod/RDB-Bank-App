package model;

public class Staff extends User {
    public Staff() {
    }

    public Staff(String userId, String username, String password) {
        super(userId, username, password, "STAFF");
    }

    @Override
    public String toString() {
        return getUserId() + "," + getUsername() + "," + getPassword() + "," + getRole();
    }
}