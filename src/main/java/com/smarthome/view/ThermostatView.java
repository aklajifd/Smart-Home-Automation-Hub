// Daniel Fijalka
// CMSC-5633
// Final Project

package com.smarthome.view;

import com.smarthome.controller.ThermostatController;
import javafx.animation.FadeTransition;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.util.Objects;

public class ThermostatView {
    private final Stage stage;
    private final ThermostatController controller;

    private Label statusLabel, tempDisplayLabel, tempValueLabel;
    private Slider tempSlider;
    private ComboBox<String> modeComboBox;

    public ThermostatView() {
        this.stage = new Stage();
        this.controller = new ThermostatController(this);
        createUI();
    }

    private void createUI() {
        VBox mainLayout = new VBox(20);
        mainLayout.setPadding(new Insets(30));
        mainLayout.setAlignment(Pos.TOP_CENTER);
        mainLayout.setStyle("-fx-background-color: #1e1e1e");

        Label titleLabel = new Label("🌡 THERMOSTAT CONTROL");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white;");

        statusLabel = new Label("Current: 70°F - Auto");
        statusLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #00ff00;");

        VBox tempDisplayBox = new VBox(10);
        tempDisplayBox.setAlignment(Pos.CENTER);
        tempDisplayBox.getStyleClass().add("display-box");
        tempDisplayBox.setPadding(new Insets(30));

        Label setPointLabel = new Label("SET TEMPERATURE");
        setPointLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #aaaaaa;");

        tempDisplayLabel = new Label("70°F");
        tempDisplayLabel.setStyle("-fx-font-size: 48px; -fx-font-weight: bold;");
        tempDisplayLabel.getStyleClass().add("status-label-on");

        tempDisplayBox.getChildren().addAll(setPointLabel, tempDisplayLabel);

        VBox tempSliderBox = new VBox(10);
        tempSliderBox.setAlignment(Pos.CENTER);

        Label sliderLabel = new Label("Adjust Temperature:");
        sliderLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: white;");

        HBox sliderBox = new HBox(15);
        sliderBox.setAlignment(Pos.CENTER);

        Label minLabel = new Label("60°F");
        minLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #aaaaaa;");

        tempSlider = new Slider(60, 85, 70);
        tempSlider.setShowTickLabels(false);
        tempSlider.setShowTickMarks(true);
        tempSlider.setMajorTickUnit(5);
        tempSlider.setMinorTickCount(1);
        tempSlider.setPrefWidth(300);
        tempSlider.setStyle("-fx-control-inner-background: #3a3a3a;");

        Label maxLabel = new Label("85°F");
        maxLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #aaaaaa;");

        tempValueLabel = new Label("70°F");
        tempValueLabel.setStyle("-fx-font-size: 18px; -fx-text-fill: #00ff00; -fx-min-width: 60px;");

        tempSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            int value = newVal.intValue();
            tempValueLabel.setText(value + "°F");
            tempDisplayLabel.setText(value + "°F");
            controller.setTemperature(value);
        });

        sliderBox.getChildren().addAll(minLabel, tempSlider, maxLabel);
        tempSliderBox.getChildren().addAll(sliderLabel, sliderBox, tempValueLabel);

        VBox modeBox = new VBox(10);
        modeBox.setAlignment(Pos.CENTER);

        Label modeLabel = new Label("Operating Mode:");
        modeLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: white;");

        modeComboBox = new ComboBox<>();
        modeComboBox.getItems().addAll("Auto", "Heat", "Cool", "Off");
        modeComboBox.setValue("Auto");
        modeComboBox.setStyle("-fx-font-size: 14px; -fx-min-width: 200px;");
        modeComboBox.setOnAction(e -> controller.setMode(modeComboBox.getValue()));

        modeBox.getChildren().addAll(modeLabel, modeComboBox);

        HBox presetButtons = new HBox(15);
        presetButtons.setAlignment(Pos.CENTER);
        presetButtons.getChildren().addAll(
                createPresetButton("😊 Comfortable"),
                createPresetButton("🌱 Eco Mode"),
                createPresetButton("✈ Away")
        );

        mainLayout.getChildren().addAll(
                titleLabel,
                statusLabel,
                new Separator(),
                tempDisplayBox,
                tempSliderBox,
                modeBox,
                new Label("PRESETS") {{ setStyle("-fx-text-fill: white; -fx-font-weight: bold;"); }},
                presetButtons
        );

        // Create scene
        Scene scene = new Scene(mainLayout, 550, 700);
        try {
            scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/styles.css")).toExternalForm());
        } catch (Exception ignored) {}
        stage.setScene(scene);
        stage.setTitle("Thermostat Control");
        controller.initializeFromModel();
    }

    private Button createPresetButton(String text) {
        Button btn = new Button(text);
        btn.getStyleClass().add("preset-button");
        btn.setOnAction(e -> {
            if (text.contains("Comfortable")) controller.setComfortablePreset();
            else if (text.contains("Eco")) controller.setEcoPreset();
            else controller.setAwayPreset();
        });
        return btn;
    }

    public void updateStatus(float temp, String mode) {
        Platform.runLater(() -> {
            statusLabel.setText("Current: " + (int)temp + "°F - " + mode);
            tempDisplayLabel.getStyleClass().removeAll("status-heating", "status-cooling", "status-label-on");
            if (mode.equalsIgnoreCase("Heat")) tempDisplayLabel.getStyleClass().add("status-heating");
            else if (mode.equalsIgnoreCase("Cool")) tempDisplayLabel.getStyleClass().add("status-cooling");
            else tempDisplayLabel.getStyleClass().add("status-label-on");
        });
    }

    public void updateTemperature(float temp) {
        Platform.runLater(() -> {
            int tempInt = (int)temp;
            tempSlider.setValue(tempInt);
            tempValueLabel.setText(tempInt + "°F");
            tempDisplayLabel.setText(tempInt + "°F"); // Updates the large display
        });
    }

    public void updateMode(String mode) {
        Platform.runLater(() -> modeComboBox.setValue(mode));
    }

    public void show() {
        Parent root = stage.getScene().getRoot();
        root.setOpacity(0);
        stage.show();
        FadeTransition fadeIn = new FadeTransition(Duration.millis(300), root);
        fadeIn.setFromValue(0); fadeIn.setToValue(1); fadeIn.play();
    }
}
