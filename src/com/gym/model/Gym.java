
package com.gym.model;

/*represent the gym details*/
public class Gym {

    private int gymId;
    private String gymName;

    public int getGymId() {
        return gymId;
    }

    public void setGymId(int gymId) {
        this.gymId = gymId;
    }

    public String getGymName() {
        return gymName;
    }

    public void setGymName(String gymName) {
        this.gymName = gymName;
    }

    @Override
    public String toString() {
        return "Gym ID: " + gymId
                + "\nGym Name: " + gymName;
    }
}
