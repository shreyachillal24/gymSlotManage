
package com.gym.operations;

import java.util.List;

import com.gym.dao.BookingDao;
import com.gym.model.Booking;
import com.gym.model.User;

public class ViewMyBookings {

    public void viewBookings(BookingDao dao, User member) {

        System.out.println("\n--- My Bookings ---");

        List<Booking> list = dao.viewMyBookings(member.getUserId());

        if (list.isEmpty()) {
            System.out.println("No bookings found!");
            return;
        }

        for (Booking b : list) {

            System.out.println("\n-------------------------");

            System.out.println("Booking ID: " + b.getBookingId());
            System.out.println("Member ID: " + b.getUserId());
            System.out.println("Seat ID: " + b.getSeatId());
            System.out.println("Start Time: " + b.getStartTime());
            System.out.println("End Time: " + b.getEndTime());
            System.out.println("Status: " + b.getStatus());
        }

        System.out.println("\n-------------------------");
    }
}
