/*
 * Name: Obeng George Junior
 * Student ID: 22464245
 * Question: 4 - Abstraction
 */

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        // Valid SMS
        service.add(new SmsNotification(
                "0241234567",
                "Your examination results are now available."
        ));

        // SMS longer than 160 characters
        service.add(new SmsNotification(
                "0201234567",
                "Dear student, please be informed that the faculty has scheduled an important academic meeting for all Level 200 students. Attendance is compulsory, and further details will be communicated soon."
        ));

        // Invalid SMS
        service.add(new SmsNotification(
                "12345",
                "This SMS has an invalid phone number."
        ));

        // Valid Email
        service.add(new EmailNotification(
                "student@ug.edu.gh",
                "Your registration has been confirmed."
        ));

        // Valid Push Notification
        service.add(new PushNotification(
                "tok_12345678",
                "You have a new notification from the faculty."
        ));

        // Invalid Push Notification
        service.add(new PushNotification(
                "invalid",
                "This push notification has an invalid token."
        ));

        System.out.println("===== SENDING NOTIFICATIONS =====");

        double totalCost = service.sendAll();

        System.out.printf("%nTotal Cost: GHS %.2f%n", totalCost);

        System.out.println("\n===== SCHEDULING NOTIFICATIONS =====");

        service.scheduleAll("2027-01-05 09:00 AM");
    
    }
    
}