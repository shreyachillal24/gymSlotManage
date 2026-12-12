package com.gym.model;

/*this class will represent the individually bookable seats belonging to each gym*/


public class GymSeat {

    private int seatId;
    private int gymId;
    private String seatName;

    public int getSeatId() {
        return seatId;
    }

    public void setSeatId(int seatId) {
        this.seatId = seatId;
    }

    public int getGymId() {
        return gymId;
    }

    public void setGymId(int gymId) {
        this.gymId = gymId;
    }

    public String getSeatName() {
        return seatName;
    }

    public void setSeatName(String seatName) {
        this.seatName = seatName;
    }

    @Override
    public String toString() {
        return "Seat ID: " + seatId
                + "\nGym ID: " + gymId
                + "\nSeat Name: " + seatName;
    }
}

