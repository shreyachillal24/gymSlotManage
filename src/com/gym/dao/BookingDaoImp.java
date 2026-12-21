
package com.gym.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.gym.database.Connect;
import com.gym.model.Booking;
import com.gym.model.Gym;
import com.gym.model.GymSeat;

public class BookingDaoImp implements BookingDao {

    // 1. Display all gyms
    @Override
    public List<Gym> viewGyms() {

        List<Gym> list = new ArrayList<Gym>();

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {

            con = Connect.getConnect();

            String sql = "SELECT * FROM GYMS";

            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {

                Gym g = new Gym();

                g.setGymId(rs.getInt("GYM_ID"));
                g.setGymName(rs.getString("GYM_NAME"));

                list.add(g);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }


    // 2. Display seats belonging to a gym
    @Override
    public List<GymSeat> viewSeats(int gymId) {

        List<GymSeat> list = new ArrayList<GymSeat>();

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {

            con = Connect.getConnect();

            String sql = "SELECT * FROM GYM_SEATS WHERE GYM_ID = ?";

            ps = con.prepareStatement(sql);
            ps.setInt(1, gymId);

            rs = ps.executeQuery();

            while (rs.next()) {

                GymSeat seat = new GymSeat();

                seat.setSeatId(rs.getInt("SEAT_ID"));
                seat.setGymId(rs.getInt("GYM_ID"));
                seat.setSeatName(rs.getString("SEAT_NAME"));

                list.add(seat);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }


    // 3. Check current seat availability
    @Override
    public boolean checkAvailability(int seatId) {

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        boolean available = false;

        try {

            con = Connect.getConnect();

            //check for any overlapping bookings
            String sql = "SELECT COUNT(*) FROM BOOKINGS "
                    + "WHERE SEAT_ID = ? "
                    + "AND STATUS = 'BOOKED' "
                    + "AND START_TIME <= NOW() "
                    + "AND END_TIME > NOW()";

            ps = con.prepareStatement(sql);
            ps.setInt(1, seatId);

            rs = ps.executeQuery();

            if (rs.next()) {
                available = rs.getInt(1) == 0; //if count is more than 0 that means booking is available for particular id
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return available;
    }


    // 4. Book a seat and prevent the 2 simultaneous booking
    @Override
    public boolean bookSlot(Booking b) {

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        boolean result = false;

        try {

            con = Connect.getConnect();

            if (con != null) {

                con.setAutoCommit(false);

                // Lock the selected seat
                String lockSql = "SELECT SEAT_ID FROM GYM_SEATS "
                        + "WHERE SEAT_ID = ? FOR UPDATE"; //lock the particular seat for particular member 

                ps = con.prepareStatement(lockSql);
                ps.setInt(1, b.getSeatId());

                rs = ps.executeQuery();

                boolean seatExists = rs.next();

                rs.close();
                ps.close();

                if (seatExists) {

                    // Check overlapping bookings
                    String checkSql = "SELECT COUNT(*) FROM BOOKINGS "
                            + "WHERE SEAT_ID = ? "
                            + "AND STATUS = 'BOOKED' "
                            + "AND START_TIME < ? "
                            + "AND END_TIME > ?";

                    ps = con.prepareStatement(checkSql);

                    ps.setInt(1, b.getSeatId());
                    ps.setTimestamp(2, b.getEndTime());
                    ps.setTimestamp(3, b.getStartTime());

                    rs = ps.executeQuery();

                    boolean alreadyBooked = false;

                    if (rs.next()) {
                        alreadyBooked = rs.getInt(1) > 0;
                    }

                    rs.close();
                    ps.close();

                    if (!alreadyBooked) {

                        // Insert the booking
                        String insertSql = "INSERT INTO BOOKINGS "
                                + "(USER_ID, SEAT_ID, START_TIME, END_TIME, STATUS) "
                                + "VALUES (?, ?, ?, ?, 'BOOKED')";

                        ps = con.prepareStatement(insertSql);

                        ps.setInt(1, b.getUserId());
                        ps.setInt(2, b.getSeatId());
                        ps.setTimestamp(3, b.getStartTime());
                        ps.setTimestamp(4, b.getEndTime());

                        int rows = ps.executeUpdate();

                        if (rows > 0) {
                            con.commit();
                            result = true;
                        } else {
                            con.rollback();
                        }

                        ps.close();

                    } else {
                        con.rollback();
                    }

                } else {
                    con.rollback();
                }

                con.setAutoCommit(true);
                con.close();
            }

        } catch (SQLException e) {

            if (con != null) {
                try {
                    con.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }

            e.printStackTrace();

            if (con != null) {
                try {
                    con.close();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        }

        return result;
    }


    // 5. Display bookings of a member
    @Override
    public List<Booking> viewMyBookings(int userId) {

        List<Booking> list = new ArrayList<Booking>();

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {

            con = Connect.getConnect();

            String sql = "SELECT *, "
                    + "CASE WHEN STATUS = 'BOOKED' AND END_TIME <= NOW() "
                    + "THEN 'COMPLETED' ELSE STATUS END AS DISPLAY_STATUS "
                    + "FROM BOOKINGS WHERE USER_ID = ?";

            ps = con.prepareStatement(sql);
            ps.setInt(1, userId);

            rs = ps.executeQuery();

            while (rs.next()) {

                Booking b = new Booking();

                b.setBookingId(rs.getInt("BOOKING_ID"));
                b.setUserId(rs.getInt("USER_ID"));
                b.setSeatId(rs.getInt("SEAT_ID"));
                b.setStartTime(rs.getTimestamp("START_TIME"));
                b.setEndTime(rs.getTimestamp("END_TIME"));
                b.setStatus(rs.getString("DISPLAY_STATUS"));

                list.add(b);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }


    // 6. Cancel a booking
    @Override
    public boolean cancelBooking(int bookingId, int userId) {

        Connection con = null;
        PreparedStatement ps = null;

        boolean result = false;

        try {

            con = Connect.getConnect();

            String sql = "UPDATE BOOKINGS SET STATUS = 'CANCELLED' "
                    + "WHERE BOOKING_ID = ? "
                    + "AND USER_ID = ? "
                    + "AND STATUS = 'BOOKED' "
                    + "AND END_TIME > NOW()";

            ps = con.prepareStatement(sql);

            ps.setInt(1, bookingId);
            ps.setInt(2, userId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                result = true;
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }
}
