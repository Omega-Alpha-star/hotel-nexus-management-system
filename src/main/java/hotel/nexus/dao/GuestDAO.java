package hotel.nexus.dao;

import hotel.nexus.model.Guest;

import java.sql.SQLException;
import java.util.List;

public interface GuestDAO {

    void saveGuest (Guest guest) throws SQLException;

    Guest findGuestById (int id) throws SQLException;

    List <Guest> getAllGuests () throws SQLException;

}
