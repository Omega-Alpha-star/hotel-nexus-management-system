package hotel.nexus.model;

import java.time.LocalDate;

public class Reservation {

    private int id;
    private int guestId;
    private int roomId;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private String status;

    public Reservation() {}

    public Reservation(int id, int guestId, int roomId, LocalDate checkIn, LocalDate checkOut, String status) {
        this.id = id;
        this.guestId = guestId;
        this.roomId = roomId;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.status = status;
    }

    public int getId() {return id;}
    public int getGuestId() {return guestId;}
    public int getRoomId() {return roomId;}
    public LocalDate getCheckIn() {return checkIn;}
    public LocalDate getCheckOut() {return checkOut;}
    public String getStatus() {return status;}

    public void setId(int id) {this.id = id;}
    public void setGuestId(int guestId) {this.guestId = guestId;}
    public void setRoomId(int roomId) {this.roomId = roomId;}
    public void setCheckIn(LocalDate checkIn) {this.checkIn = checkIn;}
    public void setCheckOut(LocalDate checkOut) {this.checkOut = checkOut;}
    public void setStatus(String status) {this.status = status;}
}
