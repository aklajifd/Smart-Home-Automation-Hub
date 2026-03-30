// Daniel Fijalka
// CMSC-5633
// Final Project

package com.smarthome.model.devices;
import com.smarthome.model.SystemEvent;

public class Lights implements IDevice {
    private boolean isOn;
    private int brightness;
    private String color;

    public Lights() {
        this.isOn = true;
        this.brightness = 100;
        this.color = "White";
    }

    @Override
    public void update(SystemEvent event) {
        switch(event) {
            case MOTION_DETECTED -> {
                turnOn();
                setBrightness(100);
                setColor("Bright White");
            }
            case SECURITY_ARMED, PRESET_AWAY -> turnOff();
            case PRESET_WELCOME -> {
                turnOn();
                setBrightness(100);
                setColor("Warm White");
            }
            case PRESET_MOVIE -> {
                turnOn();
                setBrightness(30);
                setColor("Cool White");
            }
            case PRESET_NIGHT -> {
                turnOn();
                setBrightness(10);
                setColor("Red");
            }
        }
    }

    public void turnOn() {
        this.isOn = true;
    }

    public void turnOff() {
        this.isOn = false;
    }

    public void setBrightness(int brightness) {
        if (brightness >= 0 && brightness <= 100) {
            this.brightness = brightness;
        }
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isOn() {
        return isOn;
    }

    public int getBrightness() {
        return brightness;
    }

    public String getColor() {
        return color;
    }
}
