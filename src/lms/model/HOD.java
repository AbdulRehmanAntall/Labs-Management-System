package lms.model;
import java.io.Serializable;

public class HOD implements Serializable {
    private String name;

    public HOD(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "HOD{name='" + name + "'}";
    }
}
