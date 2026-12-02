package homework.employee;

import homework.Department;
import homework.EmployeeStatus;

import java.util.Scanner;

public class EmployeeDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EmployeeStorage employeeStorage = new EmployeeStorage();
        CompanyStorage companyStorage = new CompanyStorage();
        boolean run = true;

        while (run) {
            System.out.println();
            System.out.println("========== EMPLOYEE MANAGEMENT ==========");
            System.out.println();
            System.out.println("0 - EXIT");
            System.out.println();
            System.out.println("1 - ADD EMPLOYEE");
            System.out.println("2 - PRINT ALL EMPLOYEES");
            System.out.println("3 - SEARCH EMPLOYEE BY ID");
            System.out.println("4 - SEARCH EMPLOYEES BY COMPANY NAME");
            System.out.println();
            System.out.println("5 - ADD COMPANY");
            System.out.println("6 - PRINT ALL COMPANIES");
            System.out.println("7 - SEARCH COMPANY BY ID");
            System.out.println("8 - PRINT EMPLOYEES BY COMPANY ID");
            System.out.println("9 - CHANGE EMPLOYEE COMPANY");
            System.out.println("10 - PRINT EMPLOYEE COMPANY");
            System.out.println();
            System.out.println("11 - PRINT EMPLOYEES BY DEPARTMENT");
            System.out.println("12 - CHANGE EMPLOYEE STATUS");
            System.out.println("13 - SEARCH EMPLOYEES BY STATUS");
            System.out.println("14 - SEARCH EMPLOYEES BY DEPARTMENT");
            System.out.println("15 - CHANGE EMPLOYEE SALARY");
            System.out.println("16 - PRINT AVAILABLE STATUSES");
            System.out.println("17 - PRINT AVAILABLE DEPARTMENTS");
            System.out.println();
            System.out.println("=========================================");

            int command = Integer.parseInt(scanner.nextLine());

            switch (command) {
                case 0: {
                    run = false;
                    System.out.println("Program finished.");
                    break;
                }
                case 1: {
                    System.out.println("Enter employee name:");
                    String name = scanner.nextLine();

                    System.out.println("Enter employee surname:");
                    String surname = scanner.nextLine();

                    System.out.println("Enter employee ID:");
                    String id = scanner.nextLine();

                    System.out.println("Enter employee salary:");
                    double salary;
                    try {
                        salary = Double.parseDouble(scanner.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid salary format. Please enter a number.");
                        break;
                    }

                    System.out.println("Enter employee position:");
                    String position = scanner.nextLine();

                    System.out.println("Enter company ID:");
                    String companyId = scanner.nextLine();
                    Company company;

                    try {
                        company = companyStorage.getById(companyId);
                    } catch (Exceptions.CompanyNotFoundException e) {
                        System.out.println(e.getMessage());
                        System.out.println("Please add the company first.");
                        break;
                    }

                    Department department = readDepartment(scanner);

                    try {
                        employeeStorage.add(new Employee(name, surname, id, salary, company, position, department));
                        System.out.println("Employee successfully added!");
                    } catch (Exceptions.DuplicateEmployeeException | Exceptions.InvalidSalaryException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }
                case 2: {
                    employeeStorage.printAll();
                    break;
                }
                case 3: {
                    System.out.println("Enter employee ID:");
                    employeeStorage.searchById(scanner.nextLine());
                    break;
                }
                case 4: {
                    System.out.println("Enter company name:");
                    employeeStorage.searchByCompanyName(scanner.nextLine());
                    break;
                }
                case 5: {
                    System.out.println("Enter company ID:");
                    String companyId = scanner.nextLine();

                    System.out.println("Enter company name:");
                    String companyName = scanner.nextLine();

                    System.out.println("Enter industry:");
                    String industry = scanner.nextLine();

                    System.out.println("Enter country:");
                    String country = scanner.nextLine();

                    companyStorage.add(new Company(companyId, companyName, industry, country));
                    System.out.println("Company successfully added!");
                    break;
                }
                case 6: {
                    companyStorage.printAll();
                    break;
                }
                case 7: {
                    System.out.println("Enter company ID:");
                    companyStorage.printById(scanner.nextLine());
                    break;
                }
                case 8: {
                    System.out.println("Enter company ID:");
                    String companyId = scanner.nextLine();
                    try {
                        Company company = companyStorage.getById(companyId);
                        System.out.println("Company: " + company.getName());
                        System.out.println();
                        employeeStorage.printByCompanyId(companyId);
                    } catch (Exceptions.CompanyNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                }
                case 9: {
                    System.out.println("Enter employee ID:");
                    try {
                        Employee employee = employeeStorage.getById(scanner.nextLine());
                        System.out.println("Current company: "
                                + (employee.getCompany() == null ? "none" : employee.getCompany().getName()));

                        System.out.println("Enter new company ID:");
                        Company newCompany = companyStorage.getById(scanner.nextLine());

                        employee.setCompany(newCompany);
                        System.out.println("Employee company successfully changed!");
                        System.out.println();
                        System.out.println("New company: " + newCompany.getName());
                    } catch (Exceptions.EmployeeNotFoundException | Exceptions.CompanyNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }
                case 10: {
                    System.out.println("Enter employee ID:");
                    try {
                        Employee employee = employeeStorage.getById(scanner.nextLine());
                        System.out.println("Employee: " + employee.getName() + " " + employee.getSurname());
                        System.out.println();
                        if (employee.getCompany() == null) {
                            System.out.println("This employee has no company.");
                        } else {
                            System.out.println("Company information:");
                            System.out.println(employee.getCompany());
                        }
                    } catch (Exceptions.EmployeeNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }

                case 11: {
                    System.out.println("Enter department:");
                    Department department = readDepartment(scanner);
                    employeeStorage.printByDepartment(department);
                    break;
                }
                case 12: {
                    System.out.println("Enter employee ID:");
                    try {
                        Employee employee = employeeStorage.getById(scanner.nextLine());
                        System.out.println("Current status: " + employee.getStatus());

                        EmployeeStatus newStatus = readStatus(scanner);
                        employee.setStatus(newStatus);
                        System.out.println("Employee status successfully updated.");
                    } catch (Exceptions.EmployeeNotFoundException | Exceptions.EmployeeAlreadyFiredException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                }
                case 13: {
                    System.out.println("Enter status:");
                    EmployeeStatus status = readStatus(scanner);
                    employeeStorage.searchByStatus(status);
                    break;
                }
                case 15: {
                    employeeStorage.changeEmployeeSalary(scanner);
                    break;
                }
                case 16: {
                    System.out.println("Available statuses:");
                    System.out.println();
                    for (EmployeeStatus status : EmployeeStatus.values()) {
                        System.out.println(status);
                    }
                    break;
                }
                case 17: {
                    System.out.println("Available departments:");
                    System.out.println();
                    for (Department department : Department.values()) {
                        System.out.println(department);
                    }
                    break;
                }
                default:
                    System.out.println("Wrong command, try again.");
            }
        }
    }

    private static Department readDepartment(Scanner scanner) {
        while (true) {
            System.out.println("Department (ENGINEERING, HR, SALES, MARKETING, FINANCE, SUPPORT):");
            String input = scanner.nextLine();
            try {
                return Department.valueOf(input.trim().toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid department: " + input + ". Please try again.");
            }
        }
    }

    private static EmployeeStatus readStatus(Scanner scanner) {
        while (true) {
            System.out.println("Enter new status (use option 16 to see the list):");
            String input = scanner.nextLine();
            try {
                return EmployeeStatus.valueOf(input.trim().toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid status: " + input + ". Please try again.");
            }
        }
    }
}
        

