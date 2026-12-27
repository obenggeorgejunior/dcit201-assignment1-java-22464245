# Question 3: Polymorphism – Staff Payroll

## Classes
- `Employee`: Base class containing employee details and salary.
- `HourlyEmployee`: Calculates normal and overtime pay.
- `CommissionEmployee`: Calculates base salary plus commission.
- `Intern`: Receives a fixed stipend of GHS 1,200.
- `Payroll`: Contains payroll calculations, bonus methods and employee descriptions.
- `PayrollTest`: Tests all employee types.

## Compile-Time Polymorphism
Compile-time polymorphism is demonstrated through method overloading in the `calculateBonus()` method. One version calculates a default 10% bonus, while the other accepts a percentage supplied by the user.

## Run-Time Polymorphism
Run-time polymorphism is demonstrated through method overriding. The subclasses override methods such as `calculatePay()` and `getRole()`. Java selects the appropriate method based on the actual object.

## Employee Array
An `Employee[]` array can store objects of `Employee` and its subclasses because they inherit from `Employee`. When methods are called, Java uses the actual object's overridden implementation.

## How to Compile and Run

```bash
javac Employee.java HourlyEmployee.java CommissionEmployee.java Intern.java Payroll.java PayrollTest.java
java PayrollTest
```

## Sample Output

```text
Total Payroll: GHS 10200.00
10% Bonus: GHS 300.00
15% Bonus: GHS 450.00
```

The program also displays each employee's details and description.