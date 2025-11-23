package lms.model;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * model class representing a single scheduled or actual class session.
 * it stores the time the session actually occurred and whether it was a regular
 * class or a makeup session.
 */
public class Session implements Serializable {
    //a unique identifier for this specific session instance
    private String sessionId;
    //the week number of the academic term when the session occurred
    private int weekNumber;
    //the actual start date and time of the session
    private LocalDateTime actualStart;
    //the actual end date and time of the session
    private LocalDateTime actualEnd;
    //flag indicating if this session was scheduled as a makeup class
    private boolean isMakeup;

    /**
     * constructor to create a new Session instance.
     *
     * @param sessionId the unique ID for the session.
     * @param weekNumber the week number of the session.
     * @param actualStart the date and time the session started.
     * @param actualEnd the date and time the session ended.
     * @param isMakeup true if the session is a makeup class, false otherwise.
     */
    public Session(String sessionId, int weekNumber, LocalDateTime actualStart,
                   LocalDateTime actualEnd, boolean isMakeup) {
        this.sessionId = sessionId;
        this.weekNumber = weekNumber;
        this.actualStart = actualStart;
        this.actualEnd = actualEnd;
        this.isMakeup = isMakeup;
    }

    //--- Getter Methods ---
    
    /**
     * gets the session's unique ID.
     * @return the session ID string.
     */
    public String getSessionId() { return sessionId; }

    /**
     * gets the week number of the session.
     * @return the week number (integer).
     */
    public int getWeekNumber() { return weekNumber; }

    /**
     * gets the actual start date and time.
     * @return the LocalDateTime of the start time.
     */
    public LocalDateTime getActualStart() { return actualStart; }

    /**
     * gets the actual end date and time.
     * @return the LocalDateTime of the end time.
     */
    public LocalDateTime getActualEnd() { return actualEnd; }

    /**
     * checks if the session is a makeup class.
     * @return true if it is a makeup session, false otherwise.
     */
    public boolean isMakeup() { return isMakeup; }

    //--- Setter Methods ---

    /**
     * sets the actual start date and time.
     * @param actualStart the new actual start time.
     */
    public void setActualStart(LocalDateTime actualStart) { this.actualStart = actualStart; }

    /**
     * sets the actual end date and time.
     * @param actualEnd the new actual end time.
     */
    public void setActualEnd(LocalDateTime actualEnd) { this.actualEnd = actualEnd; }

    /**
     * sets whether the session is a makeup class.
     * @param isMakeup the new makeup status flag.
     */
    public void setMakeup(boolean isMakeup) { this.isMakeup = isMakeup; }

    /**
     * provides a string representation of the Session object,
     * useful for logging and debugging.
     *
     * @return a formatted string detailing all session fields.
     */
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