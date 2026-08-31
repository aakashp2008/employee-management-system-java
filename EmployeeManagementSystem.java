import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

class Employee {
    private int id;
    private String name;
    private String department;
    private String designation;
    private double salary;
    private int attendance;

    public Employee(int id, String name, String department,
                    String designation, double salary, int attendance) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.designation = designation;
        this.salary = salary;
        this.attendance = attendance;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public String getDesignation() {
        return designation;
    }

    public double getSalary() {
        return salary;
    }

    public int getAttendance() {
        return attendance;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void setAttendance(int attendance) {
        this.attendance = attendance;
    }

    public double calculateBonus() {
        if (attendance >= 95) {
            return salary * 0.15;
        } else if (attendance >= 90) {
            return salary * 0.10;
        } else if (attendance >= 80) {
            return salary * 0.05;
        }

        return 0;
    }

    public double calculateDeduction() {
        if (attendance < 75) {
            return salary * 0.05;
        }

        return 0;
    }

    public double calculateNetSalary() {
        return salary + calculateBonus() - calculateDeduction();
    }

    public void display() {
        System.out.println("---------------------------------------------");
        System.out.println("Employee ID   : " + id);
        System.out.println("Name          : " + name);
        System.out.println("Department    : " + department);
        System.out.println("Designation   : " + designation);
        System.out.printf("Basic Salary  : ₹%.2f%n", salary);
        System.out.println("Attendance    : " + attendance + "%");
        System.out.printf("Bonus         : ₹%.2f%n", calculateBonus());
        System.out.printf("Deduction     : ₹%.2f%n", calculateDeduction());
        System.out.printf("Net Salary    : ₹%.2f%n", calculateNetSalary());
    }
}

public class EmployeeManagementSystem {

    static Scanner scanner = new Scanner(System.in);
    static ArrayList<Employee> employees = new ArrayList<>();

    public static void main(String[] args) {

        addSampleEmployees();

        int choice;

        do {
            displayMenu();
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addEmployee();
                    break;

                case 2:
                    viewEmployees();
                    break;

                case 3:
                    searchEmployee();
                    break;

                case 4:
                    updateEmployee();
                    break;

                case 5:
                    deleteEmployee();
                    break;

                case 6:
                    calculatePayroll();
                    break;

                case 7:
                    filterByDepartment();
                    break;

                case 8:
                    sortBySalary();
                    break;

                case 9:
                    sortByName();
                    break;

                case 10:
                    showStatistics();
                    break;

                case 11:
                    showHighestPaidEmployee();
                    break;

                case 12:
                    showLowestPaidEmployee();
                    break;

                case 13:
                    showAttendanceReport();
                    break;

                case 14:
                    clearAllEmployees();
                    break;

                case 15:
                    System.out.println("\nThank you for using Employee Management System!");
                    break;

                default:
                    System.out.println("\nInvalid choice. Please try again.");
            }

        } while (choice != 15);

        scanner.close();
    }

    static void displayMenu() {

        System.out.println("\n==================================================");
        System.out.println("          EMPLOYEE MANAGEMENT SYSTEM");
        System.out.println("==================================================");
        System.out.println("1.  Add Employee");
        System.out.println("2.  View All Employees");
        System.out.println("3.  Search Employee");
        System.out.println("4.  Update Employee");
        System.out.println("5.  Delete Employee");
        System.out.println("6.  Calculate Payroll");
        System.out.println("7.  Filter by Department");
        System.out.println("8.  Sort by Salary");
        System.out.println("9.  Sort by Name");
        System.out.println("10. Employee Statistics");
        System.out.println("11. Highest Paid Employee");
        System.out.println("12. Lowest Paid Employee");
        System.out.println("13. Attendance Report");
        System.out.println("14. Clear All Employees");
        System.out.println("15. Exit");
        System.out.println("==================================================");
    }

    static void addEmployee() {

        System.out.println("\n--------------- ADD EMPLOYEE ----------------");

        int id = readInt("Employee ID: ");

        if (findEmployee(id) != null) {
            System.out.println("Employee ID already exists.");
            return;
        }

        String name = readString("Employee Name: ");
        String department = readString("Department: ");
        String designation = readString("Designation: ");
        double salary = readDouble("Basic Salary: ₹");
        int attendance = readAttendance();

        Employee employee = new Employee(
                id,
                name,
                department,
                designation,
                salary,
                attendance
        );

        employees.add(employee);

        System.out.println("\nEmployee added successfully.");
    }

    static void viewEmployees() {

        if (employees.isEmpty()) {
            System.out.println("\nNo employee records found.");
            return;
        }

        System.out.println("\n==================================================");
        System.out.println("              ALL EMPLOYEES");
        System.out.println("==================================================");

        for (Employee employee : employees) {
            employee.display();
        }

        System.out.println("---------------------------------------------");
    }

    static void searchEmployee() {

        System.out.println("\n--------------- SEARCH EMPLOYEE ----------------");

        int id = readInt("Enter Employee ID: ");

        Employee employee = findEmployee(id);

        if (employee == null) {
            System.out.println("Employee not found.");
        } else {
            employee.display();
        }
    }

    static void updateEmployee() {

        System.out.println("\n--------------- UPDATE EMPLOYEE ----------------");

        int id = readInt("Enter Employee ID: ");

        Employee employee = findEmployee(id);

        if (employee == null) {
            System.out.println("Employee not found.");
            return;
        }

        System.out.println("\nEmployee found.");
        employee.display();

        System.out.println("\nEnter new details:");

        String name = readString("New Name: ");
        String department = readString("New Department: ");
        String designation = readString("New Designation: ");
        double salary = readDouble("New Salary: ₹");
        int attendance = readAttendance();

        employee.setName(name);
        employee.setDepartment(department);
        employee.setDesignation(designation);
        employee.setSalary(salary);
        employee.setAttendance(attendance);

        System.out.println("\nEmployee updated successfully.");
    }

    static void deleteEmployee() {

        System.out.println("\n--------------- DELETE EMPLOYEE ----------------");

        int id = readInt("Enter Employee ID: ");

        Employee employee = findEmployee(id);

        if (employee == null) {
            System.out.println("Employee not found.");
            return;
        }

        employees.remove(employee);

        System.out.println("Employee deleted successfully.");
    }

    static void calculatePayroll() {

        if (employees.isEmpty()) {
            System.out.println("\nNo employee records found.");
            return;
        }

        System.out.println("\n==================================================");
        System.out.println("                 PAYROLL REPORT");
        System.out.println("==================================================");

        double totalSalary = 0;
        double totalBonus = 0;
        double totalDeduction = 0;
        double totalNetSalary = 0;

        for (Employee employee : employees) {

            double salary = employee.getSalary();
            double bonus = employee.calculateBonus();
            double deduction = employee.calculateDeduction();
            double netSalary = employee.calculateNetSalary();

            System.out.println("---------------------------------------------");
            System.out.println("ID           : " + employee.getId());
            System.out.println("Name         : " + employee.getName());
            System.out.printf("Basic Salary : ₹%.2f%n", salary);
            System.out.printf("Bonus        : ₹%.2f%n", bonus);
            System.out.printf("Deduction    : ₹%.2f%n", deduction);
            System.out.printf("Net Salary   : ₹%.2f%n", netSalary);

            totalSalary += salary;
            totalBonus += bonus;
            totalDeduction += deduction;
            totalNetSalary += netSalary;
        }

        System.out.println("---------------------------------------------");
        System.out.printf("Total Basic Salary : ₹%.2f%n", totalSalary);
        System.out.printf("Total Bonus        : ₹%.2f%n", totalBonus);
        System.out.printf("Total Deduction    : ₹%.2f%n", totalDeduction);
        System.out.printf("Total Net Payroll  : ₹%.2f%n", totalNetSalary);
    }

    static void filterByDepartment() {

        String department = readString(
                "\nEnter Department: "
        );

        boolean found = false;

        System.out.println("\n--------------- DEPARTMENT REPORT ----------------");

        for (Employee employee : employees) {

            if (employee.getDepartment()
                    .equalsIgnoreCase(department)) {

                employee.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees found in this department.");
        }
    }

    static void sortBySalary() {

        employees.sort(
                Comparator.comparingDouble(Employee::getSalary)
                        .reversed()
        );

        System.out.println("\nEmployees sorted by salary (highest to lowest).");

        viewEmployees();
    }

    static void sortByName() {

        employees.sort(
                Comparator.comparing(Employee::getName,
                        String.CASE_INSENSITIVE_ORDER)
        );

        System.out.println("\nEmployees sorted alphabetically by name.");

        viewEmployees();
    }

    static void showStatistics() {

        if (employees.isEmpty()) {
            System.out.println("\nNo employee records found.");
            return;
        }

        double totalSalary = 0;
        double highestSalary = 0;
        double lowestSalary = employees.get(0).getSalary();

        int totalAttendance = 0;

        for (Employee employee : employees) {

            double salary = employee.getSalary();

            totalSalary += salary;
            totalAttendance += employee.getAttendance();

            if (salary > highestSalary) {
                highestSalary = salary;
            }

            if (salary < lowestSalary) {
                lowestSalary = salary;
            }
        }

        double averageSalary = totalSalary / employees.size();
        double averageAttendance =
                (double) totalAttendance / employees.size();

        System.out.println("\n==================================================");
        System.out.println("             EMPLOYEE STATISTICS");
        System.out.println("==================================================");

        System.out.println("Total Employees     : " + employees.size());
        System.out.printf("Total Salary        : ₹%.2f%n", totalSalary);
        System.out.printf("Average Salary      : ₹%.2f%n", averageSalary);
        System.out.printf("Highest Salary      : ₹%.2f%n", highestSalary);
        System.out.printf("Lowest Salary       : ₹%.2f%n", lowestSalary);
        System.out.printf("Average Attendance  : %.2f%%%n",
                averageAttendance);
    }

    static void showHighestPaidEmployee() {

        if (employees.isEmpty()) {
            System.out.println("\nNo employee records found.");
            return;
        }

        Employee highest = employees.stream()
                .max(Comparator.comparingDouble(Employee::getSalary))
                .orElse(null);

        System.out.println("\n--------------- HIGHEST PAID EMPLOYEE ----------------");

        if (highest != null) {
            highest.display();
        }
    }

    static void showLowestPaidEmployee() {

        if (employees.isEmpty()) {
            System.out.println("\nNo employee records found.");
            return;
        }

        Employee lowest = employees.stream()
                .min(Comparator.comparingDouble(Employee::getSalary))
                .orElse(null);

        System.out.println("\n--------------- LOWEST PAID EMPLOYEE ----------------");

        if (lowest != null) {
            lowest.display();
        }
    }

    static void showAttendanceReport() {

        if (employees.isEmpty()) {
            System.out.println("\nNo employee records found.");
            return;
        }

        System.out.println("\n==================================================");
        System.out.println("             ATTENDANCE REPORT");
        System.out.println("==================================================");

        for (Employee employee : employees) {

            System.out.println("---------------------------------------------");
            System.out.println("ID         : " + employee.getId());
            System.out.println("Name       : " + employee.getName());
            System.out.println("Attendance : " + employee.getAttendance() + "%");

            if (employee.getAttendance() >= 90) {
                System.out.println("Performance: Excellent");
            } else if (employee.getAttendance() >= 75) {
                System.out.println("Performance: Satisfactory");
            } else {
                System.out.println("Performance: Attendance Warning");
            }
        }
    }

    static void clearAllEmployees() {

        if (employees.isEmpty()) {
            System.out.println("\nNo records to clear.");
            return;
        }

        String confirmation =
                readString("Are you sure you want to delete all records? (yes/no): ");

        if (confirmation.equalsIgnoreCase("yes")) {

            employees.clear();

            System.out.println("All employee records deleted.");
        } else {
            System.out.println("Operation cancelled.");
        }
    }

    static Employee findEmployee(int id) {

        for (Employee employee : employees) {

            if (employee.getId() == id) {
                return employee;
            }
        }

        return null;
    }

    static int readAttendance() {

        while (true) {

            int attendance =
                    readInt("Attendance Percentage (0-100): ");

            if (attendance >= 0 && attendance <= 100) {
                return attendance;
            }

            System.out.println(
                    "Attendance must be between 0 and 100."
            );
        }
    }

    static int readInt(String message) {

        while (true) {

            try {

                System.out.print(message);

                return Integer.parseInt(
                        scanner.nextLine().trim()
                );

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid input. Please enter a valid number."
                );
            }
        }
    }

    static double readDouble(String message) {

        while (true) {

            try {

                System.out.print(message);

                double value = Double.parseDouble(
                        scanner.nextLine().trim()
                );

                if (value >= 0) {
                    return value;
                }

                System.out.println(
                        "Value cannot be negative."
                );

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid input. Please enter a valid amount."
                );
            }
        }
    }

    static String readString(String message) {

        while (true) {

            System.out.print(message);

            String value = scanner.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println(
                    "Input cannot be empty."
            );
        }
    }

    static void addSampleEmployees() {

        employees.add(new Employee(
                101,
                "Arun Kumar",
                "IT",
                "Software Developer",
                45000,
                95
        ));

        employees.add(new Employee(
                102,
                "Priya Sharma",
                "HR",
                "HR Executive",
                35000,
                88
        ));

        employees.add(new Employee(
                103,
                "Rahul Raj",
                "Finance",
                "Accountant",
                40000,
                92
        ));
    }
}
