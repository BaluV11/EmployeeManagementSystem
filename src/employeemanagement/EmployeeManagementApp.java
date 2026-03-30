package employeemanagement;
import java.util.*;
import java.io.*;

public class EmployeeManagementApp {
    public static void main(String[] args) {
        EmployeeService empService = new EmployeeService();
        empService.loadFromFile();   // Load old employee data when app starts

        Scanner sc = new Scanner(System.in);
        String service;
        int input;

        do {
            System.out.println("------------------------------------------------");
            System.out.println("| Note :- Enter the Option Number Only          |");
            System.out.println("------------------------------------------------");
            System.out.println("========================");
            System.out.println("1.Add Employee ");
            System.out.println("2.View Employee");
            System.out.println("3.Search Employee");
            System.out.println("4.Update Employee");
            System.out.println("5.Delete Employee");
            System.out.println("6.Total Employees");
            System.out.println("7.Highest Paid Employee");
            System.out.println("8.Exit");
            System.out.println("=========================");

            service = sc.next();

            try {
                input = Integer.parseInt(service);
            } catch (Exception e) {
                System.out.println("Invalid input ! Please enter Number only");
                input = 0;
                continue;
            }

            switch (input) {
                case 1 -> {
                    System.out.println("__________________________________________");
                    System.out.println("|         Add the Employee Details       |");
                    System.out.println("__________________________________________");
                    System.out.println();

                    System.out.println("Enter Id : ");
                    String id = sc.next();
                    sc.nextLine();

                    System.out.println("Enter Name : ");
                    String name = sc.nextLine();

                    System.out.println("Enter Age : ");
                    while (!sc.hasNextInt()) {
                        System.out.println("Invalid Age! Enter numeric value");
                        sc.next();
                    }
                    String age = sc.next();
                    sc.nextLine();

                    System.out.println("Enter Department : ");
                    String department = sc.nextLine();

                    System.out.println("Enter Salary : ");
                    while (!sc.hasNextDouble()) {
                        System.out.println("Invalid Salary ! Enter numeric value");
                        sc.next();
                    }
                    double newSalary = sc.nextDouble();
                    sc.nextLine();

                    empService.addEmployee(id, name, age, department, newSalary);
                }

                case 2 -> {
                    empService.viewEmployees();
                }

                case 3 -> {
                    System.out.println("Enter Employee Id : ");
                    String id = sc.next();
                    empService.searchEmployee(id);
                }

                case 4 -> {
                    int opt;
                    do {
                        System.out.println("1.Update ID");
                        System.out.println("2.Update Name");
                        System.out.println("3.Update Age");
                        System.out.println("4.Update Department");
                        System.out.println("5.Update Salary");
                        System.out.println("6.Exit");
                        opt = sc.nextInt();

                        switch (opt) {
                            case 1 -> {
                                System.out.println("|----------------------------------------------------------|");
                                System.out.println("Enter Employee's Current Id : ");
                                String currId = sc.next();
                                System.out.println("Enter New Employee's Id : ");
                                String newId = sc.next();
                                empService.updateEmployeeId(currId, newId);
                                System.out.println("|-----------------------------------------------------------|");
                            }

                            case 2 -> {
                                System.out.println("|----------------------------------------------------------|");
                                System.out.println("Enter Id : ");
                                String id = sc.next();
                                sc.nextLine();
                                System.out.println("Enter Employee's New Name : ");
                                String newName = sc.nextLine();
                                empService.updateEmployeeName(id, newName);
                                System.out.println("|----------------------------------------------------------|");
                            }

                            case 3 -> {
                                System.out.println("|----------------------------------------------------------|");
                                System.out.println("Enter Id : ");
                                String id = sc.next();
                                sc.nextLine();
                                System.out.println("Enter Employee's New Age : ");
                                while (!sc.hasNextInt()) {
                                    System.out.println("Invalid Age ! Enter Numeric value");
                                    sc.next();
                                }
                                String newAge = sc.next();
                                sc.nextLine();
                                empService.updateEmployeeAge(id, newAge);
                                System.out.println("|----------------------------------------------------------|");
                            }

                            case 4 -> {
                                System.out.println("|----------------------------------------------------------|");
                                System.out.println("Enter Id : ");
                                String id = sc.next();
                                sc.nextLine();
                                System.out.println("Enter Employee's New Department Name : ");
                                String newDepName = sc.nextLine();
                                empService.updateEmployeeDepartment(id, newDepName);
                                System.out.println("|----------------------------------------------------------|");
                            }

                            case 5 -> {
                                System.out.println("|----------------------------------------------------------|");
                                System.out.println("Enter Id : ");
                                String id = sc.next();
                                sc.nextLine();
                                System.out.println("Enter Employee's New Salary : ");
                                while (!sc.hasNextDouble()) {
                                    System.out.println("Invalid Salary ! Enter numeric value");
                                    sc.next();   // FIXED BUG
                                }
                                double newSalary = sc.nextDouble();
                                sc.nextLine();
                                empService.updateEmployeeSalary(id, newSalary);
                                System.out.println("|----------------------------------------------------------|");
                            }

                            case 6 -> {
                                System.out.println("Exiting Update Menu....");
                            }

                            default -> {
                                System.out.println("Please enter valid input !");
                            }
                        }
                    } while (opt != 6);
                }

                case 5 -> {
                    System.out.println("Enter Employee ID : ");
                    String id = sc.next();
                    empService.deleteEmployee(id);
                }

                case 6 -> {
                    empService.totalEmployees();
                }

                case 7 -> {
                    empService.highestPaidEmployee();
                }

                case 8 -> {
                    empService.saveToFile();
                    System.out.println("Exiting the Application....");
                }

                default -> {
                    System.out.println("Please enter valid input !");
                }
            }

        } while (input != 8);

        sc.close();
    }
}
