package com.example.uml_diagram;

//Dependency Inversion Principle : High level class should not be dependent on low level class


interface NotificationService {
    void sendNotification(String message);
}

class EmailService implements NotificationService {

    @Override
    public void sendNotification(String message) {
        System.out.println("Sending Email: " + message);
    }
}

class SMSService implements NotificationService {

    @Override
    public void sendNotification(String message) {
        System.out.println("Sending SMS: " + message);
    }
}

class User {

    private String name;

    User(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class UserService {

    private NotificationService notificationService;

    // Constructor injection
    UserService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void registerUser(User user) {
        System.out.println("User registered: " + user.getName());

        notificationService.sendNotification(
                "Welcome " + user.getName()
        );
    }
}

public class DependencyInversionPrinciple {

    public static void main(String[] args) {

        User user = new User("Ganesh");

        // Email notification
        NotificationService email = new EmailService();
        UserService emailUserService = new UserService(email);
        emailUserService.registerUser(user);

        System.out.println("----------------");

        // SMS notification
        NotificationService sms = new SMSService();
        UserService smsUserService = new UserService(sms);
        smsUserService.registerUser(user);
    }
}