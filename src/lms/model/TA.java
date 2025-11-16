package lms.model;

import java.io.Serializable;

public class TA implements Serializable {
    private String taId;
    private String name;

    public TA(String taId, String name) {
        this.taId = taId;
        this.name = name;
    }

    public String getTaId() { return taId; }
    public void setTaId(String taId) { this.taId = taId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    @Override
    public String toString() {
        return taId + " - " + name;
    }
}
