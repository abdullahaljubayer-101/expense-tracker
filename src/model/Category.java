package model;

public enum Category {
    TRANSPORTATION("Transportation"),
    SHOPPING("Shopping"),
    MEAL("Meal"),
    UTILITY("Utility"),
    OTHER("Other");

    private final String label;

    Category(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
