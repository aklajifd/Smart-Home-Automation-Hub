// Daniel Fijalka
// CMSC-5633
// Final Project

package com.smarthome.controller;

import com.smarthome.model.SmartHomeHub;
import com.smarthome.model.devices.Thermostat;
import com.smarthome.view.ThermostatView;
import javafx.application.Platform;

public class ThermostatController {
    private final ThermostatView view;
    private final SmartHomeHub hub;
    private final Thermostat thermostat;

    public ThermostatController(ThermostatView view) {
        this.view = view;
        this.hub = SmartHomeHub.getInstance();
        this.thermostat = hub.getDevice(Thermostat.class);
    }

    public void initializeFromModel() {
        if (thermostat != null) {
            Platform.runLater(() -> {
                view.updateTemperature(thermostat.getTargetTemp());
                view.updateMode(thermostat.getCurrentMode());
                view.updateStatus(thermostat.getTargetTemp(), thermostat.getCurrentMode());
            });
        }
    }

    public void setTemperature(float temp) {
        if (thermostat != null) {
            thermostat.setTargetTemp(temp);
            hub.setTemperature(temp);
            updateView();
        }
    }

    public void setMode(String mode) {
        if (thermostat != null) {
            thermostat.setMode(mode);
            updateView();
        }
    }

    public void setComfortablePreset() {
        if (thermostat != null) {
            thermostat.setTargetTemp(72.0f);
            thermostat.setMode("Auto");
            hub.setTemperature(72.0f); // Sync with central hub
            updateView(); // Refresh all UI elements
            System.out.println("Comfortable preset activated: 72°F, Auto");
        }
    }

    public void setEcoPreset() {
        setTemperature(68.0f);
        setMode("Auto");
    }

    public void setAwayPreset() {
        setTemperature(65.0f);
        setMode("Off");
    }

    private void updateView() {
        if (thermostat != null) {
            Platform.runLater(() -> {
                view.updateStatus(thermostat.getTargetTemp(), thermostat.getCurrentMode());
                view.updateTemperature(thermostat.getTargetTemp());
                view.updateMode(thermostat.getCurrentMode());
            });
        }
    }
}
