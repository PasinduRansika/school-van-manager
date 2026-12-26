package lk.pasindu.van.service;

import lk.pasindu.van.model.Child;
import lk.pasindu.van.model.Route;
import lk.pasindu.van.model.UnpaidEntry;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class UnpaidReportService {
    private final PaymentLedger paymentLedger;
    private final int overdueAfterDays;

    public UnpaidReportService(PaymentLedger paymentLedger, int overdueAfterDays) {
        validatePaymentLedger(paymentLedger);
        validateOverdueAfterDays(overdueAfterDays);

        this.paymentLedger = paymentLedger;
        this.overdueAfterDays = overdueAfterDays;
    }

    public List<UnpaidEntry> unpaidFor(YearMonth month, LocalDate today, List<Route> routes) {
        validateMonth(month);
        validateDate(today);
        validateRoutes(routes);

        LocalDate dueDate = month.atDay(1);
        int daysSinceDue = Math.toIntExact(ChronoUnit.DAYS.between(dueDate, today));
        int daysOverdue = Math.max(0, daysSinceDue - overdueAfterDays);

        List<UnpaidEntry> unpaidList = new ArrayList<>();
        for (Route route : routes) {
            for (Child child : route.getChildren()) {
                int paid = paymentLedger.balanceFor(child.getId(), month);
                if (paid < child.getMonthlyFeeRs()) {
                    unpaidList.add(new UnpaidEntry(
                            child.getId(), child.getName(), route.getName(), daysOverdue));
                }
            }
        }

        return unpaidList.stream()
                .sorted(Comparator.comparing(UnpaidEntry::routeName, String.CASE_INSENSITIVE_ORDER)
                        .thenComparing(UnpaidEntry::childName, String.CASE_INSENSITIVE_ORDER))
                .toList();
    }

    private static void validatePaymentLedger(PaymentLedger paymentLedger) {
        if (paymentLedger == null) {
            throw new IllegalArgumentException("Payment ledger cannot be null");
        }
    }

    private static void validateOverdueAfterDays(int overdueAfterDays) {
        if (overdueAfterDays < 0) {
            throw new IllegalArgumentException("Number of days cannot be negative");
        }
    }

    private static void validateRoutes(List<Route> routes) {
        if (routes == null) {
            throw new IllegalArgumentException("Route list cannot be null");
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
    }
}