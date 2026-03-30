package employeemanagement;

public class Employee {
    private String id;
    private String name;
    private String age;
    private String department;
    private double salary;

    public Employee(String id, String name, String age, String department, double salary) {
        this.id =id;
        this.name=name;
        this.age=age;
        this.department=department;
        this.salary=salary;
    }

    public Employee() {

    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return String.format("| %-8s | %-18s | %-6s | %-18s | %-10.2f |",
                id, name, age, department, salary);
    }
}

