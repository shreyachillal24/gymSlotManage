
package com.gym.operations;

import java.util.Scanner;

import com.gym.dao.BookingDao;
import com.gym.model.User;

public class CancelBooking {

    public void cancelBooking(Scanner sc, BookingDao dao, User member) {

        System.out.println("\n--- Cancel Booking ---");

        System.out.print("Enter Booking ID: ");
        int bookingId = Integer.parseInt(sc.nextLine());

        System.out.print("Are you sure you want to cancel? (yes/no): ");
        String choice = sc.nextLine();

        if (!choice.equalsIgnoreCase("yes")) {
            System.out.println("Cancellation stopped.");
            return;
        }

        boolean result = dao.cancelBooking(bookingId, member.getUserId());

        if (result) {
            System.out.println("Booking cancelled successfully!");
        } else {
            System.out.println("Cancellation failed!");
            System.out.println("Invalid booking ID or booking already expired.");
        }
    }
}
