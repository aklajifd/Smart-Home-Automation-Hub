// Daniel Fijalka
// CMSC-5633
// Final Project
//
// Facade class to simplify the interface for the UI

package com.smarthome.model;
import com.smarthome.model.devices.*;

public class SmartHomeFacade {
    private final SmartHomeHub hub;

    public SmartHomeFacade() {
        this.hub = SmartHomeHub.getInstance();
    }

    // Turn off lights, lock doors, arm security, start camera recording
    public void activateGoodNightMode() {
        hub.notifyDevices(SystemEvent.PRESET_NIGHT);
        hub.setSecurityMode(true);
    }

    // Unlock door, turn on lights, disarm security
    public void activateWelcomeHome() {
        hub.notifyDevices(SystemEvent.PRESET_WELCOME);
        hub.setSecurityMode(false);
    }

    // Dim lights, lock doors, set comfortable temperature
    public void activateMovieMode() {
        hub.notifyDevices(SystemEvent.PRESET_MOVIE);

        Thermostat thermostat = hub.getDevice(Thermostat.class);
        if (thermostat != null) {
            hub.setTemperature(thermostat.getTargetTemp());
        }
    }

    // Turn off lights, lock doors, arm security
    public void activateAwayMode() {
        hub.notifyDevices(SystemEvent.PRESET_AWAY);
        hub.setSecurityMode(true);
    }
}
