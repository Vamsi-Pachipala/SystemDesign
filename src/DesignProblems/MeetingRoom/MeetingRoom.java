package DesignProblems.MeetingRoom;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class MeetingRoom {

    private final AtomicInteger bookingIdGenerator = new AtomicInteger(1);
    private final AtomicInteger slotIdGenerator = new AtomicInteger(1);
    int id;
    String name;
    List<Booking> bookings;

    public MeetingRoom(int id, String name) {
        this.id = id;
        this.name = name;
        bookings = new ArrayList<>();
    }

    synchronized Booking BookSlot(User user, int startTime, int endTime) {

        if(startTime >= endTime) {
            return null; // Invalid time range
        }

        for (Booking booking : bookings) {
            if (booking.slot.status.equals(AvailabilityStatus.BOOKED) && startTime < booking.slot.endTime && endTime > booking.slot.startTime) {
                return null; // Slot is already booked
            }
        }

        Slot slot = new Slot(slotIdGenerator.incrementAndGet(), startTime, endTime);
        slot.status = AvailabilityStatus.BOOKED;
        Booking newBooking = new Booking(bookingIdGenerator.incrementAndGet(), user, this, slot);
        bookings.add(newBooking);
        return newBooking;
    }

    synchronized boolean cancelBooking(Booking booking) {
        User user = booking.user;
        for (Booking existing : bookings) {
            if (existing.id == booking.id && existing.user.id == user.id && existing.slot.status == AvailabilityStatus.BOOKED) {
                existing.slot.status = AvailabilityStatus.AVAILABLE;
                return true;
            }
        }
        return false;
    }

    synchronized boolean rescheduleBooking(Booking booking, int newStartTime, int newEndTime) {
        if(newStartTime >= newEndTime) {
            return false; // Invalid time range
        }

        User user = booking.user;
        for (Booking existing : bookings) {
            if (existing.id == booking.id && existing.user.id == user.id && existing.slot.status == AvailabilityStatus.BOOKED) {
                // Check for overlapping bookings
                for (Booking other : bookings) {
                    if (other.id != existing.id && other.slot.status == AvailabilityStatus.BOOKED &&
                        newStartTime < other.slot.endTime && newEndTime > other.slot.startTime) {
                        return false; // Overlapping booking exists
                    }
                }
                // Update the slot times
                existing.slot.startTime = newStartTime;
                existing.slot.endTime = newEndTime;
                return true;
            }
        }
        return false; // Booking not found or not booked
    }
}
