package main.java.entity;

import java.util.Date;

public class Booking {
    private static int nextBookingId = 1;
    private final int bookingId;
    private final User bookedUserSnapshot; 
    private final Room bookedRoomSnapshot; 
    private final Date checkIn;
    private final Date checkOut;
    private final int totalNights;
    private final int totalPrice;

    public Booking(User user, Room room, Date checkIn, Date checkOut, int totalNights, int totalPrice) {
        this.bookingId = nextBookingId++;
        this.bookedUserSnapshot = new User(user);
        this.bookedRoomSnapshot = new Room(room);
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.totalNights = totalNights;
        this.totalPrice = totalPrice;
    }

    public int getBookingId() { return bookingId; }
    public Room getBookedRoomSnapshot() { return bookedRoomSnapshot; }
    public Date getCheckIn() { return checkIn; }
    public Date getCheckOut() { return checkOut; }

    @Override
    public String toString() {
        return "Booking{" +
               "id=" + bookingId +
               ", " + bookedUserSnapshot.toString() +
               ", " + bookedRoomSnapshot.toString() +
               ", checkIn=" + checkIn +
               ", checkOut=" + checkOut +
               ", nights=" + totalNights +
               ", totalPrice=" + totalPrice +
               '}';
    }
}