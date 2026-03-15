package hotel.nexus.dao;

import hotel.nexus.model.Room;

import java.sql.SQLException;
import java.util.List;

public interface RoomDAO {

    List <Room> getAllRooms () throws SQLException;

    List <Room> getAvailableRooms () throws SQLException;

    Room findRoomById (int id) throws SQLException;

    void updateRoomStatus (int roomId, String status) throws SQLException;
}
