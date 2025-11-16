package lms.models;
import java.io.Serializable;
import java.time.LocalDateTime;

public class TimeSheetEntry implements Serializable {
  
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    public TimeSheetEntry(LocalDateTime startTime, LocalDateTime endTime) {
        this.startTime = startTime      ;
       
        this.endTime = endTime;
    }

   
}