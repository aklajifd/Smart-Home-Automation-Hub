// Daniel Fijalka
// CMSC-5633
// Final Project

package com.smarthome.controller;

import com.smarthome.model.SmartHomeHub;
import com.smarthome.model.devices.DoorLocks;
import com.smarthome.view.DoorLocksView;
import javafx.application.Platform;

public class DoorLocksController {
    private final DoorLocksView view;
    private final SmartHomeHub hub;
    private final DoorLocks locks;

    public DoorLocksController(DoorLocksView view) {
        this.view = view;
        this.hub = SmartHomeHub.getInstance();
        this.locks = hub.getDevice(DoorLocks.class);

        if (locks == null) {
            System.err.println("ERROR: DoorLocks device not found!");
        }
    }

    public void initializeFromModel() {
        if (locks != null) {
            Platform.runLater(() -> view.updateLockStatus(locks.isLocked()));
        }
    }

    public void toggleLock() {
        if (locks != null) {
            if (locks.isLocked()) {
                unlock();
            } else {
                lock();
            }
        }
    }

    public void lock() {
        if (locks != null) {
            locks.lock();
            hub.setSecurityMode(true);
            updateView();
            view.updateLastAction("Locked");
        }
    }

    public void unlock() {
        if (locks != null) {
            locks.unlock();
            hub.setSecurityMode(false);
            updateView();
            view.updateLastAction("Unlocked");
        }
    }

    private void updateView() {
        if (locks != null) {
            Platform.runLater(() -> view.updateLockStatus(locks.isLocked()));
        }
    }
}
