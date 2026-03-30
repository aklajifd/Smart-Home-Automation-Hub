// Daniel Fijalka
// CMSC-5633
// Final Project

package com.smarthome.controller;

import com.smarthome.model.SmartHomeHub;
import com.smarthome.model.devices.SecurityCamera;
import com.smarthome.view.CameraView;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.util.Duration;

public class CameraController {
    private final CameraView view;
    private final SecurityCamera camera;
    private Timeline recordingTimer;
    private int recordingSeconds = 0;

    public CameraController(CameraView view) {
        this.view = view;
        SmartHomeHub hub = SmartHomeHub.getInstance();
        this.camera = hub.getDevice(SecurityCamera.class);
    }

    public void initializeFromModel() {
        if (camera != null) {
            Platform.runLater(() -> {
                view.updateRecordingStatus(camera.isRecording());
                if (camera.isRecording()) {
                    // Sync timer with existing model start time
                    this.recordingSeconds = (int) camera.getElapsedTimeSeconds();
                    startRecordingTimer();
                }
            });
        }
    }

    public void toggleRecording() {
        if (camera != null) {
            if (camera.isRecording()) {
                stopRecording();
            } else {
                startRecording();
            }
        }
    }

    public void startRecording() {
        if (camera != null) {
            camera.startRecording();
            recordingSeconds = (int) camera.getElapsedTimeSeconds();
            startRecordingTimer();
            view.updateRecordingStatus(true);
            view.updateLastAction("Started recording");
        }
    }

    public void stopRecording() {
        if (camera != null) {
            camera.stopRecording();
            if (recordingTimer != null) {
                recordingTimer.stop();
            }
            recordingSeconds = 0;
            view.updateRecordingStatus(false);
            view.updateRecordingTime("--:--:--");
            view.updateLastAction("Stopped recording");
        }
    }

    private void startRecordingTimer() {
        if (recordingTimer != null) recordingTimer.stop();
        recordingTimer = new Timeline(new KeyFrame(Duration.seconds(1), event -> {
            recordingSeconds++;
            updateRecordingTime();
        }));
        recordingTimer.setCycleCount(Timeline.INDEFINITE);
        recordingTimer.play();
    }

    private void updateRecordingTime() {
        String timeString = String.format("%02d:%02d:%02d", recordingSeconds/3600, (recordingSeconds % 3600) / 60, recordingSeconds % 60);
        Platform.runLater(() -> view.updateRecordingTime(timeString));
    }
}
