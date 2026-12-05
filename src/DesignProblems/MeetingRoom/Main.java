package DesignProblems.MeetingRoom;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        User user = new User(1, "John Doe");

        MeetingRoom meetingRoom1 = new MeetingRoom(1, "Conference Room A");
        MeetingRoom meetingRoom2 = new MeetingRoom(2, "Conference Room B");

        MeetingController meetingController = new MeetingController();

        meetingController.addMeetingRoom(meetingRoom1);
        meetingController.addMeetingRoom(meetingRoom2);

        List<MeetingRoom> availableMeetingRooms = meetingController.getAvailableMeetingRooms(9, 11);

        for(MeetingRoom room : availableMeetingRooms) {
            System.out.println("Available Meeting Room: " + room.name);
        }

        Booking booking1 = meetingController.bookMeetingRoom(user, 1, 9, 11);
        if(booking1 == null){
            System.out.println("Failed to book Meeting Room 1");
        } else {
            System.out.println("Successfully booked Meeting " + booking1.meetingRoom.name + " for user " + booking1.user.name + " from " + booking1.slot.startTime + " to " + booking1.slot.endTime);
        }

        Booking booking2 = meetingController.bookMeetingRoom(user, 1, 11, 12);
        if(booking2 == null){
            System.out.println("Failed to book Meeting Room 1 for overlapping time");
        } else {
            System.out.println("Successfully booked Meeting " + booking2.meetingRoom.name + " for user " + booking2.user.name + " from " + booking2.slot.startTime + " to " + booking2.slot.endTime);
        }

        boolean cacelled = meetingController.cancelBooking(booking1);

        System.out.println("Booking cancellation for Meeting Room 1 was " + (cacelled ? "successful" : "unsuccessful"));

        Booking booking3 = meetingController.bookMeetingRoom(user, 1, 9, 11);

        if(booking3 == null){
            System.out.println("Failed to book Meeting Room 1 after cancellation");
        } else {
            System.out.println("Successfully booked Meeting " + booking3.meetingRoom.name + " for user " + booking3.user.name + " from " + booking3.slot.startTime + " to " + booking3.slot.endTime);
        }
    }
}
