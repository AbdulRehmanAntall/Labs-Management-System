package lms.model;
import java.io.Serializable;

/**
 * model class representing a building attendant or maintenance staff.
 * attendants are assigned to a specific building within the system.
 */
public class Attendant implements Serializable {
    //a unique identifier for the attendant (e.g., employee ID)
    private String id;
    //the full name of the attendant
    private String name;
    //the building the attendant is primarily responsible for
    private Building building;

    /**
     * constructor to create a new Attendant object.
     *
     * @param id the unique ID of the attendant.
     * @param name the name of the attendant.
     * @param building the building assigned to the attendant.
     */
    public Attendant(String id, String name, Building building) {
        this.id = id;
        this.name = name;
        this.building = building;
    }

    //--- Getter and Setter Methods ---

    /**
     * gets the attendant's unique ID.
     * @return the ID string.
     */
    public String getId() {
        return id;
    }

    /**
     * sets the attendant's unique ID.
     * @param id the new ID string.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * gets the attendant's name.
     * @return the name string.
     */
    public String getName() {
        return name;
    }

    /**
     * sets the attendant's name.
     * @param name the new name string.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * gets the Building object the attendant is assigned to.
     * @return the assigned Building object.
     */
    public Building getBuilding() {
        return building;
    }

    /**
     * sets the Building object the attendant is assigned to.
     * @param building the new assigned Building object.
     */
    public void setBuilding(Building building) {
        this.building = building;
    }

    /**
     * provides a user-friendly string representation of the Attendant.
     * it includes the name, ID, and the name of the assigned building (or 'No Building' if null).
     *
     * @return a formatted string.
     */
    @Override
    public String toString() {
        return name + " (" + id + ") - " + (building != null ? building.getName() : "No Building");
    }
}