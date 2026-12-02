package homework.employee;

import java.util.Scanner;
import homework.Department;
import homework.EmployeeStatus;

public class EmployeeStorage {
    private Employee[] employees = new Employee[5];
    private int size = 0;

    private void extend() {
        Employee[] tmp = new Employee[employees.length * 2];
        for (int i = 0; i < employees.length; i++) {
            tmp[i] = employees[i];
        }
        employees = tmp;
    }

    public void add(Employee employee) throws Exceptions.DuplicateEmployeeException {
        for (int i = 0; i < size; i++) {
            if (employees[i].getEmployeeID().equals(employee.getEmployeeID())) {
                throw new Exceptions.DuplicateEmployeeException("Employee with ID " + employee.getEmployeeID() + " already exists");
            }
        }
        if (size == employees.length) {
            extend();
        }
        employees[size++] = employee;
    }

    public Employee getById(String employeeId) throws Exceptions.EmployeeNotFoundException {
        for (int i = 0; i < size; i++) {
            if (employees[i].getEmployeeID().equals(employeeId)) {
                return employees[i];
            }
        }
        throw new Exceptions.EmployeeNotFoundException("Employee with ID " + employeeId + " not found");
    }

    public void printAll() {
        if (size == 0) {
            System.out.println("No employees yet.");
            return;
        }
        for (int i = 0; i < size; i++) {
            System.out.println(employees[i]);
            System.out.println();
        }
    }

    public void searchById(String employeeId) {
        try {
            Employee e = getById(employeeId);
            System.out.println("Employee found:");
            System.out.println(e.getName() + " " + e.getSurname());
            System.out.println("Position: " + e.getPosition());
            System.out.println("Company: " + (e.getCompany() == null ? "none" : e.getCompany().getName()));
        } catch (Exceptions.EmployeeNotFoundException ex) {
            System.out.println(ex.getMessage());
        }
    }

    public void searchByCompanyName(String companyName) {
        boolean found = false;
        System.out.println("Employees:");
        System.out.println();
        for (int i = 0; i < size; i++) {
            Company c = employees[i].getCompany();
            if (c != null && c.getName().equals(companyName)) {
                System.out.println(employees[i].getEmployeeID() + " - "
                        + employees[i].getName() + " " + employees[i].getSurname());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No employees found for company " + companyName);
        }
    }

    public void printByCompanyId(String companyId) {
        boolean found = false;
        System.out.println("Employees:");
        for (int i = 0; i < size; i++) {
            Company c = employees[i].getCompany();
            if (c != null && c.getCompanyId().equals(companyId)) {
                System.out.println(employees[i].getEmployeeID() + " - "
                        + employees[i].getName() + " " + employees[i].getSurname());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No employees in this company.");
        }
    }

    public void printByDepartment(Department department) {
        boolean found = false;
        System.out.println("Employees in " + department);
        for (int i = 0; i < size; i++) {
            if (employees[i].getDepartment() == department) {
                System.out.println(employees[i].getEmployeeID() + " "
                        + employees[i].getName() + " " + employees[i].getSurname());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No employees in " + department);
        }
    }

    public void searchByStatus(EmployeeStatus status) {
        int found = 0;
        System.out.println(status + " :employees");
        for (int i = 0; i < size; i++) {
            if (employees[i].getStatus().equals(status)) {
                System.out.println(employees[i].getEmployeeID() + " - "
                        + employees[i].getName() + " " + employees[i].getSurname());
                found++;
            }
        }
        if (found == 0) {
            System.out.println("No employees found with status " + status + ".");
        }
    }
    public void changeEmployeeSalary(Scanner scanner) {
        System.out.println("Enter employee ID:");
        try {
            Employee employee = getById(scanner.nextLine());

            double current = employee.getSalary();
            String currentText = (current == (long) current) ? String.valueOf((long) current) : String.valueOf(current);
            System.out.println("Current salary: " + currentText);

            System.out.println("Enter new salary:");
            double newSalary = Double.parseDouble(scanner.nextLine().trim());

            employee.setSalary(newSalary);
            System.out.println("Salary successfully updated.");
        } catch (Exceptions.EmployeeNotFoundException | Exceptions.InvalidSalaryException e) {
            System.out.println(e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Salary must be a number.");
        } finally {
            System.out.println("Operation finished"); // bonus 4
        }
    }
}