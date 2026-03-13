package model;

public class Notification {
    private String notificationId;
    private String username;
    private String message;

    public Notification() {
    }

    public Notification(String notificationId, String username, String message) {
        this.notificationId = notificationId;
        this.username = username;
        this.message = message;
    }

    public String getNotificationId() {
        return notificationId;
    }

    public String getUsername() {
        return username;
    }

    public String getMessage() {
        return message;
    }

    public void setNotificationId(String notificationId) {
        this.notificationId = notificationId;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return notificationId + "," + username + "," + message;
    }
}