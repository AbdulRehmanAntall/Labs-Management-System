package lms.model;

import java.io.Serializable;

public class Instructor implements Serializable {
    private String instructorId;
    private String name;

    public Instructor(String instructorId, String name) {
        this.instructorId = instructorId;
        this.name = name;
    }

    public String getInstructorId() { return instructorId; }
    public void setInstructorId(String instructorId) { this.instructorId = instructorId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    @Override
    public String toString() {
        return instructorId + " - " + name;
    }
}
