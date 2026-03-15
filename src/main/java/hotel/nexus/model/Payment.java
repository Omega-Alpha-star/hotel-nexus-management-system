package hotel.nexus.model;

import java.time.LocalDate;

public class Payment {

    private int id;
    private int reservationId;
    private double amount;
    private LocalDate paymentDate;

    public Payment() {}

    public Payment(int id, int reservationId, double amount, LocalDate paymentDate) {
        this.id = id;
        this.reservationId = reservationId;
        this.amount = amount;
        this.paymentDate = paymentDate;
    }

    public int getId() {return id;}
    public int getReservationId() {return reservationId;}
    public double getAmount() {return amount;}
    public LocalDate getPaymentDate() {return paymentDate;}

    public void setId(int id) {this.id = id;}
    public void setReservationId(int reservationId) {this.reservationId = reservationId;}
    public void setAmount(double amount) {this.amount = amount;}
    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }
}
