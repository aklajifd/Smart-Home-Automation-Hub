// Daniel Fijalka
// CMSC-5633
// Final Project
//
// Main Dashboard View for central control for app

package com.smarthome.view;

import com.smarthome.controller.MainDashboardController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.util.Objects;

public class MainDashboardView {
    private final Stage stage;
    private final MainDashboardController controller;
    private Label timeLabel, securityLabel, statusLabel;
    private Label lightsStatusLabel, thermostatStatusLabel, locksStatusLabel, cameraStatusLabel;
    private Button lightsBtn, thermostatBtn, locksBtn, cameraBtn;
    private VBox lightsCard, thermostatCard, locksCard, cameraCard, managementSidebar;
    private GridPane deviceGrid;

    public MainDashboardView(Stage stage) {
        this.stage = stage;
        this.controller = new MainDashboardController(this);
    }

    public void show() {
        // Main layout
        BorderPane mainLayout = new BorderPane();
        mainLayout.setStyle("-fx-background-color: #1e1e1e;");

        // Top: Header with system info
        mainLayout.setTop(createHeader());

        // Center: Device Grid + Sidebar
        deviceGrid = createDeviceStatusGrid();
        managementSidebar = createManagementSidebar();

        HBox contentArea = new HBox(deviceGrid, managementSidebar);
        HBox.setHgrow(deviceGrid, Priority.ALWAYS);
        mainLayout.setCenter(contentArea);

        // Right: Control Buttons
        mainLayout.setRight(createDeviceControlButtons());

        // Bottom: Mode Buttons
        mainLayout.setBottom(createBottomSection());

        // Create scene
        Scene scene = new Scene(mainLayout, 1100, 700);
        try {
            scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/styles.css")).toExternalForm());
        } catch (Exception ignored) {}

        stage.setTitle("Smart Home Control System");
        stage.setScene(scene);
        stage.show();
        controller.startSystemUpdates();
    }

    private VBox createHeader() {
        VBox header = new VBox(10);
        header.setPadding(new Insets(20));
        header.setAlignment(Pos.CENTER);
        header.setStyle("-fx-background-color: #2d2d2d;");

        Label titleLabel = new Label("🏠 SMART HOME CONTROL SYSTEM");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white;");

        HBox systemInfo = new HBox(40);
        systemInfo.setAlignment(Pos.CENTER);

        timeLabel = new Label("⏰ Time: --:--:--");
        securityLabel = new Label("🔒 Security: DISARMED");

        String infoStyle = "-fx-font-size: 14px; -fx-text-fill: #00ff00;";
        timeLabel.setStyle(infoStyle);
        securityLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #ffaa00;");

        systemInfo.getChildren().addAll(timeLabel, securityLabel);
        header.getChildren().addAll(titleLabel, systemInfo);
        return header;
    }

    private GridPane createDeviceStatusGrid() {
        GridPane grid = new GridPane();
        grid.setHgap(20);
        grid.setVgap(20);
        grid.setPadding(new Insets(30));
        grid.setAlignment(Pos.CENTER);

        // Lights Status Card
        lightsCard = createDeviceCard("💡 LIGHTS", "Off");
        lightsStatusLabel = (Label) ((VBox) lightsCard.getChildren().get(1)).getChildren().getFirst();
        grid.add(lightsCard, 0, 0);

        // Thermostat Status Card
        thermostatCard = createDeviceCard("🌡 THERMOSTAT", "70°F - Auto");
        thermostatStatusLabel = (Label) ((VBox) thermostatCard.getChildren().get(1)).getChildren().getFirst();
        grid.add(thermostatCard, 1, 0);

        // Door Locks Status Card
        locksCard = createDeviceCard("🔒 DOOR LOCKS", "Locked");
        locksStatusLabel = (Label) ((VBox) locksCard.getChildren().get(1)).getChildren().getFirst();
        grid.add(locksCard, 0, 1);

        // Security Camera Status Card
        cameraCard = createDeviceCard("📹 CAMERA", "Idle");
        cameraStatusLabel = (Label) ((VBox) cameraCard.getChildren().get(1)).getChildren().getFirst();
        grid.add(cameraCard, 1, 1);

        return grid;
    }

    private VBox createDeviceCard(String title, String status) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(20));
        card.setAlignment(Pos.CENTER);

        card.getStyleClass().add("device-card");
        card.setPrefSize(220, 140);

        Label titleLabel = new Label(title);
        titleLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: white;");

        VBox statusBox = new VBox(5);
        statusBox.setAlignment(Pos.CENTER);

        Label sLabel = new Label(status);
        sLabel.getStyleClass().add("status-label-on");

        statusBox.getChildren().add(sLabel);
        card.getChildren().addAll(titleLabel, statusBox);
        return card;
    }

    private VBox createDeviceControlButtons() {
        VBox controls = new VBox(15);
        controls.setPadding(new Insets(30, 20, 30, 20));
        controls.setAlignment(Pos.TOP_CENTER);
        controls.setStyle("-fx-background-color: #2d2d2d;");

        controls.getChildren().add(new Label("CONTROLS") {{ setStyle("-fx-text-fill: white; -fx-font-weight: bold"); }});

        lightsBtn = createControlButton("💡 Lights");
        lightsBtn.setOnAction(e -> controller.openLightsWindow());

        thermostatBtn = createControlButton("🌡 Thermostat");
        thermostatBtn.setOnAction(e -> controller.openThermostatWindow());

        locksBtn = createControlButton("🔒 Door Locks");
        locksBtn.setOnAction(e -> controller.openLocksWindow());

        cameraBtn = createControlButton("📹 Camera");
        cameraBtn.setOnAction(e -> controller.openCameraWindow());

        // Inline Sidebar Toggle
        Button manageBtn = createManageButton();
        manageBtn.setOnAction(e -> controller.toggleManagementPanel());

        controls.getChildren().addAll(
            lightsBtn,
            thermostatBtn,
            locksBtn,
            cameraBtn,
            new Separator(),
            manageBtn
        );

        return controls;
    }

    private VBox createManagementSidebar() {
        VBox sidebar = new VBox(20);
        sidebar.setPadding(new Insets(30, 20, 30, 20));
        sidebar.setPrefWidth(280);
        sidebar.setStyle("-fx-background-color: #252525; -fx-border-color: #333333; -fx-border-width: 0 0 0 1;");

        sidebar.setVisible(false);
        sidebar.setManaged(false);

        Label title = new Label("SYSTEM DEVICES");
        title.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 16px;");
        sidebar.getChildren().add(title);

        // Create row for each device type
        String[] deviceTypes = {"Lights", "Thermostat", "Door Locks", "Camera"};
        for (String type : deviceTypes) {
            sidebar.getChildren().add(createManagementRow(type));
        }

        return sidebar;
    }

    private HBox createManagementRow(String name) {
        HBox row = new HBox(10);
        row.setAlignment(Pos.CENTER_LEFT);
        Label label = new Label(name) {{ setStyle("-fx-text-fill: #aaaaaa; -fx-min-width: 100px;"); }};

        Button add = new Button("+") {{ setStyle("-fx-background-color: #00cc00; -fx-text-fill: white;"); }};
        add.setOnAction(e -> controller.addDevice(name));

        Button sub = new Button("-") {{ setStyle("-fx-background-color: #cc0000; -fx-text-fill: white;"); }};
        sub.setOnAction(e -> controller.removeDevice(name));

        row.getChildren().addAll(label, add, sub);
        return row;
    }

    private VBox createBottomSection() {
        VBox bottom = new VBox(15);
        bottom.setPadding(new Insets(20));
        bottom.setAlignment(Pos.CENTER);
        bottom.setStyle("-fx-background-color: #2d2d2d;");

        HBox modes = new HBox(15);
        modes.setAlignment(Pos.CENTER);

        Button goodNightBtn = createModeButton("🌙 Good Night");
        goodNightBtn.setOnAction(e -> controller.activateGoodNightMode());

        Button welcomeHomeBtn = createModeButton("🏡 Welcome Home");
        welcomeHomeBtn.setOnAction(e -> controller.activateWelcomeHomeMode());

        Button movieModeBtn = createModeButton("🎬 Movie");
        movieModeBtn.setOnAction(e -> controller.activateMovieMode());

        Button awayModeBtn = createModeButton("✈ Away");
        awayModeBtn.setOnAction(e -> controller.activateAwayMode());

        modes.getChildren().addAll(goodNightBtn, welcomeHomeBtn, movieModeBtn, awayModeBtn);

        statusLabel = new Label("System Ready");
        statusLabel.setStyle("-fx-text-fill: #00ff00;");
        statusLabel.setVisible(false);

        bottom.getChildren().addAll(new Label("MODES") {{ setStyle("-fx-text-fill: white; -fx-font-weight: bold;"); }}, modes, statusLabel);
        return bottom;
    }

    public void toggleSidebar() {
        boolean isVisible = managementSidebar.isVisible();
        managementSidebar.setVisible(!isVisible);
        managementSidebar.setManaged(!isVisible);
    }

    private Button createControlButton(String text) {
        Button btn = new Button(text);
        btn.setStyle("-fx-font-size: 12px; -fx-min-width: 140px; -fx-background-color: #3a3a3a; " +
            "-fx-text-fill: white; -fx-padding: 10px; -fx-background-radius: 5;");
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-font-size: 12px; -fx-min-width: 140px; " +
            "-fx-background-color: #4a4a4a; -fx-text-fill: white; -fx-padding: 10px; -fx-background-radius: 5;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-font-size: 12px; -fx-min-width: 140px; " +
            "-fx-background-color: #3a3a3a; -fx-text-fill: white; -fx-padding: 10px; -fx-background-radius: 5;"));
        return btn;
    }

    private Button createManageButton() {
        Button btn = new Button("⚙ Manage Devices");
        btn.setStyle("-fx-font-size: 11px; -fx-min-width: 140px; -fx-background-color: #cc6600; " +
            "-fx-text-fill: white; -fx-padding: 8px; -fx-background-radius: 5;");
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-font-size: 11px; -fx-min-width: 140px; " +
            "-fx-background-color: #dd7700; -fx-text-fill: white; -fx-padding: 8px; -fx-background-radius: 5;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-font-size: 11px; -fx-min-width: 140px; " +
            "-fx-background-color: #cc6600; -fx-text-fill: white; -fx-padding: 8px; -fx-background-radius: 5;"));
        return btn;
    }

    private Button createModeButton(String text) {
        Button btn = new Button(text);
        btn.setStyle("-fx-font-size: 13px; -fx-min-width: 150px; -fx-background-color: #0066cc; " +
            "-fx-text-fill: white; -fx-padding: 12px; -fx-background-radius: 5; -fx-font-weight: bold;");
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-font-size: 13px; -fx-min-width: 150px; " +
            "-fx-background-color: #0077ee; -fx-text-fill: white; -fx-padding: 12px; -fx-background-radius: 5; -fx-font-weight: bold;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-font-size: 13px; -fx-min-width: 150px; " +
            "-fx-background-color: #0066cc; -fx-text-fill: white; -fx-padding: 12px; -fx-background-radius: 5; -fx-font-weight: bold;"));
        return btn;
    }

    // This ensures the Controller can tell the View to show a specific card
    public void showDeviceCard(String deviceType) {
        switch (deviceType.toLowerCase()) {
            case "lights" -> {
                if (!deviceGrid.getChildren().contains(lightsCard)) {
                    deviceGrid.add(lightsCard, 0, 0); // (column, row)
                }
            }
            case "thermostat" -> {
                if (!deviceGrid.getChildren().contains(thermostatCard)) {
                    deviceGrid.add(thermostatCard, 1, 0);
                }
            }
            case "locks" -> {
                if (!deviceGrid.getChildren().contains(locksCard)) {
                    deviceGrid.add(locksCard, 0, 1);
                }
            }
            case "camera" -> {
                if (!deviceGrid.getChildren().contains(cameraCard)) {
                    deviceGrid.add(cameraCard, 1, 1);
                }
            }
        }
    }

    public void hideDeviceCard(String deviceType) {
        switch (deviceType.toLowerCase()) {
            case "lights" -> deviceGrid.getChildren().remove(lightsCard);
            case "thermostat" -> deviceGrid.getChildren().remove(thermostatCard);
            case "locks" -> deviceGrid.getChildren().remove(locksCard);
            case "camera" -> deviceGrid.getChildren().remove(cameraCard);
        }
    }

    public void setDeviceButtonEnabled(String deviceType, boolean enabled) {
        javafx.application.Platform.runLater(() -> {
            switch (deviceType.toLowerCase()) {
                case "lights" -> lightsBtn.setDisable(!enabled);
                case "thermostat" -> thermostatBtn.setDisable(!enabled);
                case "door locks" -> locksBtn.setDisable(!enabled);
                case "camera" -> cameraBtn.setDisable(!enabled);
            }
        });
    }

    // Update methods called by controller
    public void updateTime(String time) {
        timeLabel.setText("⏰ Time: " + time);
    }

    public void updateSecurity(boolean armed) {
        String status = armed ? "ARMED" : "DISARMED";
        String color = armed ? "#ff0000" : "#ffaa00";
        securityLabel.setText("🔒 Security: " + status);
        securityLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: " + color + ";");
    }

    public void updateStatus(String message) {
        statusLabel.setText(message);
    }

    public void updateLightsStatus(boolean isOn, int brightness, String color) {
        String status = isOn ? "On - " + brightness + "% - " + color : "Off";
        lightsStatusLabel.setText(status);

        // Toggle the glow class on the card's icon label
        if (isOn) {
            lightsStatusLabel.getStyleClass().removeAll("icon-glow-off");
            lightsStatusLabel.getStyleClass().add("icon-glow-on");
        } else {
            lightsStatusLabel.getStyleClass().removeAll("icon-glow-on");
            lightsStatusLabel.getStyleClass().add("icon-glow-off");
        }
    }

    public void updateThermostatStatus(float temp, String mode) {
        thermostatStatusLabel.setText(temp + "°F - " + mode);

        if (mode.equalsIgnoreCase("Heat")) {
            thermostatStatusLabel.setStyle("-fx-text-fill: #ff4444;"); // Red for Heat
        } else if (mode.equalsIgnoreCase("Cool")) {
            thermostatStatusLabel.setStyle("-fx-text-fill: #4444ff;"); // Blue for Cool
        } else {
            thermostatStatusLabel.setStyle("-fx-text-fill: #00ff00;"); // Green for Auto/Idle
        }
    }

    public void updateLocksStatus(boolean locked) {
        locksStatusLabel.setText(locked ? "Locked" : "Unlocked");
    }

    public void updateCameraStatus(boolean recording) {
        cameraStatusLabel.setText(recording ? "Recording" : "Idle");
    }
}
