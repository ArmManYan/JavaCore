package homework.employee;

import homework.Department;
import homework.EmployeeStatus;

import java.util.Objects;

public class Employee {
    private String name;
    private String surname;
    private String employeeID;
    private double salary;
    private Company company;
    private String position;
    private EmployeeStatus status = EmployeeStatus.ACTIVE;
    private Department department;

    public Employee() {
    }

    public Employee(String name, String surname, String employeeID,
                    double salary, Company company, String position, Department department) {
        this.name = name;
        this.surname = surname;
        this.employeeID = employeeID;
        setSalary(salary);
        this.company = company;
        this.position = position;
        this.department = department;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public void setEmployeeID(String employeeID) {
        this.employeeID = employeeID;
    }


    private static final double MAX_SALARY = 10000000; // Bonus-2
    public void setSalary(double salary) throws Exceptions.InvalidSalaryException {
        if (salary <= 0) {
            throw new Exceptions.InvalidSalaryException("Salary must be greater than 0");
        }
        if (salary > MAX_SALARY) {
            throw new Exceptions.InvalidSalaryException(
                    "Salary cannot exceed " + (long) MAX_SALARY + ".");
        }
        this.salary = salary;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void setStatus(EmployeeStatus status) throws Exceptions.EmployeeAlreadyFiredException { // Bonus-1
        if (this.status == EmployeeStatus.FIRED && status == EmployeeStatus.FIRED) {
            throw new Exceptions.EmployeeAlreadyFiredException(
                    "Employee " + employeeID + " is already fired.");
        }
        this.status = status;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public String getEmployeeID() {
        return employeeID;
    }

    public double getSalary() {
        return salary;
    }

    public Company getCompany() {
        return company;
    }

    public String getPosition() {
        return position;
    }

    public EmployeeStatus getStatus() {
        return status;
    }

    public Department getDepartment() {
        return department;
    }


    @Override
    public String toString() {
        String salaryText = (salary == (long) salary) ? String.valueOf((long) salary) : String.valueOf(salary);
        return "Employee ID: " + employeeID + "\n" +
                "Name: " + name + " " + surname + "\n" +
                "Salary: " + salaryText + "\n" +
                "Position: " + position + "\n" +
                "Company: " + (company == null ? "none" : company.getName()) + "\n" +
                "Status: " + (status == null ? "none" : status) + "\n" +
                "Department: " + (department == null ? "none" : department);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return Objects.equals(employeeID, employee.employeeID);
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeID);
    }

}

