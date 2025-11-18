package lms.model;
import java.io.Serializable;

public class Attendant implements Serializable {
    private String id;
    private String name;
    private Building building;

    public Attendant(String id, String name, Building building) {
        this.id = id;
        this.name = name;
        this.building = building;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Building getBuilding() {
        return building;
    }

    public void setBuilding(Building building) {
        this.building = building;
    }

    @Override
    public String toString() {
        return name + " (" + id + ") - " + (building != null ? building.getName() : "No Building");
    }
}
