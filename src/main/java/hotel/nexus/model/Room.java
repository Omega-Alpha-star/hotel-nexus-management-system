package hotel.nexus.model;

public class Room {

    private int id;
    private int roomNumber;
    private int typeId;
    private String status;

    public Room() {}

    public Room(int id, int roomNumber, int typeId, String status) {
        this.id = id;
        this.roomNumber = roomNumber;
        this.typeId = typeId;
        this.status = status;
    }

    public int getId() {return id;}
    public int getRoomNumber() {return roomNumber;}
    public int getTypeId() {return typeId;}
    public String getStatus() {return status;}

    public void setId(int id) {this.id = id;}
    public void setRoomNumber(int roomNumber) {this.roomNumber = roomNumber;}
    public void setTypeId(int typeId) {this.typeId = typeId;}
    public void setStatus(String status) {this.status = status;}
}