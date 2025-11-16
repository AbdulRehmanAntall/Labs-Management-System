package lms.model;

import java.io.Serializable;

public class Building implements Serializable {
    private String buildingId;
    private String name;
    private String attendantName;

    public Building(String buildingId, String name, String attendantName) {
        this.buildingId = buildingId;
        this.name = name;
        this.attendantName = attendantName;
    }

    public String getBuildingId() { return buildingId; }
    public void setBuildingId(String buildingId) { this.buildingId = buildingId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAttendantName() { return attendantName; }
    public void setAttendantName(String attendantName) { this.attendantName = attendantName; }

    @Override
    public String toString() {
        return name + " (Attendant: " + attendantName + ")";
    }
}
