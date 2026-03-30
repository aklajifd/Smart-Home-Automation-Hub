// Daniel Fijalka
// CMSC-5633
// Final Project
//
// Main Dashboard Controller for app central control

package com.smarthome.controller;

import com.smarthome.model.*;
import com.smarthome.model.devices.*;
import com.smarthome.view.MainDashboardView;
import javafx.application.Platform;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

public class MainDashboardController implements IObserver {
    private final MainDashboardView view;
    private final SmartHomeHub hub;
    private final SmartHomeFacade facade;
    private Lights lights;
    private Thermostat thermostat;
    private DoorLocks locks;
    private SecurityCamera camera;

    public MainDashboardController(MainDashboardView view) {
        this.view = view;
        this.hub = SmartHomeHub.getInstance();
        this.facade = new SmartHomeFacade();
        hub.registerObserver(this);
    }

    private void initializeDevices() {
        lights = new Lights();
        thermostat = new Thermostat();
        locks = new DoorLocks();
        camera = new SecurityCamera();

        hub.attachDevice(lights);
        hub.attachDevice(thermostat);
        hub.attachDevice(locks);
        hub.attachDevice(camera);
    }

    // Periodic updates for time and device status
    public void startSystemUpdates() {
        initializeDevices();

        // IMMEDIATE SYNC: Update the UI with the Model's state before the timer starts
        Platform.runLater(() -> {
            // Sync the Header components immediately
            view.updateTime(hub.getCurrentTime());
            view.updateSecurity(hub.isSecurityArmed());

            // Sync the Device Cards immediately
            updateDeviceStatuses();

            System.out.println("[System Log] Initial UI sync complete.");
        });

        // Periodic updates continue as normal every 1 second
        Timeline updateTimeline = new Timeline(new KeyFrame(Duration.seconds(1), event -> {
            updateSystemInfo();
            updateDeviceStatuses();
        }));
        updateTimeline.setCycleCount(Timeline.INDEFINITE);
        updateTimeline.play();
    }

    private void updateDeviceStatuses() {
        Platform.runLater(() -> {
            // Update lights status
            if (hub.getDevices().contains(lights)) {
                view.updateLightsStatus(lights.isOn(), lights.getBrightness(), lights.getColor());
            }

            // Update thermostat status
            if (hub.getDevices().contains(thermostat)) {
                view.updateThermostatStatus(thermostat.getTargetTemp(), thermostat.getCurrentMode());
            }

            // Update locks status
            if (hub.getDevices().contains(locks)) {
                view.updateLocksStatus(locks.isLocked());
            }

            // Update camera status
            if (hub.getDevices().contains(camera)) {
                view.updateCameraStatus(camera.isRecording());
            }
        });
    }

    private void updateSystemInfo() {
        Platform.runLater(() -> {
            hub.syncSystemTime(); // Sync time in the model
            view.updateTime(hub.getCurrentTime()); // Update UI time
            view.updateSecurity(hub.isSecurityArmed()); // Update UI security status
        });
    }

    // Modes that use Facade pattern
    public void activateGoodNightMode() {
        facade.activateGoodNightMode();
    }

    public void activateWelcomeHomeMode() {
        facade.activateWelcomeHome();
    }

    public void activateMovieMode() {
        facade.activateMovieMode();
    }

    public void activateAwayMode() {
        facade.activateAwayMode();
    }

    public void addDevice(String name) {
        switch (name) {
            case "Lights" -> { hub.attachDevice(lights); view.showDeviceCard("lights"); }
            case "Thermostat" -> { hub.attachDevice(thermostat); view.showDeviceCard("thermostat"); }
            case "Door Locks" -> { hub.attachDevice(locks); view.showDeviceCard("locks"); }
            case "Camera" -> { hub.attachDevice(camera); view.showDeviceCard("camera"); }
        }
        view.setDeviceButtonEnabled(name, true);
    }

    public void removeDevice(String name) {
        switch (name) {
            case "Lights" -> { hub.removeDevice(lights); view.hideDeviceCard("lights"); }
            case "Thermostat" -> { hub.removeDevice(thermostat); view.hideDeviceCard("thermostat"); }
            case "Door Locks" -> { hub.removeDevice(locks); view.hideDeviceCard("locks"); }
            case "Camera" -> { hub.removeDevice(camera); view.hideDeviceCard("camera"); }
        }
        view.setDeviceButtonEnabled(name, false);
    }

    public void toggleManagementPanel() {
        view.toggleSidebar();
    }

    // Methods to open device windows
    public void openLightsWindow() {
        new com.smarthome.view.LightsView().show();
    }

    public void openThermostatWindow() {
        new com.smarthome.view.ThermostatView().show();
    }

    public void openLocksWindow() {
        new com.smarthome.view.DoorLocksView().show();
    }

    public void openCameraWindow() {
        new com.smarthome.view.CameraView().show();
    }

    // Observer pattern - receive updates from the hub
    @Override
    public void update(String message) {
        Platform.runLater(() -> {
            System.out.println("[System Log] " + message);
            view.updateStatus(message);
        });
    }
}
