package lk.pasindu.van.model;

public record UnpaidEntry(int childId, String childName, String routeName, int daysOverdue) {
    public UnpaidEntry {
        validateChildId(childId);
        validateText("Child name",childName);
        validateText("Route name",routeName);
        validateODaysOverdue(daysOverdue);
    }

    private static void validateChildId(int childId) {
        if (childId <= 0) {
            throw new IllegalArgumentException("Child id must be greater than 0");
        }
    }

    private static void validateText(String label, String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(label + " cannot be empty");
        }
    }

    private static void validateODaysOverdue(int overdue) {
        if (overdue < 0) {
            throw new IllegalArgumentException("Days overdue cannot be negative");
        }
    }
}
