package employeemanagement;
import java.util.*;
import java.io.*;

public class EmployeeService {
    HashMap<String, Employee> empls = new HashMap<>();
    private final String FILE_NAME = "employees.txt";

    public void addEmployee(String id, String name, String age, String department, double salary) {
        if (id.isBlank() || name.isBlank() || age.isBlank() || department.isBlank()) {
            System.out.println("Details Cannot Be Empty !");
            return;
        }
        if (salary < 0) {
            System.out.println("Salary shouldn't be negative !");
            return;
        }
        if (!empls.containsKey(id)) {
            Employee empl = new Employee(id, name, age, department, salary);
            empls.put(id, empl);
            System.out.println("New Employee Added......");
        } else {
            System.out.println("Employee Already Exists !");
        }
    }

    public void viewEmployees() {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("| ID       | Name               | Age    | Department         | Salary      |");
        System.out.println("--------------------------------------------------------------------------------");
        if (empls.isEmpty()) {
            System.out.println("No Employees Found !");
        } else {
            for (Employee emp : empls.values()) {
                System.out.println(emp);
            }
        }
        System.out.println("--------------------------------------------------------------------------------");
    }

    public void searchEmployee(String id) {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("| ID       | Name               | Age    | Department         | Salary      |");
        System.out.println("--------------------------------------------------------------------------------");

        if (empls.containsKey(id)) {
            System.out.println(empls.get(id));
        } else {
            System.out.println("Employee Not Found!");
        }
        System.out.println("--------------------------------------------------------------------------------");
    }

    public void updateEmployeeId(String currId, String newId) {
        System.out.println("--------------------------------------------------------------------------------");
        if (empls.containsKey(currId)) {
            if (empls.containsKey(newId)) {
                System.out.println("Employee already exists with the ID! Use another ID.");
                return;
            }
            Employee emp = empls.get(currId);
            emp.setId(newId);
            empls.remove(currId);
            empls.put(newId, emp);
            System.out.println("Employee ID Updated Successfully.......");
        } else {
            System.out.println("Employee Not Found!");
            System.out.println("Please Enter Valid Details!");
        }
        System.out.println("--------------------------------------------------------------------------------");
    }

    public void updateEmployeeName(String id, String newName) {
        System.out.println("--------------------------------------------------------------------------------");
        if (empls.containsKey(id)) {
            if (newName.isBlank()) {
                System.out.println("Name cannot be empty!");
                return;
            }
            empls.get(id).setName(newName);
            System.out.println("Employee Name Updated Successfully......");
        } else {
            System.out.println("Employee Not Found!");
            System.out.println("Please Enter Valid Details!");
        }
        System.out.println("--------------------------------------------------------------------------------");
    }

    public void updateEmployeeAge(String id, String newAge) {
        System.out.println("--------------------------------------------------------------------------------");
        if (empls.containsKey(id)) {
            if (newAge.isBlank()) {
                System.out.println("Age cannot be empty!");
                return;
            }
            empls.get(id).setAge(newAge);
            System.out.println("Employee Age Updated Successfully......");
        } else {
            System.out.println("Employee Not Found!");
            System.out.println("Please Enter Valid Details!");
        }
        System.out.println("--------------------------------------------------------------------------------");
    }

    public void updateEmployeeDepartment(String id, String newDepartment) {
        System.out.println("--------------------------------------------------------------------------------");
        if (empls.containsKey(id)) {
            if (newDepartment.isBlank()) {
                System.out.println("Department cannot be empty!");
                return;
            }
            empls.get(id).setDepartment(newDepartment);
            System.out.println("Employee Department Updated Successfully.....");
        } else {
            System.out.println("Employee Not Found!");
            System.out.println("Please Enter Valid Details!");
        }
        System.out.println("--------------------------------------------------------------------------------");
    }

    public void updateEmployeeSalary(String id, double newSalary) {
        System.out.println("--------------------------------------------------------------------------------");
        if (empls.containsKey(id)) {
            if (newSalary < 0) {
                System.out.println("Salary shouldn't be negative!");
                return;
            }
            empls.get(id).setSalary(newSalary);
            System.out.println("Employee Salary Updated Successfully......");
        } else {
            System.out.println("Employee Not Found!");
            System.out.println("Please Enter Valid Details!");
        }
        System.out.println("--------------------------------------------------------------------------------");
    }

    public void deleteEmployee(String id) {
        System.out.println("--------------------------------------------------------------------------------");
        if (empls.containsKey(id)) {
            empls.remove(id);
            System.out.println("Employee with the ID " + id + " has been Deleted......");
        } else {
            System.out.println("Employee with the ID " + id + " doesn't Exist!");
        }
        System.out.println("--------------------------------------------------------------------------------");
    }

    public void totalEmployees() {
        System.out.println("--------------------------------------------------------------------------------");
        if (!empls.isEmpty()) {
            System.out.println("Total Employees : " + empls.size());
        } else {
            System.out.println("No Employees Found!");
        }
        System.out.println("--------------------------------------------------------------------------------");
    }

    public void highestPaidEmployee() {
        System.out.println("--------------------------------------------------------------------------------");
        if (empls.isEmpty()) {
            System.out.println("No Employees Found!");
            System.out.println("--------------------------------------------------------------------------------");
            return;
        }

        Employee highest = null;

        for (Employee emp : empls.values()) {
            if (highest == null || emp.getSalary() > highest.getSalary()) {
                highest = emp;
            }
        }

        System.out.println("Highest Paid Employee");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("| ID       | Name               | Age    | Department         | Salary      |");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(highest);
        System.out.println("--------------------------------------------------------------------------------");
    }

    public void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Employee emp : empls.values()) {
                writer.write(emp.getId() + "," +
                        emp.getName() + "," +
                        emp.getAge() + "," +
                        emp.getDepartment() + "," +
                        emp.getSalary());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving employee data!");
        }
    }

    public void loadFromFile() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");

                if (data.length == 5) {
                    String id = data[0];
                    String name = data[1];
                    String age = data[2];
                    String department = data[3];
                    double salary = Double.parseDouble(data[4]);

                    Employee emp = new Employee(id, name, age, department, salary);
                    empls.put(id, emp);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading employee data!");
        }
    }
}
