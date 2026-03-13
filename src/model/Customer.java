package model;

public class Customer extends User {
    private String email;

    public Customer() {
    }

    public Customer(String userId, String username, String password, String email) {
        super(userId, username, password, "CUSTOMER");
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return getUserId() + "," + getUsername() + "," + getPassword() + "," + getRole() + "," + email;
    }
}