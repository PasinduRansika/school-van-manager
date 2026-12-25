package lk.pasindu.van.service;

import lk.pasindu.van.exception.DuplicateReceiptFoundException;
import lk.pasindu.van.model.Payment;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PaymentLedger {
    private final Map<Integer, List<Payment>> paymentsByChild = new HashMap<>();
    private final Map<String, Payment> paymentsByReceipt = new HashMap<>();

    public void addPayment(Payment payment) {
        if (payment == null) {
            throw new IllegalArgumentException("Payment cannot be null");
        }

        if (paymentsByReceipt.containsKey(payment.receiptNumber())) {
            throw new DuplicateReceiptFoundException(
                    "Receipt " + payment.receiptNumber() + " already exists");
        }

        if (payment.isCorrection()) {
            Payment original = paymentsByReceipt.get(payment.correctsReceipt());
            if (original == null) {
                throw new IllegalArgumentException(
                        "Receipt " + payment.correctsReceipt() + " does not exist, so it cannot be corrected");
            }
            if (original.childId() != payment.childId()) {
                throw new IllegalArgumentException(
                        "Receipt " + payment.correctsReceipt() + " belongs to another child");
            }
        }

        List<Payment> cards = paymentsByChild.get(payment.childId());
        if (cards == null) {
            cards = new ArrayList<>();
            paymentsByChild.put(payment.childId(), cards);
        }
        cards.add(payment);
        paymentsByReceipt.put(payment.receiptNumber(), payment);
    }

    public List<Payment> historyFor(int childId) {
        List<Payment> cards = paymentsByChild.get(childId);
        if (cards == null) {
            return List.of();
        }
        return cards.stream()
                .sorted(Comparator.comparing(Payment::date))
                .toList();
    }
}