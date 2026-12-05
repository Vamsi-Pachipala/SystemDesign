package DesignProblems.MeetingRoom;

public class Booking {

    int id;
    User user;
    MeetingRoom meetingRoom;
    Slot slot;

    public Booking(int id , User user, MeetingRoom meetingRoom, Slot slot) {
        this.id = id;
        this.user = user;
        this.meetingRoom = meetingRoom;
        this.slot = slot;
    }
}
