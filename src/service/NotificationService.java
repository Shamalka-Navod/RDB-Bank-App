package service;

import model.Notification;
import util.FileManager;

import java.util.List;

public class NotificationService {

    private FileManager fileManager = new FileManager();

    public List<Notification> getNotifications(String username) {
        return fileManager.getNotificationsByUsername(username);
    }
}