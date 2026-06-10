package com.onurkeskin.set_2;

public class Bulb {
    private boolean isOn = false;
    private boolean isBurned = false;

    public void turnOn() {
        if (!isBurned) {
            isOn = true;
        }
    }

    public void turnOff() {
        isOn = false;
    }

    public boolean isOn() {
        return isOn;
    }

    public boolean isBurned() {
        return isBurned;
    }

    void burnOut() {
        isBurned = true;
        turnOff();
    }
}