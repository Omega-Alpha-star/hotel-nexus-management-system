package hotel.nexus.service;

import hotel.nexus.dao.RoomDAO;
import hotel.nexus.dao.RoomSQLImpl;
import hotel.nexus.model.Room;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class RoomService {

    private RoomDAO roomDAO = new RoomSQLImpl();
    private ReservationService reservationService = new ReservationService();

    public List<Room> searchAvailableRooms(LocalDate checkIn, LocalDate checkOut) throws SQLException {

        List<Room> allRooms = roomDAO.getAllRooms();
        List<Room> available = new ArrayList<>();

        for(Room room : allRooms){

            boolean free = reservationService
                    .isRoomAvailable(room.getId(),checkIn,checkOut);

            if(free && room.getStatus().equals("AVAILABLE")){
                available.add(room);
            }
        }

        return available;
    }
}
