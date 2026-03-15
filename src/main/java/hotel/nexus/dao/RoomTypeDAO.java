package hotel.nexus.dao;

import hotel.nexus.model.RoomType;

import java.sql.SQLException;
import java.util.List;

public interface RoomTypeDAO {

    List <RoomType> getAllRoomTypes () throws SQLException;

    RoomType findRoomTypeById (int id) throws SQLException;
}
