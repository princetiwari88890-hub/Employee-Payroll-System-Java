import java.util.ArrayList;
import java.util.Scanner;

class Employee {
    int id;
    String name;
    double dailyWage;
    int daysWorked;

    Employee(int id, String name, double dailyWage, int daysWorked) {
        this.id = id;
        this.name = name;
        this.dailyWage = dailyWage;
        this.daysWorked = daysWorked;
    }

    double calculateSalary() {
        return dailyWage * daysWorked;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Days: " + daysWorked + " | Total Salary: Rs." + calculateSalary();
    }
}

public class PayrollSystem {
    public static void main(String[] args) {
        ArrayList<Employee> empList = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        empList.add(new Employee(101, "Rahul Sharma", 1200, 26));
        empList.add(new Employee(102, "Priya Verma", 1500, 24));

        while (true) {
            System.out.println("\n--- Employee Payroll System ---");
            System.out.println("1. Add Employee\n2. View Payroll Report\n3. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter Name: ");
                String name = sc.nextLine();
                System.out.print("Enter Daily Wage: ");
                double wage = sc.nextDouble();
                System.out.print("Enter Days Worked: ");
                int days = sc.nextInt();
                empList.add(new Employee(id, name, wage, days));
                System.out.println("Employee added!");
            } else if (choice == 2) {
                System.out.println("\n--- Monthly Salary Report ---");
                for (Employee e : empList) {
                    System.out.println(e);
                }
            } else if (choice == 3) {
                break;
            }
        }
        sc.close();
    }
}
