package service;

import model.ParkingTicket;
import strategy.payment.PaymentStrategy;

public class PaymentService {
    private final PaymentStrategy strategy;

    public PaymentService(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public boolean pay(ParkingTicket ticket, double fee) {
        boolean success = strategy.pay(fee, ticket);
        if (!success) {
            System.out.println("Payment failed for ticket: " + ticket.getTicketId());
        }
        return success;
    }
}

