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
}
