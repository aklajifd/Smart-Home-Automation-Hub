// Daniel Fijalka
// CMSC-5633
// Final Project

package com.smarthome.controller;

import com.smarthome.model.SmartHomeHub;
import com.smarthome.model.devices.Lights;
import com.smarthome.view.LightsView;
import javafx.application.Platform;

public class LightsController {
    private final LightsView view;
    private final Lights lights;

    public LightsController(LightsView view) {
        this.view = view;
        SmartHomeHub hub = SmartHomeHub.getInstance();
        this.lights = hub.getDevice(Lights.class);

        if (lights == null) {
            System.err.println("ERROR: Lights device not found!");
        }
    }

    // Initialize view from current model state
    public void initializeFromModel() {
        if (lights != null) {
            Platform.runLater(() -> {
                view.updatePowerToggle(lights.isOn());
                view.updateBrightness(lights.getBrightness());
                view.updateColor(lights.getColor());
                view.updateStatus(lights.isOn(), lights.getBrightness(), lights.getColor());
            });
        }
    }

    public void turnOn() {
        if (lights != null) {
            lights.turnOn();
            updateView();
        }
    }

    public void turnOff() {
        if (lights != null) {
            lights.turnOff();
            updateView();
        }
    }

    public void setBrightness(int brightness) {
        if (lights != null) {
            lights.setBrightness(brightness);
            updateView();
        }
    }

    public void setColor(String color) {
        if (lights != null) {
            lights.setColor(color);
            updateView();
        }
    }

    public void setBrightPreset() {
        if (lights != null) {
            lights.turnOn();
            lights.setBrightness(100);
            lights.setColor("Bright White");

            Platform.runLater(() -> {
                view.updatePowerToggle(true);
                view.updateBrightness(100);
                view.updateColor("Bright White");
                updateView();
            });

            System.out.println("Bright preset activated");
        }
    }

    public void setDimPreset() {
        if (lights != null) {
            lights.turnOn();
            lights.setBrightness(30);
            lights.setColor("Warm White");

            Platform.runLater(() -> {
                view.updatePowerToggle(true);
                view.updateBrightness(30);
                view.updateColor("Warm White");
                updateView();
            });

            System.out.println("Dim preset activated");
        }
    }

    public void setNightPreset() {
        if (lights != null) {
            lights.turnOn();
            lights.setBrightness(10);
            lights.setColor("Red");

            Platform.runLater(() -> {
                view.updatePowerToggle(true);
                view.updateBrightness(10);
                view.updateColor("Red");
                updateView();
            });

            System.out.println("Night preset activated");
        }
    }

    private void updateView() {
        if (lights != null) {
            Platform.runLater(() -> {
                view.updatePowerToggle(lights.isOn());
                view.updateStatus(lights.isOn(), lights.getBrightness(), lights.getColor());
            });
        }
    }
}
