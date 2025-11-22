package lms.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Building implements Serializable {
    private String buildingId;
    private String name;
    private String attendantName;
    private List<Room> rooms;  // list of rooms in this building

    public Building(String buildingId, String name, String attendantName) {
        this.buildingId = buildingId;
        this.name = name;
        this.attendantName = attendantName;
        this.rooms = new ArrayList<>();  // initialize empty list
    }

    public String getBuildingId() { return buildingId; }
    public void setBuildingId(String buildingId) { this.buildingId = buildingId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAttendantName() { return attendantName; }
    public void setAttendantName(String attendantName) { this.attendantName = attendantName; }

    public List<Room> getRooms() { return rooms; }
    public void setRooms(List<Room> rooms) { this.rooms = rooms; }

    // Optional: add a convenience method to add a single room
    public void addRoom(Room room) {
        this.rooms.add(room);
    }

    @Override
    public String toString() {
        return "id: " + buildingId + "  Name: " + name + " (Attendant: " + attendantName + ", Rooms: " + rooms.size() + ")\n" ;
    }
}
