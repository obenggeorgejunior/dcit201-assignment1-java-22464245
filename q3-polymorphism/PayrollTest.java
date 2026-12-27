
/*
 * Name: Obeng George Junior
 * Student ID: 22464245
 * Question: 3 - Polymorphism
 */

public class PayrollTest {
    public static void main(String[] args) {

        Employee[] staff = {
            new Employee("Ama Mensah", "ST001", 3000),
            new HourlyEmployee("Kojo Asare", "ST002", 20, 170),
            new CommissionEmployee("Esi Boateng", "ST003", 2000, 10000, 0.05),
            new Intern("Yaw Osei", "ST004")
        };

        System.out.println("STAFF PAYROLL");
        System.out.println("----------------------------");

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));

        System.out.printf("10%% Bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[0]));

        System.out.printf("15%% Bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 15));

        System.out.println("\nEMPLOYEE DESCRIPTIONS");

        for (Employee e : staff) {
            Payroll.describe(e);
        }
    }
}

    

