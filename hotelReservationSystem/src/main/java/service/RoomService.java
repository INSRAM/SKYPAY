package main.java.service;

import java.util.ArrayList;
import java.util.List;

import main.java.entity.Room;
import main.java.entity.RoomType;

public class RoomService {

    private final List<Room> rooms = new ArrayList<>();

    public Room findRoomByNumber(int roomNumber) {
        return rooms.stream()
                .filter(r -> r.getRoomNumber() == roomNumber)
                .findFirst()
                .orElse(null);
    }

    public void setRoom(int roomNumber, RoomType type, int price) {
        Room room = findRoomByNumber(roomNumber);

        if (room != null) {
            room.setRoomType(type);
            room.setPricePerNight(price);
            System.out.println("UPDATED Room " + roomNumber);
        } else {
            rooms.add(new Room(roomNumber, type, price));
            System.out.println("CREATED Room " + roomNumber);
        }
    }

    public List<Room> getRooms() {
        return rooms;
    }
}
