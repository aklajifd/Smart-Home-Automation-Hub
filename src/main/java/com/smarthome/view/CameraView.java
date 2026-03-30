// Daniel Fijalka
// CMSC-5633
// Final Project

package com.smarthome.view;

import com.smarthome.controller.CameraController;
import javafx.animation.FadeTransition;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.util.Objects;

public class CameraView {
    private final Stage stage;
    private final CameraController controller;
    private Label statusLabel, cameraIconLabel, recordingTimeLabel, lastActionLabel;
    private Button recordToggleButton;

    public CameraView() {
        this.stage = new Stage();
        this.controller = new CameraController(this);
        createUI();
    }

    private void createUI() {
        VBox mainLayout = new VBox(30);
        mainLayout.setPadding(new Insets(40));
        mainLayout.setAlignment(Pos.CENTER);
        mainLayout.setStyle("-fx-background-color: #1e1e1e;");

        Label titleLabel = new Label("📹 SECURITY CAMERA");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white;");

        statusLabel = new Label("Status: Idle");
        statusLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #aaaaaa;");

        VBox cameraDisplayBox = new VBox(15);
        cameraDisplayBox.setAlignment(Pos.CENTER);
        cameraDisplayBox.getStyleClass().add("display-box");
        cameraDisplayBox.setPadding(new Insets(40));

        cameraIconLabel = new Label("📹");
        cameraIconLabel.setStyle("-fx-font-size: 80px;");
        recordingTimeLabel = new Label("--:--:--");
        recordingTimeLabel.setStyle("-fx-font-size: 18px; -fx-text-fill: #aaaaaa;");

        cameraDisplayBox.getChildren().addAll(cameraIconLabel, recordingTimeLabel);

        recordToggleButton = new Button("🔴 START RECORDING");
        recordToggleButton.setStyle(
            "-fx-font-size: 18px; " +
            "-fx-font-weight: bold; " +
            "-fx-min-width: 280px; " +
            "-fx-min-height: 60px; " +
            "-fx-background-color: #cc0000; " +
            "-fx-text-fill: white; " +
            "-fx-background-radius: 10; " +
            "-fx-cursor: hand;"
        );

        recordToggleButton.setOnAction(e -> controller.toggleRecording());

        // Last Action
        lastActionLabel = new Label("Last action: System start");
        lastActionLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #aaaaaa;");

        mainLayout.getChildren().addAll(
                titleLabel,
                statusLabel,
                new Separator(),
                cameraDisplayBox,
                recordToggleButton,
                lastActionLabel
        );

        // Set scene
        Scene scene = new Scene(mainLayout, 400, 600);
        try {
            scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/styles.css")).toExternalForm());
        } catch (Exception ignored) {}

        stage.setScene(scene);
        stage.setTitle("Security Camera Control");
        controller.initializeFromModel();
    }

    public void updateRecordingStatus(boolean isRecording) {
        Platform.runLater(() -> {
            if (isRecording) {
                cameraIconLabel.setText("🔴");
                cameraIconLabel.getStyleClass().setAll("icon-glow-on");
                statusLabel.setText("Status: Recording");
                statusLabel.setStyle("-fx-text-fill: #ff0000;");
                recordToggleButton.setText("⚫ STOP RECORDING");
                recordToggleButton.setStyle("-fx-background-color: #444444; -fx-text-fill: white; -fx-font-weight: bold; -fx-min-width: 280px; -fx-min-height: 60px; -fx-background-radius: 10;");
            } else {
                cameraIconLabel.setText("📹");
                cameraIconLabel.getStyleClass().setAll("icon-glow-off");
                statusLabel.setText("Status: Idle");
                statusLabel.setStyle("-fx-text-fill: #aaaaaa;");
                recordToggleButton.setText("🔴 START RECORDING");
                recordToggleButton.setStyle("-fx-background-color: #cc0000; -fx-text-fill: white; -fx-font-weight: bold; -fx-min-width: 280px; -fx-min-height: 60px; -fx-background-radius: 10;");
            }
        });
    }

    public void updateLastAction(String action) {
        Platform.runLater(() -> {
            String timestamp = java.time.LocalTime.now().format(
                    java.time.format.DateTimeFormatter.ofPattern("HH:mm:ss")
            );
            lastActionLabel.setText("Last action: " + action + " at " + timestamp);
        });
    }

    public void updateRecordingTime(String time) {
        Platform.runLater(() -> recordingTimeLabel.setText(time));
    }

    public void show() {
        Parent root = stage.getScene().getRoot();
        root.setOpacity(0);
        stage.show();
        FadeTransition fadeIn = new FadeTransition(Duration.millis(300), root);
        fadeIn.setFromValue(0); fadeIn.setToValue(1); fadeIn.play();
    }
}
