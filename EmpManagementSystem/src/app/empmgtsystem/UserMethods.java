package app.empmgtsystem;

import java.util.ArrayList;
import java.util.Scanner;

public class UserMethods {

    static ArrayList<User> list = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // Add employee
    static void addEmployee() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter Salary: ");
        double sal = sc.nextDouble();

        list.add(new User(id, name, dept, sal));
        System.out.println("Employee added successfully");
    }

    // Display all employees
    static void displayEmployees() {
        if (list.isEmpty()) {
            System.out.println("No employees found");
            return;
        }
        System.out.println("ID  Name  Dept  Salary");
        for (User u : list) {
            u.display();
        }
    }

    // Search by ID
    static User findById(int id) {
        for (User u : list) {
            if (u.getId() == id) {
                return u;
            }
        }
        return null;
    }

    // Update salary
    static void updateSalary() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        User u = findById(id);
        if (u != null) {
            System.out.print("Enter new salary: ");
            double sal = sc.nextDouble();
            u.setSalary(sal);
            System.out.println("Salary updated");
        } else {
            System.out.println("Employee not found");
        }
    }

    // Delete employee
    static void deleteEmployee() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId() == id) {
                list.remove(i);
                System.out.println("Employee deleted");
                return;
            }
        }
        System.out.println("Employee not found");
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n---- Employee Management System ----");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Update Employee Salary");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    displayEmployees();
                    break;
                case 3:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    User u = findById(id);
                    if (u != null)
                        u.display();
                    else
                        System.out.println("Employee not found");
                    break;
                case 4:
                    updateSalary();
                    break;
                case 5:
                    deleteEmployee();
                    break;
                case 6:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 6);
    }



}
