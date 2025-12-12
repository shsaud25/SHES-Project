package com.shs.core;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import com.shs.gui.SimulationView;

public class SmartHomeGUI extends Application {

    private SimulationController simulationController;

    @Override
    public void start(Stage primaryStage) {
        System.out.println("--- Smart Home Energy Simulator (SHES) Initializing GUI ---");
        
        // 1. Initialize Core Model
        EnergyTariff tariff = new EnergyTariff(0.15);
        Home home = new Home(tariff, SimulationController.TIME_STEP_MINUTES);
        
        // 2. Initialize the Simulation Logic and Devices
        simulationController = new SimulationController(home);
        
        // 3. Initialize the View (the GUI)
        SimulationView view = new SimulationView(home, simulationController);
        
        // Set up the JavaFX Stage
        BorderPane root = view.createDashboard();
        
        Scene scene = new Scene(root, 600, 400);
        
        primaryStage.setTitle("Smart Home Energy Simulator");
        primaryStage.setScene(scene);
        primaryStage.show();
        
        // Start the simulation
        simulationController.startSimulation();
    }

    @Override
    public void stop() {
        // Ensure the simulation thread is properly shut down when the window closes
        if (simulationController != null) {
            simulationController.stopSimulation();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}