package hotel.nexus.main;

import hotel.nexus.exceptions.ReservationNotFoundException;
import hotel.nexus.model.Guest;
import hotel.nexus.model.Reservation;
import hotel.nexus.model.Room;
import hotel.nexus.model.User;
import hotel.nexus.service.*;

import javax.swing.*;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class Main {

    private static GuestService guestService = new GuestService();
    private static RoomService roomService = new RoomService();
    private static ReservationService reservationService = new ReservationService();
    //private static PaymentService paymentService = new PaymentService();

    private static UserService userService = new UserService();

    public static void main(String[] args) throws SQLException, ReservationNotFoundException {

        while (true) {

            String option = JOptionPane.showInputDialog(
                    """
                    === HOTEL NEXUS ===
                    
                    1 Staff Login
                    2 Create Staff
                    3 Exit
                    """
            );

            if(option == null) return;

            switch (option) {

                case "1":
                    login();
                    break;

                case "2":
                    createStaff();
                    break;

                case "3":
                    JOptionPane.showMessageDialog(null,"Goodbye!");
                    System.exit(0);
                    break;
                default:
                    JOptionPane.showMessageDialog(null,"Invalid option");
            }
        }
    }

    private static void login() throws SQLException, ReservationNotFoundException {

        String username = JOptionPane.showInputDialog("Username:");
        String password = JOptionPane.showInputDialog("Password:");

        User user = userService.login(username,password);

        if(user == null){
            JOptionPane.showMessageDialog(null,"Invalid credentials");
            return;
        }

        JOptionPane.showMessageDialog(null,
                "Welcome " + user.getUsername());

        staffMenu(user);
    }

    private static void createStaff() throws SQLException {

        String username = JOptionPane.showInputDialog("Enter username:");
        String password = JOptionPane.showInputDialog("Enter password:");

        String role = JOptionPane.showInputDialog(
                """
                Select role:
                ADMIN
                RECEPTIONIST
                """
        );

        userService.createUser(username,password,role);

        JOptionPane.showMessageDialog(null,"Staff created successfully!");
    }

    private static void staffMenu(User user) throws SQLException, ReservationNotFoundException {

        while(true){

            String option = JOptionPane.showInputDialog(
                    """
                    === STAFF MENU ===
                    
                    1 Register Guest
                    2 View Available Rooms
                    3 Create Reservation
                    4 Check In Guest
                    5 Check Out Guest
                    6 View Reservations
                    7 Cancel Reservation
                    8 View Guests
                    9 Logout
                    """
            );

            if(option == null) return;

            switch(option){

                case "1":
                    registerGuest();
                    break;

                case "2":
                    viewAvailableRooms();
                    break;

                case "3":
                    createReservation();
                    break;

                case "4":
                    checkIn();
                    break;

                case "5":
                    checkOut();
                    break;

                case "6":
                    viewReservations();
                    break;

                case "7":
                    cancelReservation();
                    break;

                case "8":
                    viewGuests();
                    break;

                case "9":
                    System.out.println("Logging out!...");
                    return;

                default:
                    JOptionPane.showMessageDialog(null,"Invalid option");
            }
        }
    }

    private static void registerGuest() throws SQLException {

        String name = JOptionPane.showInputDialog("Name:");
        String surname = JOptionPane.showInputDialog("Surname:");
        String id = JOptionPane.showInputDialog("National ID:");
        String phone = JOptionPane.showInputDialog("Phone:");
        String email = JOptionPane.showInputDialog("Email:");

        guestService.registerGuest(name,surname,id,phone,email);

        JOptionPane.showMessageDialog(null,"Guest registered!");
    }

    private static void viewGuests() throws SQLException {

        List<Guest> guests = guestService.getAllGuests();

        StringBuilder result = new StringBuilder();

        for(Guest g : guests){
            result.append(g.getId())
                    .append(" - ")
                    .append(g.getName())
                    .append(" ")
                    .append(g.getSurname())
                    .append("\n");
        }

        JOptionPane.showMessageDialog(null,result.toString());
    }

    private static void viewReservations() throws SQLException {

        List<Reservation> reservations =
                reservationService.getAllReservations();

        StringBuilder result = new StringBuilder();

        for(Reservation r : reservations){

            result.append("Reservation ")
                    .append(r.getId())
                    .append(" | Guest ")
                    .append(r.getGuestId())
                    .append(" | Room ")
                    .append(r.getRoomId())
                    .append(" | Status ")
                    .append(r.getStatus())
                    .append("\n");
        }

        JOptionPane.showMessageDialog(null,result.toString());
    }

    private static void createReservation() throws SQLException {

        int guestId = Integer.parseInt(
                JOptionPane.showInputDialog("Guest ID:")
        );

        int roomId = Integer.parseInt(
                JOptionPane.showInputDialog("Room ID:")
        );

        String checkIn = JOptionPane.showInputDialog("Check-in date (YYYY-MM-DD)");
        String checkOut = JOptionPane.showInputDialog("Check-out date (YYYY-MM-DD)");

        reservationService.createReservation(
                guestId,
                roomId,
                java.time.LocalDate.parse(checkIn),
                java.time.LocalDate.parse(checkOut)
        );

        JOptionPane.showMessageDialog(null,"Reservation created!");
    }

    private static void checkIn() throws SQLException, ReservationNotFoundException {

        int reservationId = Integer.parseInt(
                JOptionPane.showInputDialog("Reservation ID:")
        );

        reservationService.checkIn(reservationId);

        JOptionPane.showMessageDialog(null,"Guest checked in!");
    }

    private static void checkOut() throws SQLException {

        int reservationId = Integer.parseInt(
                JOptionPane.showInputDialog("Reservation ID:")
        );

        double total = reservationService.checkOut(reservationId);

        JOptionPane.showMessageDialog(null,
                "Checkout complete\nTotal payment: R" + total);
    }

    private static void cancelReservation() throws SQLException, ReservationNotFoundException {

        int reservationId = Integer.parseInt(
                JOptionPane.showInputDialog("Reservation ID:")
        );

        reservationService.cancelReservation(reservationId);

        JOptionPane.showMessageDialog(null,"Reservation cancelled");
    }

    private static void viewAvailableRooms() throws SQLException {

        String checkIn = JOptionPane.showInputDialog("Check-in date (YYYY-MM-DD)");
        String checkOut = JOptionPane.showInputDialog("Check-out date (YYYY-MM-DD)");

        List<Room> rooms = roomService.searchAvailableRooms(
                LocalDate.parse(checkIn),
                LocalDate.parse(checkOut)
        );

        StringBuilder result = new StringBuilder();

        for(Room r : rooms){
            result.append("Room ")
                    .append(r.getRoomNumber())
                    .append("\n");
        }

        JOptionPane.showMessageDialog(null,result.toString());
    }
}
