package main.java.service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import main.java.entity.Booking;
import main.java.entity.Room;
import main.java.entity.User;
import main.java.exception.HotelServiceException;

public class BookingService {

    private final List<Booking> bookings = new ArrayList<>();

    public void bookRoom(User user, Room room, Date checkin, Date checkout) {

        int nights = calculateNights(checkin, checkout);
        int totalPrice = nights * room.getPricePerNight();

        if (user.getBalance() < totalPrice) {
            throw new HotelServiceException("Insufficient balance");
        }

        if (!isRoomFree(room.getRoomNumber(), checkin, checkout)) {
            throw new HotelServiceException("Room not available");
        }

        bookings.add(new Booking(user, room, checkin, checkout, nights, totalPrice));
        user.setBalance(user.getBalance() - totalPrice);
    }

    private boolean isRoomFree(int roomNumber, Date checkin, Date checkout) {
        return bookings.stream()
                .filter(b -> b.getBookedRoomSnapshot().getRoomNumber() == roomNumber)
                .noneMatch(b ->
                        checkin.before(b.getCheckOut()) &&
                        checkout.after(b.getCheckIn()));
    }

    private int calculateNights(Date checkin, Date checkout) {
        LocalDate start = checkin.toInstant().atZone(ZoneId.of("UTC")).toLocalDate();
        LocalDate end = checkout.toInstant().atZone(ZoneId.of("UTC")).toLocalDate();

        int nights = (int) java.time.temporal.ChronoUnit.DAYS.between(start, end);

        if (nights <= 0) {
            throw new HotelServiceException("Invalid date range");
        }
        return nights;
    }

    public List<Booking> getBookings() {
        return bookings;
    }
}
