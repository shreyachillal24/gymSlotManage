
package com.gym.model;

import java.sql.Timestamp;

/*represent the booking of the members */
public class Booking {

    private int bookingId;
    private int userId;
    private int seatId;
    private Timestamp startTime;
    private Timestamp endTime;
    private String status;

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getSeatId() {
        return seatId;
    }

    public void setSeatId(int seatId) {
        this.seatId = seatId;
    }

    public Timestamp getStartTime() {
        return startTime;
    }

    public void setStartTime(Timestamp startTime) {
        this.startTime = startTime;
    }

    public Timestamp getEndTime() {
        return endTime;
    }

    public void setEndTime(Timestamp endTime) {
        this.endTime = endTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Booking ID: " + bookingId
                + "\nUser ID: " + userId
                + "\nSeat ID: " + seatId
                + "\nStart Time: " + startTime
                + "\nEnd Time: " + endTime
                + "\nStatus: " + status;
    }
}
