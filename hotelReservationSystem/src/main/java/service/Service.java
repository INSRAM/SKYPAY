package main.java.service;

import java.util.Comparator;
import java.util.Date;

import main.java.entity.Room;
import main.java.entity.RoomType;
import main.java.entity.User;
import main.java.exception.HotelServiceException;

public class Service {

    private final RoomService roomService = new RoomService();
    private final UserService userService = new UserService();
    private final BookingService bookingService = new BookingService();

    public void setRoom(int roomNumber, RoomType type, int price) {
        roomService.setRoom(roomNumber, type, price);
    }

    public void setUser(int userId, int balance) {
        userService.setUser(userId, balance);
    }

    public void bookRoom(int userId, int roomNumber, Date checkin, Date checkout) {
        try {
            User user = userService.findUserById(userId);
            Room room = roomService.findRoomByNumber(roomNumber);

            if (user == null || room == null) {
                throw new HotelServiceException("User or Room not found");
            }

            bookingService.bookRoom(user, room, checkin, checkout);
            System.out.println("Booking successful");

        } catch (HotelServiceException e) {
            System.err.println(e.getMessage());
        }
    }

        /**
     * Prints all room data and bookings data both from the latest created to the
     * oldest created[cite: 20].
     * Booking data should contain all the information about the room and user when
     * the booking was done.
     */
    public void printAll() {
        System.out.println("\n--- All Rooms (Latest to Oldest) ---");
        // Print rooms from latest created to oldest (reverse order of addition)
        var rooms = roomService.getRooms();
        var bookings = bookingService.getBookings();
        rooms.stream()
                .sorted(Comparator.comparing(Room::getRoomNumber).reversed())
                .forEach(System.out::println);

        System.out.println("\n--- All Bookings (Latest to Oldest) ---");
        
        for (int i = bookings.size() - 1; i >= 0; i--) {
            System.out.println(bookings.get(i));
        }
    }

    /**
     * Prints all user data from the latest created to the oldest created[cite: 22].
     */
    public void printAllUsers() {
        System.out.println("\n--- All Users (Latest to Oldest) ---");
        // Print users from latest created to oldest (reverse order of addition) [cite:
        // 22]
        for (int i = userService.getUsers().size() - 1; i >= 0; i--) {
            System.out.println(userService.getUsers().get(i));
        }
    }

}



// package main.java.service;

// import java.time.LocalDate;
// import java.time.ZoneId;
// // Service.java
// import java.util.ArrayList;
// import java.util.Comparator;
// import java.util.Date;
// import java.util.List;

// import main.java.entity.Booking;
// import main.java.entity.Room;
// import main.java.entity.RoomType;
// import main.java.entity.User;
// import main.java.exception.HotelServiceException;

// public class Service {
//     private final List<Room> rooms = new ArrayList<>();
//     private final List<User> users = new ArrayList<>();
//     // Use an ArrayList for bookings, to be updated directly
//     private final List<Booking> bookings = new ArrayList<>();

//     // Finds a Room by its room number.
//     private Room findRoomByNumber(int roomNumber) {
//         return rooms.stream()
//                 .filter(r -> r.getRoomNumber() == roomNumber)
//                 .findFirst()
//                 .orElse(null);
//     }

    
//      // Finds a User by their ID.
//     private User findUserById(int userId) {
//         return users.stream()
//                 .filter(u -> u.getUserId() == userId)
//                 .findFirst()
//                 .orElse(null);
//     }

//     /**
//      * Calculates the number of nights between two dates.
//      * Considers only the year, month, and day.
//      */
//     private int calculateNights(Date checkin, Date checkOut) {
//         // Convert Date to LocalDate (ignores time)
//         LocalDate start = checkin.toInstant().atZone(ZoneId.of("UTC")).toLocalDate();
//         LocalDate end = checkOut.toInstant().atZone(ZoneId.of("UTC")).toLocalDate();

//         long diffDays = java.time.temporal.ChronoUnit.DAYS.between(start, end);

//         if (diffDays <= 0) {
//             throw new HotelServiceException("Check-out date must be after check-in date.");
//         }

//         return (int) diffDays;
//     }

    
//     //Checks if a room is free for a specified period[cite: 15].
    
//     private boolean isRoomFree(int roomNumber, Date checkin, Date checkOut) {
//         // Check for conflicting bookings for the specified room
//         return bookings.stream()
//                 .filter(b -> b.getBookedRoomSnapshot().getRoomNumber() == roomNumber)
//                 .noneMatch(existingBooking -> {
//                     Date existingCheckIn = existingBooking.getCheckIn();
//                     Date existingCheckOut = existingBooking.getCheckOut();

//                     // Conflict if:
//                     // 1. New check-in is before existing check-out AND new check-out is after
//                     // existing check-in
//                     // Example: [newCI, newCO] overlaps with [existCI, existCO]
//                     // No conflict if: newCO <= existCI OR newCI >= existCO
//                     return checkin.before(existingCheckOut) && checkOut.after(existingCheckIn);
//                 });
//     }

//     /**
//      * Creates a room if it does not already exist[cite: 18].
//      * If the room exists, it updates its type and price.
//      * This function should not impact the previously created bookings.
//      */
//     public void setRoom(int roomNumber, RoomType roomType, int roomPricePerNight) {
//         Room existingRoom = findRoomByNumber(roomNumber);

//         if (existingRoom != null) {
//             // Room exists, update it. This does not impact old bookings (which hold
//             // snapshots)
//             existingRoom.setRoomType(roomType);
//             existingRoom.setPricePerNight(roomPricePerNight);
//             System.out.println("UPDATED Room " + roomNumber + ": type=" + roomType + ", price=" + roomPricePerNight);
//         } else {
//             // Room does not exist, create it
//             Room newRoom = new Room(roomNumber, roomType, roomPricePerNight);
//             rooms.add(newRoom);
//             System.out.println("CREATED Room " + roomNumber + ": type=" + roomType + ", price=" + roomPricePerNight);
//         }
//     }

//     /**
//      * Creates a user if it does not already exist[cite: 19].
//      * If the user exists, it updates their balance.
//      */
//     public void setUser(int userId, int balance) {
//         User existingUser = findUserById(userId);

//         if (existingUser != null) {
//             // User exists, update balance
//             existingUser.setBalance(balance);
//             System.out.println("UPDATED User " + userId + ": balance=" + balance);
//         } else {
//             // User does not exist, create it
//             User newUser = new User(userId, balance);
//             users.add(newUser);
//             System.out.println("CREATED User " + userId + ": balance=" + balance);
//         }
//     }

//     /**
//      * A User can book a room for a specific period if:
//      * 1. He has enough balance for the specified period[cite: 15].
//      * 2. The room is free on that period[cite: 15].
//      * If successful, the user balance is updated[cite: 16].
//      */
//     public void bookRoom(int userId, int roomNumber, Date checkin, Date checkOut) {
//         try {
//             User user = findUserById(userId);
//             Room room = findRoomByNumber(roomNumber);

//             if (user == null) {
//                 throw new HotelServiceException("Booking Failed: User ID " + userId + " not found.");
//             }
//             if (room == null) {
//                 throw new HotelServiceException("Booking Failed: Room Number " + roomNumber + " not found.");
//             }

//             int nights = calculateNights(checkin, checkOut);
//             long totalPrice = (long) nights * room.getPricePerNight();

//             if (totalPrice > Integer.MAX_VALUE) {
//                 throw new HotelServiceException("Booking Failed: Total price exceeds maximum supported value.");
//             }

//             // 1. Check Balance [cite: 15]
//             if (user.getBalance() < totalPrice) {
//                 throw new HotelServiceException("Booking Failed: User " + userId + " has insufficient balance ("
//                         + user.getBalance() + ") for total cost (" + totalPrice + ").");
//             }

//             // 2. Check Availability [cite: 15]
//             if (!isRoomFree(roomNumber, checkin, checkOut)) {
//                 throw new HotelServiceException("Booking Failed: Room " + roomNumber + " is not free from " + checkin
//                         + " to " + checkOut + ".");
//             }

//             // Booking Successful:

//             // a. Create Booking entity (captures snapshots of room/user)
//             Booking newBooking = new Booking(user, room, checkin, checkOut, nights, (int) totalPrice);
//             bookings.add(newBooking);

//             // b. Update user balance [cite: 16]
//             user.setBalance(user.getBalance() - (int) totalPrice);

//             System.out.println("SUCCESS: User " + userId + " booked Room " + roomNumber + " for " + nights
//                     + " nights. Cost: " + totalPrice + ". New Balance: " + user.getBalance());

//         } catch (HotelServiceException e) {
//             System.err.println(e.getMessage());
//         } catch (Exception e) {
//             System.err.println("An unexpected error occurred during booking: " + e.getMessage());
//         }
//     }

//     /**
//      * Prints all room data and bookings data both from the latest created to the
//      * oldest created[cite: 20].
//      * Booking data should contain all the information about the room and user when
//      * the booking was done.
//      */
//     public void printAll() {
//         System.out.println("\n--- All Rooms (Latest to Oldest) ---");
//         // Print rooms from latest created to oldest (reverse order of addition)
//         rooms.stream()
//                 .sorted(Comparator.comparing(Room::getRoomNumber).reversed())
//                 .forEach(System.out::println);

//         System.out.println("\n--- All Bookings (Latest to Oldest) ---");
//         // Print bookings from latest created to oldest (reverse order of addition)
//         // Since we are using an ArrayList for bookings and adding sequentially,
//         // iterating in reverse order achieves "latest created to oldest created" [cite:
//         // 20]
//         for (int i = bookings.size() - 1; i >= 0; i--) {
//             System.out.println(bookings.get(i));
//         }
//     }

//     /**
//      * Prints all user data from the latest created to the oldest created[cite: 22].
//      */
//     public void printAllUsers() {
//         System.out.println("\n--- All Users (Latest to Oldest) ---");
//         // Print users from latest created to oldest (reverse order of addition) [cite:
//         // 22]
//         for (int i = users.size() - 1; i >= 0; i--) {
//             System.out.println(users.get(i));
//         }
//     }
// }