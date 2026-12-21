
package com.gym.operations;

import java.util.List;
import java.util.Scanner;

import com.gym.dao.BookingDao;
import com.gym.model.GymSeat;

public class ViewAvailableSeats {

    public void viewSeats(Scanner sc, BookingDao dao) {

        System.out.println("\n--- Select Gym ---");
        System.out.println("1. Gym 1");
        System.out.println("2. Gym 2");

        System.out.print("Enter Gym ID: ");
        int gymId = Integer.parseInt(sc.nextLine());

        if (gymId != 1 && gymId != 2) {
            System.out.println("Invalid Gym ID!");
            return;
        }

        List<GymSeat> seats = dao.viewSeats(gymId); 

        if (seats.isEmpty()) {
            System.out.println("No seats found!");
            return;
        }

        System.out.println("\n--- Available Seats ---");

        for (GymSeat seat : seats) {

            System.out.println("\nSeat ID: " + seat.getSeatId());
            System.out.println("Seat Name: " + seat.getSeatName());

            boolean available = dao.checkAvailability(seat.getSeatId()); //check the seat is available or not 

            if (available) {
                System.out.println("Status: Available");
            } else {
                System.out.println("Status: Booked");
            }
        }
    }
}
