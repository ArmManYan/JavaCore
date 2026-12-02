package homework;

public enum Department {
    ENGINEERING("Software Development"), // Bonus-3
    HR("Human Resources"),
    SALES("Sales Department"),
    MARKETING("Marketing Department"),
    FINANCE("Finance Department"),
    SUPPORT("Customer Support");

    private final String description;

    Department(String description) {
        this.description = description;
    }

    public String getDescriptionValues() {
        return description;
    }
}