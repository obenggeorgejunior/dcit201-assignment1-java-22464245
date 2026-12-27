# Question 4: Abstraction – Student Notification Service

## Classes and Interface

- `Notification`: Abstract parent class containing the recipient, message, getters and common sending functionality.
- `Schedulable`: Interface defining the schedule method.
- `SmsNotification`: Handles SMS notifications, validates phone numbers and calculates SMS costs.
- `EmailNotification`: Handles email notifications and validates email addresses. Email is free.
- `PushNotification`: Handles push notifications and validates device tokens. Push notifications are free.
- `NotificationService`: Stores notifications in a List, sends them and schedules supported notifications.
- `NotificationTest`: Tests all notification types, including invalid recipients and a long SMS.

## Why Notification Is an Abstract Class

`Notification` is an abstract class because it provides common fields and methods shared by all notification types. It also declares abstract methods that subclasses must implement differently.

It cannot be instantiated directly because it is incomplete. The subclasses provide the specific implementations for SMS, Email and Push notifications.

### Attempting to Instantiate Notification

The following statement was tested in the main method:

```java
Notification test = new Notification("0241234567", "Test message");
```

**Compiler error:**

```text
NotificationTest.java:58: error: Notification is abstract; cannot be instantiated
Notification test = new Notification("0241234567", "Test message");
                    ^
1 error
```

This error occurs because Java does not allow objects to be created directly from an abstract class.

## Why Schedulable Is an Interface

`Schedulable` is an interface because it defines a behaviour that certain notification classes must provide without requiring them to share a common implementation.

SMS and Email implement the interface because they can be scheduled. Push notifications do not implement it because they are not schedulable.

## Sample Output

```text
Total Cost: GHS 0.15

===== SCHEDULING NOTIFICATIONS =====
SMS scheduled for 2027-01-05 09:00 AM to 0241234567
SMS scheduled for 2027-01-05 09:00 AM to 0201234567
Email scheduled for 2027-01-05 09:00 AM to student@ug.edu.gh
```

## How to Compile and Run

```bash
javac Notification.java Schedulable.java SmsNotification.java EmailNotification.java PushNotification.java NotificationService.java NotificationTest.java

java NotificationTest
```
