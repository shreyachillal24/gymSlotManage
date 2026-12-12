
package com.gym.operations;

import java.sql.Timestamp;
import java.util.Calendar;
import java.util.List;
import java.util.Scanner;

import com.gym.dao.BookingDao;
import com.gym.model.Booking;
import com.gym.model.GymSeat;
import com.gym.model.User;

public class BookSlot {

    public void bookSlot(Scanner sc, BookingDao dao, User member) {

        System.out.println("\n--- Book Gym Slot ---");

        // Step 1: Select gym
        System.out.println("1. Gym 1");
        System.out.println("2. Gym 2");

        System.out.print("Select Gym ID: ");
        int gymId = Integer.parseInt(sc.nextLine());

        if (gymId != 1 && gymId != 2) {
            System.out.println("Invalid Gym ID!");
            return;
        }

        // Step 2: Display seats
        List<GymSeat> seats = dao.viewSeats(gymId);

        if (seats.isEmpty()) {
            System.out.println("No seats found!");
            return;
        }

        System.out.println("\n--- Seat Availability ---");

        for (GymSeat seat : seats) {

            System.out.print(seat.getSeatId() + " - "
                    + seat.getSeatName());

            if (dao.checkAvailability(seat.getSeatId())) {
                System.out.println(" : Available");
            } else {
                System.out.println(" : Booked");
            }
        }

        // Step 3: Select seat
        System.out.print("\nEnter Seat ID: ");
        int seatId = Integer.parseInt(sc.nextLine());

        boolean seatFound = false;

        for (GymSeat seat : seats) {
            if (seat.getSeatId() == seatId) {
                seatFound = true;
                break;
            }
        }

        if (!seatFound) {
            System.out.println("Invalid Seat ID!");
            return;
        }

        // Step 4: Check availability
        if (!dao.checkAvailability(seatId)) {
            System.out.println("Sorry! This seat is already booked.");
            return;
        }

        // Step 5: Enter duration
        System.out.println("\nMinimum duration: 1 minute");
        System.out.println("Maximum duration: 120 minutes");

        System.out.print("Enter duration in minutes: ");
        int duration = Integer.parseInt(sc.nextLine());

        if (duration < 1 || duration > 120) {
            System.out.println("Invalid duration!");
            return;
        }

        // Step 6: Calculate start and end time
        Calendar cal = Calendar.getInstance(); //gets the current date and time

        Timestamp startTime = new Timestamp(cal.getTimeInMillis()); // convert time in milliseconds

        cal.add(Calendar.MINUTE, duration); //adds the member's selected duration

        Timestamp endTime = new Timestamp(cal.getTimeInMillis());

        // Step 7: Display booking details
        System.out.println("\n--- Booking Details ---");
        System.out.println("Member ID: " + member.getUserId());
        System.out.println("Gym ID: " + gymId);
        System.out.println("Seat ID: " + seatId);
        System.out.println("Start Time: " + startTime);
        System.out.println("End Time: " + endTime);
        System.out.println("Duration: " + duration + " minutes");

        // Step 8: Confirm booking
        System.out.print("\nConfirm Booking? (yes/no): ");
        String choice = sc.nextLine();

        if (!choice.equalsIgnoreCase("yes")) {
            System.out.println("Booking cancelled by member.");
            return;
        }

        // Step 9: Create Booking object
        Booking b = new Booking();

        b.setUserId(member.getUserId());
        b.setSeatId(seatId);
        b.setStartTime(startTime);
        b.setEndTime(endTime);
        b.setStatus("BOOKED");

        // Step 10: Save booking
        boolean result = dao.bookSlot(b);

        if (result) {
            System.out.println("\nBooking successful!");
        } else {
            System.out.println("\nBooking failed!");
            System.out.println("The seat may have been booked by another member.");
        }
    }
}
