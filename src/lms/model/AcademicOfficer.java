package lms.model;

import java.io.Serializable;

public class AcademicOfficer implements Serializable {
    private String name;

    public AcademicOfficer(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    @Override
    public String toString() {
        return "AcademicOfficer{name='" + name + "'}";
    }
}
