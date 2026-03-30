// Daniel Fijalka
// CMSC-5633
// Final Project

package com.smarthome.view;

import com.smarthome.controller.DoorLocksController;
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

public class DoorLocksView {
    private final Stage stage;
    private final DoorLocksController controller;

    private Label statusLabel, lockIconLabel, lastActionLabel;
    private Button lockToggleButton;

    public DoorLocksView() {
        this.stage = new Stage();
        this.controller = new DoorLocksController(this);
        createUI();
    }

    private void createUI() {
        VBox mainLayout = new VBox(30);
        mainLayout.setPadding(new Insets(40));
        mainLayout.setAlignment(Pos.CENTER);
        mainLayout.setStyle("-fx-background-color: #1e1e1e;");

        Label titleLabel = new Label("🔒 DOOR LOCKS");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white;");

        statusLabel = new Label("Status: Locked");
        statusLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #00ff00;");

        VBox lockDisplayBox = new VBox(15);
        lockDisplayBox.setAlignment(Pos.CENTER);
        lockDisplayBox.getStyleClass().add("display-box");
        lockDisplayBox.setPadding(new Insets(40));

        lockIconLabel = new Label("🔒");
        lockIconLabel.setStyle("-fx-font-size: 80px;");
        lockIconLabel.getStyleClass().add("icon-glow-on");

        lockDisplayBox.getChildren().addAll(lockIconLabel);

        lockToggleButton = new Button("🔓 UNLOCK");
        lockToggleButton.setStyle(
            "-fx-font-size: 18px; " +
            "-fx-font-weight: bold; " +
            "-fx-min-width: 250px; " +
            "-fx-min-height: 60px; " +
            "-fx-background-color: #ff9900; " +
            "-fx-text-fill: white; " +
            "-fx-background-radius: 10; " +
            "-fx-cursor: hand;"
        );

        lockToggleButton.setOnAction(e -> controller.toggleLock());

        lastActionLabel = new Label("Last action: System start");
        lastActionLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #aaaaaa;");

        mainLayout.getChildren().addAll(
                titleLabel,
                statusLabel,
                new Separator(),
                lockDisplayBox,
                lockToggleButton,
                lastActionLabel
        );

        // Set scene
        Scene scene = new Scene(mainLayout, 400, 550);
        try {
            scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/styles.css")).toExternalForm());
        } catch (Exception ignored) {}

        stage.setScene(scene);
        stage.setTitle("Door Locks Control");
        controller.initializeFromModel();
    }

    public void updateLockStatus(boolean isLocked) {
        Platform.runLater(() -> {
            if (isLocked) {
                lockIconLabel.setText("🔒");
                lockIconLabel.getStyleClass().setAll("icon-glow-on");
                statusLabel.setText("Status: Locked");
                statusLabel.getStyleClass().setAll("status-label-on");
                lockToggleButton.setText("🔓 UNLOCK");
                lockToggleButton.setStyle("-fx-background-color: #ff9900; -fx-text-fill: white; -fx-font-weight: bold; -fx-min-width: 250px; -fx-min-height: 60px; -fx-background-radius: 10;");
            } else {
                lockIconLabel.setText("🔓");
                lockIconLabel.getStyleClass().setAll("icon-glow-off");
                statusLabel.setText("Status: Unlocked");
                statusLabel.getStyleClass().setAll("status-label-off");
                lockToggleButton.setText("🔒 LOCK");
                lockToggleButton.setStyle("-fx-background-color: #00cc00; -fx-text-fill: white; -fx-font-weight: bold; -fx-min-width: 250px; -fx-min-height: 60px; -fx-background-radius: 10;");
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

    public void show() {
        Parent root = stage.getScene().getRoot();
        root.setOpacity(0);
        stage.show();
        FadeTransition fadeIn = new FadeTransition(Duration.millis(300), root);
        fadeIn.setFromValue(0); fadeIn.setToValue(1); fadeIn.play();
    }
}
