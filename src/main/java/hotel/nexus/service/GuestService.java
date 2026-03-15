package hotel.nexus.service;

import hotel.nexus.dao.GuestDAO;
import hotel.nexus.dao.GuestSQLImpl;
import hotel.nexus.model.Guest;

import java.sql.SQLException;
import java.util.List;

public class GuestService {

    private GuestDAO guestDAO = new GuestSQLImpl();

    public void registerGuest(String name,
                              String surname,
                              String nationalId,
                              String phone,
                              String email) throws SQLException {

        Guest guest = new Guest(name, surname, nationalId, phone, email);

        guestDAO.saveGuest(guest);
    }

    public Guest findGuest (int id) throws SQLException {return guestDAO.findGuestById(id);}

    public List <Guest> getAllGuests () throws SQLException { return guestDAO.getAllGuests();}
}
