package main.java;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.TimeZone;

import main.java.entity.RoomType;
import main.java.service.Service;

public class Main {

    // Move getDate outside main method
    public static Date getDate(int year, int month, int day) {
        LocalDate localDate = LocalDate.of(year, month, day); // month is 1-12
        return Date.from(localDate.atStartOfDay(ZoneId.of("UTC")).toInstant());
    }

    public static void main(String[] args) {
        // Set default timezone to UTC to ensure consistency
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
        Service service = new Service();

        System.out.println("--- Welcome to Hotel Reservation System ---");

        // --- Step 1: Create 3 rooms ---
        System.out.println("\n1. Creating Rooms...");
        service.setRoom(1, RoomType.STANDARD_SUITE, 1000);
        service.setRoom(2, RoomType.JUNIOR_SUITE, 2000);
        service.setRoom(3, RoomType.MASTER_SUITE, 3000);

        // --- Step 2: Create 2 users ---
        System.out.println("\n2. Creating Users...");
        service.setUser(1, 5000);
        service.setUser(2, 10000);

        // --- Step 3: User 1 tries booking Room 2 ---
        System.out.println("\n3. User 1 tries booking Room 2 (14000 cost)...");
        Date date1_ci = getDate(2026, 6, 30);
        Date date1_co = getDate(2026, 7, 7);
        service.bookRoom(1, 2, date1_ci, date1_co);

        // --- Step 4: User 1 tries booking Room 2 (Invalid Dates) ---
        System.out.println("\n4. User 1 tries booking Room 2 (Invalid Dates)...");
        Date date2_ci = getDate(2026, 7, 7);
        Date date2_co = getDate(2026, 6, 30);
        service.bookRoom(1, 2, date2_ci, date2_co);

        // --- Step 5: User 1 tries booking Room 1 ---
        System.out.println("\n5. User 1 tries booking Room 1 (1000 cost)...");
        Date date3_ci = getDate(2026, 7, 7);
        Date date3_co = getDate(2026, 7, 8);
        service.bookRoom(1, 1, date3_ci, date3_co);

        // --- Step 6: User 2 tries booking Room 1 ---
        System.out.println("\n6. User 2 tries booking Room 1 (2000 cost)...");
        Date date4_ci = getDate(2026, 7, 7);
        Date date4_co = getDate(2026, 7, 9);
        service.bookRoom(2, 1, date4_ci, date4_co);

        // --- Step 7: User 2 tries booking Room 3 ---
        System.out.println("\n7. User 2 tries booking Room 3 (3000 cost)...");
        Date date5_ci = getDate(2026, 7, 7);
        Date date5_co = getDate(2026, 7, 8);
        service.bookRoom(2, 3, date5_ci, date5_co);

        // --- Step 8: Update Room 1 ---
        System.out.println("\n8. Updating Room 1...");
        service.setRoom(1, RoomType.MASTER_SUITE, 10000);

        // --- Step 9: Print results ---
        service.printAll();
        service.printAllUsers();
    }
}
