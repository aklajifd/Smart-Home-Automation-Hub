// Daniel Fijalka
// CMSC-5633
// Final Project

package com.smarthome.model.devices;
import com.smarthome.model.SystemEvent;

public class Thermostat implements IDevice {
    private float targetTemp;
    private String currentMode;

    public Thermostat() {
        this.targetTemp = 70.0f;
        this.currentMode = "Auto";
    }

    @Override
    public void update(SystemEvent event) {
        switch(event) {
            case PRESET_AWAY -> {
                setTargetTemp(65.0f);
                setMode("Off");
            }
            case PRESET_WELCOME -> {
                setTargetTemp(72.0f);
                setMode("Auto");
            }
            case PRESET_NIGHT -> {
                setTargetTemp(68.0f);
                setMode("Auto");
            }
            case PRESET_MOVIE -> {
                setTargetTemp(70.0f);
                setMode("Auto");
            }
        }
    }

    public void setTargetTemp(float temp) {
        this.targetTemp = temp;
    }

    public void setMode(String mode) {
        this.currentMode = mode;
    }

    public float getTargetTemp() {
        return targetTemp;
    }

    public String getCurrentMode() {
        return currentMode;
    }
}
