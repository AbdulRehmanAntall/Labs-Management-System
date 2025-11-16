package lms.model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Schedule implements Serializable {
    private LocalDateTime expectedStart;
    private LocalDateTime expectedEnd;

    public Schedule(LocalDateTime expectedStart, LocalDateTime expectedEnd) {
        this.expectedStart = expectedStart;
        this.expectedEnd = expectedEnd;
    }

    public LocalDateTime getExpectedStart() { return expectedStart; }
    public void setExpectedStart(LocalDateTime expectedStart) { this.expectedStart = expectedStart; }

    public LocalDateTime getExpectedEnd() { return expectedEnd; }
    public void setExpectedEnd(LocalDateTime expectedEnd) { this.expectedEnd = expectedEnd; }

    @Override
    public String toString() {
        return "Expected: " + expectedStart + " to " + expectedEnd;
    }
}
