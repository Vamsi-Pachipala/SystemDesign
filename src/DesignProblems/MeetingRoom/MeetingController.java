package DesignProblems.MeetingRoom;

import java.util.ArrayList;
import java.util.List;

public class MeetingController {


    List<MeetingRoom> meetingRooms;

    public MeetingController() {
       meetingRooms = new ArrayList<>();
    }

    void addMeetingRoom(MeetingRoom meetingRoom) {
        meetingRooms.add(meetingRoom);
    }

    List<MeetingRoom> getAvailableMeetingRooms(int startTime, int endTime) {
        List<MeetingRoom> availableRooms = new ArrayList<>();
        for (MeetingRoom meetingRoom : meetingRooms) {
            boolean isAvailable = true;
            for (Booking booking : meetingRoom.bookings) {
                if (booking.slot.status.equals(AvailabilityStatus.BOOKED) && startTime < booking.slot.endTime && endTime > booking.slot.startTime) {
                    isAvailable = false;
                    break;
                }
            }
            if (isAvailable) {
                availableRooms.add(meetingRoom);
            }
        }
        return availableRooms;
    }

    Booking bookMeetingRoom(User user, int meetingRoomId, int startTime, int endTime) {
        MeetingRoom current = null;
        for (MeetingRoom meetingRoom : meetingRooms) {
            if (meetingRoom.id == meetingRoomId) {
                current = meetingRoom;
                break;
            }
        }
        if(current == null) {
            return null; // Meeting room not found
        }
        return current.BookSlot(user, startTime, endTime);
    }

    boolean cancelBooking(Booking booking) {
        MeetingRoom current = null;
        for (MeetingRoom meetingRoom : meetingRooms) {
            if (meetingRoom.id == booking.meetingRoom.id) {
                current = meetingRoom;
                break;
            }
        }
        if(current == null) {
            return false; // Meeting room not found
        }
        return current.cancelBooking(booking);
    }
}
