package main.java.entity;


public class Room {
    private final int roomNumber;
    private RoomType roomType;
    private int pricePerNight;

    // Constructor for creating a new Room
    public Room(int roomNumber, RoomType roomType, int pricePerNight) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
    }

    // Copy constructor (Used for Booking entity to capture room state)
    public Room(Room other) {
        this.roomNumber = other.roomNumber;
        this.roomType = other.roomType;
        this.pricePerNight = other.pricePerNight;
    }

    // Getters
    public int getRoomNumber() { return roomNumber; }
    public RoomType getRoomType() { return roomType; }
    public int getPricePerNight() { return pricePerNight; }

    // Setters (Used by setRoom for existing rooms)
    public void setRoomType(RoomType roomType) { this.roomType = roomType; }
    public void setPricePerNight(int pricePerNight) { this.pricePerNight = pricePerNight; }

    @Override
    public String toString() {
        return "Room{" +
               "number=" + roomNumber +
               ", type=" + roomType.name().toLowerCase().replace('_', ' ') +
               ", pricePerNight=" + pricePerNight +
               '}';
    }
}