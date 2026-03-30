// Daniel Fijalka
// CMSC-5633
// Final Project

package com.smarthome.model.devices;
import com.smarthome.model.SystemEvent;

public class SecurityCamera implements IDevice {
    private boolean isRecording;
    private long startTimeMillis = 0;

    public SecurityCamera() {
        this.isRecording = false;
    }

    @Override
    public void update(SystemEvent event) {
        switch(event) {
            case SECURITY_ARMED -> startRecording();
            case SECURITY_DISARMED -> stopRecording();
            case MOTION_DETECTED -> {
                if (!isRecording) {
                    startRecording();
                }
            }
        }
    }

    public void startRecording() {
        if (!isRecording) {
            this.isRecording = true;
            this.startTimeMillis = System.currentTimeMillis();
            System.out.println("[SecurityCamera] Started recording");

        }
    }

    public void stopRecording() {
        this.isRecording = false;
        this.startTimeMillis = 0;
        System.out.println("[SecurityCamera] Stopped recording");
    }

    public long getElapsedTimeSeconds() {
        if (!isRecording) return 0;
        return (System.currentTimeMillis() - startTimeMillis) / 1000;
    }

    public boolean isRecording() {
        return isRecording;
    }
}
