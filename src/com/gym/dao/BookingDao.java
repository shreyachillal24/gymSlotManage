
package com.gym.dao;

import java.util.List;

import com.gym.model.Booking;
import com.gym.model.Gym;
import com.gym.model.GymSeat;

public interface BookingDao {

    // Display all gyms
    public List<Gym> viewGyms();

    // Display seats belonging to a gym
    public List<GymSeat> viewSeats(int gymId);

    // Check whether a seat is available
    public boolean checkAvailability(int seatId);

    // Book a seat
    public boolean bookSlot(Booking b);

    // Display bookings of a member
    public List<Booking> viewMyBookings(int userId);

    // Cancel a booking
    public boolean cancelBooking(int bookingId, int userId);
}
