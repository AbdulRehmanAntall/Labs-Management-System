package lms.model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Session implements Serializable {
    private String sessionId;
    private int weekNumber;
    private LocalDateTime actualStart;
    private LocalDateTime actualEnd;
    private boolean isMakeup;

        public Session(String sessionId, int weekNumber, LocalDateTime actualStart,
                    LocalDateTime actualEnd, boolean isMakeup) {
        this.sessionId = sessionId;
        this.weekNumber = weekNumber;
        this.actualStart = actualStart;
        this.actualEnd = actualEnd;
        this.isMakeup = isMakeup;
    }

    public String getSessionId() { return sessionId; }
    public int getWeekNumber() { return weekNumber; }
    public LocalDateTime getActualStart() { return actualStart; }
    public LocalDateTime getActualEnd() { return actualEnd; }
    public boolean isMakeup() { return isMakeup; }

    public void setActualStart(LocalDateTime actualStart) { this.actualStart = actualStart; }
    public void setActualEnd(LocalDateTime actualEnd) { this.actualEnd = actualEnd; }
    public void setMakeup(boolean isMakeup) { this.isMakeup = isMakeup; }

    @Override
    public String toString() {
        return "Session{" +
                "sessionId='" + sessionId + '\'' +
                ", weekNumber=" + weekNumber +
                ", actualStart=" + actualStart +
                ", actualEnd=" + actualEnd +
                ", isMakeup=" + isMakeup +
                '}';
    }
}
