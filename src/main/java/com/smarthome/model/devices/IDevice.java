// Daniel Fijalka
// CMSC-5633
// Final Project

package com.smarthome.model.devices;

import com.smarthome.model.SystemEvent;

public interface IDevice {
    void update(SystemEvent event);
}
