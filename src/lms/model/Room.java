package lms.model;

import java.io.Serializable;

public class Room implements Serializable {
    private String roomId;
    private String roomNumber;
    private Building building;

    public Room(String roomId, String roomNumber, Building building) {
        this.roomId = roomId;
        this.roomNumber = roomNumber;
        this.building = building;
    }

    public String getRoomId() { return roomId; }
    public void setRoomId(String roomId) { this.roomId = roomId; }

    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }

    public Building getBuilding() { return building; }
    public void setBuilding(Building building) { this.building = building; }

    @Override
    public String toString() {
        return roomNumber + " (" + building.getName() + ")";
    }
}
