// Daniel Fijalka
// CMSC-5633
// Final Project
//
// Central hub that manages all smart home devices
// The 'Model' in the MVC architecture

package com.smarthome.model;

import com.smarthome.model.devices.*;
import java.util.ArrayList;
import java.util.List;

public class SmartHomeHub {
    private static SmartHomeHub instance;  // Singleton instance
    private final List<IDevice> devices = new ArrayList<>();
    private final List<IObserver> observers = new ArrayList<>();
    private String currentTime;
    private boolean isSecurityArmed = true;

    private SmartHomeHub() {
        this.currentTime = getCurrentSystemTime();
        System.out.println("SmartHomeHub initialized (Singleton)");
    }

    public static SmartHomeHub getInstance() {
        if (instance == null) {
            instance = new SmartHomeHub();
        }
        return instance;
    }

    public void attachDevice(IDevice device) {
        if (!devices.contains(device)) {
            devices.add(device);
            String deviceName = device.getClass().getSimpleName();
            notifyObservers("Device attached: " + deviceName);
        }
    }

    public void removeDevice(IDevice device) {
        if (devices.remove(device)) {
            String deviceName = device.getClass().getSimpleName();
            notifyObservers("Device removed: " + deviceName);
        }
    }

    public void notifyDevices(SystemEvent event) {
        // Single source of log truth
        notifyObservers("System Event: " + event.name());
        for (IDevice device : devices) {
            device.update(event);
        }
    }

    public void registerObserver(IObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    private void notifyObservers(String message) {
        for (IObserver observer : observers) {
            observer.update(message);
        }
    }

    public void setTemperature(float temp) {
        notifyObservers("Temperature set to: " + temp + "°F");
    }

    public void setSecurityMode(boolean armed) {
        this.isSecurityArmed = armed;
        notifyDevices(armed ? SystemEvent.SECURITY_ARMED : SystemEvent.SECURITY_DISARMED);
    }

    public void syncSystemTime() {
        this.currentTime = getCurrentSystemTime();
    }

    private String getCurrentSystemTime() {
        return java.time.LocalTime.now().format(
                java.time.format.DateTimeFormatter.ofPattern("HH:mm:ss")
        );
    }

    public String getCurrentTime() {
        return currentTime;
    }

    public boolean isSecurityArmed() {
        return isSecurityArmed;
    }

    public List<IDevice> getDevices() {
        return new ArrayList<>(devices);
    }

    public <T extends IDevice> T getDevice(Class<T> deviceClass) {
        for (IDevice device : devices) {
            if (deviceClass.isInstance(device)) {
                return deviceClass.cast(device);
            }
        }
        return null;
    }
}
