\# DCIT 201 Assignment 1 – Object-Oriented Programming in Java



\## Student Information



\- \*\*Name:\*\* Obeng George Junior

\- \*\*Student ID:\*\* 22464245

\- \*\*GitHub Repository:\*\* https://github.com/obenggeorgejunior/dcit201-assignment1-java-22464245



\---



\# Question 1: Encapsulation – MoMo Wallet



\## Description



This question demonstrates encapsulation by implementing a Mobile Money Wallet system using Java.



The `MoMoWallet` class contains private attributes such as ownerName, phoneNumber, pin, balance, withdrawnToday and transactionCount.



Public methods provide controlled access to wallet operations, including `deposit()`, `withdraw()`, `transfer()` and `changePin()`.



The program also validates phone numbers and PINs and displays wallet information using a masked phone number.



\## How to Compile and Run



```powershell

cd q1-encapsulation

javac MoMoWallet.java WalletTest.java

java WalletTest

cd ..

```



\## Testing



The `WalletTest` class tests successful and unsuccessful deposits, withdrawals, transfers, incorrect PIN attempts, insufficient balance, daily withdrawal limits, PIN changes, getters, masked phone numbers and invalid phone numbers or PINs during construction.



The program was compiled and executed successfully.



\## Explanation of Encapsulation



\*\*Why is there no `setBalance()` method?\*\*



There is no `setBalance()` method because the balance should not be changed directly. It should only be modified through controlled operations such as `deposit()`, `withdraw()` and `transfer()`. This prevents unauthorized changes and ensures that wallet rules are followed.



\*\*Why is there no `getPin()` method?\*\*



There is no `getPin()` method because the PIN is confidential information. Making it accessible could expose the wallet owner's security details and allow unauthorized access.



\*\*What could go wrong if balance were public?\*\*



If the balance were public, anyone could directly change it without making a deposit or following withdrawal rules. Someone could increase the balance without depositing money or reduce it without a valid transaction. This would make the wallet insecure and unreliable.



\---



\# Question 2: Inheritance – Transport Fares



\## Description



This question demonstrates inheritance by creating different types of vehicles and calculating their transport fares based on the type of vehicle and distance travelled.



\## Class Hierarchy



```text

Vehicle

├── Trotro

├── Taxi

└── IntercityBus

&#x20;   └── VipBus

```



\- \*\*Vehicle:\*\* Parent class containing common vehicle information and basic fare calculation.

\- \*\*Trotro:\*\* Calculates fares using GHS 0.80 per kilometre.

\- \*\*Taxi:\*\* Has a fixed capacity of four passengers. Air-conditioned taxis charge 20% more.

\- \*\*IntercityBus:\*\* Represents an intercity bus and includes company information.

\- \*\*VipBus:\*\* Inherits from `IntercityBus` and charges 1.5 times the parent fare.



The subclasses use `super()` to call parent constructors and `super` to reuse parent methods. The `@Override` annotation identifies overridden methods.



\## How to Compile and Run



```powershell

cd q2-inheritance

javac Vehicle.java Trotro.java Taxi.java IntercityBus.java VipBus.java VehicleTest.java

java VehicleTest

cd ..

```



\## Testing and Output



The `VehicleTest.java` file creates four different vehicle objects and calculates their fares for a distance of 20 kilometres.



| Vehicle | Fare |

|---|---:|

| Trotro | GHS 21.00 |

| Taxi | GHS 48.00 |

| IntercityBus | GHS 50.00 |

| VipBus | GHS 90.00 |



All four vehicles were successfully compiled and tested.



\## Final Method Experiment



I attempted to override `getRegistrationNumber()` in the `Taxi` class.



The compiler produced an error similar to:



```text

getRegistrationNumber() in Taxi cannot override

getRegistrationNumber() in Vehicle

overridden method is final

```



This happens because `getRegistrationNumber()` in the `Vehicle` class was declared `final`.



A final method cannot be overridden by a subclass. This protects the original implementation and ensures that subclasses use the inherited method.



\---



\# Question 3: Polymorphism – Staff Payroll



\## Classes



\- \*\*Employee:\*\* Base class containing employee details and salary.

\- \*\*HourlyEmployee:\*\* Calculates normal and overtime pay.

\- \*\*CommissionEmployee:\*\* Calculates base salary plus commission.

\- \*\*Intern:\*\* Receives a fixed stipend of GHS 1,200.

\- \*\*Payroll:\*\* Contains payroll calculations, bonus methods and employee descriptions.

\- \*\*PayrollTest:\*\* Tests all employee types.



\## Compile-Time Polymorphism



Compile-time polymorphism is demonstrated through method overloading in the `calculateBonus()` method. One version calculates a default 10% bonus, while the other accepts a percentage supplied by the user.



\## Run-Time Polymorphism



Run-time polymorphism is demonstrated through method overriding. The subclasses override methods such as `calculatePay()` and `getRole()`. Java selects the appropriate method based on the actual object.



\## Employee Array



An `Employee\[]` array can store objects of `Employee` and its subclasses because they inherit from `Employee`. When methods are called, Java uses the actual object's overridden implementation.



\## How to Compile and Run



```powershell

cd q3-polymorphism

javac Employee.java HourlyEmployee.java CommissionEmployee.java Intern.java Payroll.java PayrollTest.java

java PayrollTest

cd ..

```



\## Sample Output



```text

Total Payroll: GHS 10200.00

10% Bonus: GHS 300.00

15% Bonus: GHS 450.00

```



The program also displays each employee's details and description.



\---



\# Question 4: Abstraction – Notification System



\## Classes and Interface



\- \*\*Notification:\*\* Abstract parent class containing the recipient, message, getters and common sending functionality.

\- \*\*Schedulable:\*\* Interface defining the `schedule()` method.

\- \*\*SmsNotification:\*\* Handles SMS notifications, validates phone numbers and calculates SMS costs.

\- \*\*EmailNotification:\*\* Handles email notifications and validates email addresses. Email is free.

\- \*\*PushNotification:\*\* Handles push notifications and validates device tokens. Push notifications are free.

\- \*\*NotificationService:\*\* Stores notifications in a `List`, sends them and schedules supported notifications.

\- \*\*NotificationTest:\*\* Tests all notification types, including invalid recipients and a long SMS.



\## Why Notification Is an Abstract Class



`Notification` is an abstract class because it provides common fields and methods shared by all notification types. It also declares abstract methods that subclasses must implement differently.



It cannot be instantiated directly because it is incomplete. The subclasses provide the specific implementations for SMS, Email and Push notifications.



\### Attempting to Instantiate Notification



The following statement was tested in the main method:



```java

Notification test = new Notification("0241234567", "Test message");

```



The compiler produced this error:



```text

NotificationTest.java:58: error: Notification is abstract; cannot be instantiated

Notification test = new Notification("0241234567", "Test message");

&#x20;                   ^

1 error

```



This error occurs because Java does not allow objects to be created directly from an abstract class.



\## Why Schedulable Is an Interface



`Schedulable` is an interface because it defines a behaviour that certain notification classes must provide without requiring them to share a common implementation.



SMS and Email implement the interface because they can be scheduled. Push notifications do not implement it because they are not schedulable.



\## How to Compile and Run



```powershell

cd q4-abstraction

javac Notification.java Schedulable.java SmsNotification.java EmailNotification.java PushNotification.java NotificationService.java NotificationTest.java

java NotificationTest

cd ..

```



\## Sample Output



```text

Total Cost: GHS 0.15



===== SCHEDULING NOTIFICATIONS =====

SMS scheduled for 2027-01-05 09:00 AM to 0241234567

SMS scheduled for 2027-01-05 09:00 AM to 0201234567

Email scheduled for 2027-01-05 09:00 AM to student@ug.edu.gh

```



\---



\# Compilation Requirements



Each question is stored in its own folder and can be compiled and executed independently.



The Java Development Kit (JDK) must be installed to compile and run the programs.



There are no package declarations, so the commands in each section should be executed from the corresponding question folder.



\# Use of AI Tools



ChatGPT was used to assist with understanding the assignment requirements, explaining Java concepts, developing the program structure and identifying test cases. I reviewed and tested the code to understand how the implementation works.



