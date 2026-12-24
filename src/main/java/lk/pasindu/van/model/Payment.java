package lk.pasindu.van.model;

import java.time.LocalDate;
import java.time.YearMonth;

public record Payment(
        String receiptNumber,
        int childId,
        YearMonth month,
        int amountRs,
        LocalDate date,
        String correctsReceipt) {

    public Payment {
        validateText("Receipt number", receiptNumber);
        validateChildId(childId);
        validateMonth(month);
        validateDate(date);
        validateAmount(amountRs, correctsReceipt);
    }

    public boolean isCorrection() {
        return correctsReceipt != null;
    }

    private static void validateText(String label, String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(label + " cannot be empty");
        }
    }

    private static void validateChildId(int childId) {
        if (childId <= 0) {
            throw new IllegalArgumentException("Child id must be greater than 0");
        }
    }

    private static void validateMonth(YearMonth month) {
        if (month == null) {
            throw new IllegalArgumentException("Month cannot be null");
        }
    }

    private static void validateDate(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("Date cannot be null");
        }
        if (date.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Payment date cannot be in the future");
        }
    }

    private static void validateAmount(int amountRs, String correctsReceipt) {
        if (amountRs == 0) {
            throw new IllegalArgumentException("Amount cannot be 0");
        }
        if (correctsReceipt == null) {
            if (amountRs < 0) {
                throw new IllegalArgumentException(
                        "A normal payment must be positive. Use a correction to reduce it");
            }
        } else {
            validateText("Corrected receipt number", correctsReceipt);
            if (amountRs > 0) {
                throw new IllegalArgumentException("A correction must be a negative amount");
            }
        }
    }
}