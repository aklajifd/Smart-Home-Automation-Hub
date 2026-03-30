// Daniel Fijalka
// CMSC-5633
// Final Project

package com.smarthome.model.devices;
import com.smarthome.model.SystemEvent;

public class DoorLocks implements IDevice {
    private boolean isLocked;

    public DoorLocks() {
        this.isLocked = true;
    }

    @Override
    public void update(SystemEvent event) {
        switch(event) {
            case SECURITY_ARMED, PRESET_AWAY, PRESET_NIGHT -> lock();
            case SECURITY_DISARMED, PRESET_WELCOME -> unlock();
            case MOTION_DETECTED -> {
                if (!isLocked) {
                    System.out.println("[DoorLocks] WARNING: Motion detected!");
                }
            }
        }
    }

    public void lock() {
        this.isLocked = true;
    }

    public void unlock() {
        this.isLocked = false;
    }

    public boolean isLocked() {
        return isLocked;
    }
}
