package hotel.nexus.service;

import hotel.nexus.dao.*;
import hotel.nexus.exceptions.ReservationNotFoundException;
import hotel.nexus.model.Reservation;
import hotel.nexus.model.Room;
import hotel.nexus.model.RoomType;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class ReservationService {

    private ReservationDAO reservationDAO = new ReservationSQLImpl();
    private RoomDAO roomDAO = new RoomSQLImpl();
    private RoomTypeDAO roomTypeDAO = new RoomTypeSQLImpl();
    //private PaymentDAO paymentDAO = new PaymentSQLImpl();
    private PaymentService paymentService = new PaymentService();

    public void createReservation(int guestId,
                                  int roomId,
                                  LocalDate checkIn,
                                  LocalDate checkOut) throws SQLException {

        Reservation reservation = new Reservation();

        reservation.setGuestId(guestId);
        reservation.setRoomId(roomId);
        reservation.setCheckIn(checkIn);
        reservation.setCheckOut(checkOut);
        reservation.setStatus("RESERVED");

        reservationDAO.saveReservation(reservation);
    }

    public List<Reservation> getAllReservations() throws SQLException {

        return reservationDAO.getAllReservations();
    }

    public void checkIn(int reservationId) throws SQLException, ReservationNotFoundException {

        Reservation reservation = reservationDAO.findReservationById(reservationId);

        if(reservation == null){
            throw new ReservationNotFoundException("Reservation not found");
        }

        reservationDAO.updateReservationStatus(reservationId,"CHECKED_IN");

        roomDAO.updateRoomStatus(reservation.getRoomId(),"OCCUPIED");
    }

    public void cancelReservation(int reservationId) throws SQLException, ReservationNotFoundException {

        Reservation reservation = reservationDAO.findReservationById(reservationId);

        if(reservation == null){
            throw new ReservationNotFoundException("Reservation not found");
        }

        reservationDAO.updateReservationStatus(reservationId,"CANCELLED");

        roomDAO.updateRoomStatus(reservation.getRoomId(),"AVAILABLE");
    }

    public double checkOut(int reservationId) throws SQLException {

        Reservation reservation = reservationDAO.findReservationById(reservationId);

        if(reservation == null){
            throw new RuntimeException("Reservation not found");
        }

        if(!reservation.getStatus().equals("CHECKED_IN")){
            throw new RuntimeException("Only checked-in guests can check out");
        }

        Room room = roomDAO.findRoomById(reservation.getRoomId());
        RoomType type = roomTypeDAO.findRoomTypeById(room.getTypeId());

        long nights = java.time.temporal.ChronoUnit.DAYS.between(
                reservation.getCheckIn(),
                reservation.getCheckOut()
        );

        double total = nights * type.getPrice();

        paymentService.processPayment(reservationId, total);

        reservationDAO.updateReservationStatus(reservationId,"CHECKED_OUT");

        roomDAO.updateRoomStatus(room.getId(),"AVAILABLE");

        return total;
    }

    public boolean isRoomAvailable(int roomId,
                                   LocalDate newCheckIn,
                                   LocalDate newCheckOut) throws SQLException {

        List<Reservation> reservations = reservationDAO.findReservationsByRoom(roomId);

        for (Reservation r : reservations) {

            if (!r.getStatus().equals("CANCELLED")) {

                if (r.getCheckIn().isBefore(newCheckOut) &&
                        r.getCheckOut().isAfter(newCheckIn)) {

                    return false;
                }
            }
        }

        return true;
    }
}