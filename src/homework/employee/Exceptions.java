package homework.employee;

public class Exceptions {

    public static class EmployeeNotFoundException extends Exception {
        public EmployeeNotFoundException(String message) {
            super(message);
        }
    }

    public static class CompanyNotFoundException extends Exception {
        public CompanyNotFoundException(String message) {
            super(message);
        }
    }

    public static class DuplicateEmployeeException extends Exception {
        public DuplicateEmployeeException(String message) {
            super(message);
        }
    }
    public static class InvalidSalaryException extends RuntimeException {
        public InvalidSalaryException(String message) {
            super(message);
        }
    }

    public static class EmployeeAlreadyFiredException extends Exception {
        public EmployeeAlreadyFiredException(String message) {
            super(message);
        }
    }
}