// Daniel Fijalka
// CMSC-5633
// Final Project

package com.smarthome;

import com.smarthome.view.MainDashboardView;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        System.out.println("Starting Smart Home Control System...");

        // Create and show the main dashboard
        MainDashboardView dashboard = new MainDashboardView(primaryStage);
        dashboard.show();

        System.out.println("Dashboard loaded successfully!");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
