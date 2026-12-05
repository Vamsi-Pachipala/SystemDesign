package DesignProblems.MeetingRoom;

public class Slot {

    int id;
    int startTime;
    int endTime;

    AvailabilityStatus status;

    public Slot(int id , int startTime, int endTime) {
        this.id = id;
        this.startTime = startTime;
        this.endTime = endTime;
        status = AvailabilityStatus.AVAILABLE;
    }
}
