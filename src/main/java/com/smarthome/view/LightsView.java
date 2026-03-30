// Daniel Fijalka
// CMSC-5633
// Final Project

package com.smarthome.view;

import com.smarthome.controller.LightsController;
import javafx.animation.FadeTransition;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.util.Objects;

public class LightsView {
    private final Stage stage;
    private final LightsController controller;
    private Label statusLabel, brightnessValueLabel;
    private ToggleButton powerToggle;
    private Slider brightnessSlider;
    private ComboBox<String> colorComboBox;
    private Circle colorIndicator;
    private int currentBrightness = 100;
    private String currentColorName = "White";

    public LightsView() {
        this.stage = new Stage();
        this.controller = new LightsController(this);
        createUI();
    }

    private void createUI() {
        VBox mainLayout = new VBox(25);
        mainLayout.setPadding(new Insets(30));
        mainLayout.setAlignment(Pos.TOP_CENTER);
        mainLayout.setStyle("-fx-background-color: #1e1e1e;");

        // Header
        Label titleLabel = new Label("💡 LIGHTS CONTROL");
        titleLabel.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: white;");

        statusLabel = new Label("Status: Off");
        statusLabel.getStyleClass().add("status-label-off");

        // Main Controls Glass Box
        VBox controlsBox = new VBox(20);
        controlsBox.setPadding(new Insets(25));
        controlsBox.getStyleClass().add("display-box");

        // Power toggle
        HBox powerBox = new HBox(15);
        powerBox.setAlignment(Pos.CENTER);
        Label powerLabel = new Label("Power:");
        powerLabel.setStyle("-fx-text-fill: white;");

        powerToggle = new ToggleButton("OFF");
        powerToggle.setStyle("-fx-background-color: #ff3333; -fx-text-fill: white; -fx-min-width: 80px;");
        powerToggle.setOnAction(e -> {
            if (powerToggle.isSelected()) {
                controller.turnOn();
            } else {
                controller.turnOff();
            }
        });

        powerBox.getChildren().addAll(powerLabel, powerToggle);

        // Brightness control
        VBox brightnessBox = new VBox(10);
        brightnessBox.setAlignment(Pos.CENTER);
        brightnessSlider = new Slider(0, 100, 100);
        brightnessSlider.setPrefWidth(300);
        brightnessValueLabel = new Label("100%");
        brightnessValueLabel.setStyle("-fx-text-fill: #00ff00; -fx-font-size: 16px;");
        brightnessSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            currentBrightness = newVal.intValue();
            brightnessValueLabel.setText(currentBrightness + "%");
            controller.setBrightness(currentBrightness);
            updateColorIndicator(currentColorName);
        });
        brightnessBox.getChildren().addAll(new Label("Brightness") {{ setStyle("-fx-text-fill: white;"); }}, brightnessSlider, brightnessValueLabel);

        // Color selection with visual indicator
        HBox colorSelectionBox = new HBox(20);
        colorSelectionBox.setAlignment(Pos.CENTER);
        colorComboBox = new ComboBox<>();
        colorComboBox.getItems().addAll(
                "White",
                "Warm White",
                "Bright White",
                "Cool White",
                "Red",
                "Green",
                "Blue",
                "Yellow",
                "Purple",
                "Orange"
        );
        colorComboBox.setValue("White");
        colorComboBox.setOnAction(e -> {
            currentColorName = colorComboBox.getValue();
            controller.setColor(currentColorName);
            updateColorIndicator(currentColorName);
        });
        colorIndicator = new Circle(45);
        colorIndicator.setStroke(Color.DARKGRAY);
        colorIndicator.setStrokeWidth(3);
        colorSelectionBox.getChildren().addAll(colorComboBox, colorIndicator);

        controlsBox.getChildren().addAll(powerBox, new Separator(), brightnessBox, new Separator(), colorSelectionBox);

        // Preset options
        VBox presetsContainer = new VBox(15);
        presetsContainer.setAlignment(Pos.CENTER);
        HBox presetButtons = new HBox(12);
        presetButtons.setAlignment(Pos.CENTER);

        presetButtons.getChildren().addAll(
                createPresetButton("☀ Bright"),
                createPresetButton("🌙 Dim"),
                createPresetButton("🌃 Night"),
                createPresetButton("⚫ Off")
        );

        // Add to main layout
        mainLayout.getChildren().addAll(
                titleLabel,
                statusLabel,
                controlsBox,
                new Label("PRESETS") {{ setStyle("-fx-text-fill: white; -fx-font-weight: bold;"); }},
                presetButtons
        );

        // Create scene
        Scene scene = new Scene(mainLayout, 550, 750);
        try { scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/styles.css")).toExternalForm()); } catch (Exception ignored) {}
        stage.setScene(scene);
        stage.setTitle("Lights Control");
        controller.initializeFromModel();
    }

    private Button createPresetButton(String text) {
        Button btn = new Button(text);
        btn.getStyleClass().add("preset-button");
        btn.setOnAction(e -> {
            if (text.contains("Bright")) controller.setBrightPreset();
            else if (text.contains("Dim")) controller.setDimPreset();
            else if (text.contains("Night")) controller.setNightPreset();
            else controller.turnOff();
        });
        return btn;
    }

    // Update color indicator based on brightness and color selection
    private void updateColorIndicator(String colorName) {
        Color baseColor = switch (colorName) {
            case "Warm White" -> Color.rgb(255, 230, 180);
            case "Cool White" -> Color.rgb(200, 220, 255);
            case "Red" -> Color.RED;
            case "Green" -> Color.LIME;
            case "Blue" -> Color.DODGERBLUE;
            case "Yellow" -> Color.YELLOW;
            case "Purple" -> Color.PURPLE;
            case "Orange" -> Color.ORANGE;
            default -> Color.WHITE;
        };
        colorIndicator.setFill(baseColor.deriveColor(0, 1.0, currentBrightness / 100.0, 1.0));
    }

    // Update methods called by controller
    public void updateStatus(boolean isOn, int brightness, String color) {
        Platform.runLater(() -> {
            statusLabel.setText("Status: " + (isOn ? "On - " + brightness + "% - " + color : "Off"));
            statusLabel.getStyleClass().setAll(isOn ? "status-label-on" : "status-label-off");
        });
    }

    public void updatePowerToggle(boolean isOn) {
        Platform.runLater(() -> {
            powerToggle.setSelected(isOn);
            powerToggle.setText(isOn ? "ON" : "OFF");
            powerToggle.setStyle("-fx-background-color: " + (isOn ? "#00cc00;" : "#ff3333;") + "-fx-text-fill: white; -fx-min-width: 80px;");
        });
    }

    public void updateBrightness(int brightness) {
        Platform.runLater(() -> {
            brightnessSlider.setValue(brightness);
            brightnessValueLabel.setText(brightness + "%");
        });
    }

    public void updateColor(String color) {
        Platform.runLater(() -> {
            colorComboBox.setValue(color);
            updateColorIndicator(color);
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
