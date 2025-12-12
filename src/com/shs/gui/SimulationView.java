package com.shs.gui;
import com.shs.core.Home;
import com.shs.core.SimulationController;
import com.shs.devices.EnergyDevice;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;


public class SimulationView {
    private final Home home;
    private final SimulationController controller;

    public SimulationView(Home home, SimulationController controller) {
        this.home = home;
        this.controller = controller;
    }

    public BorderPane createDashboard() {
        BorderPane layout = new BorderPane();
        layout.setPadding(new Insets(10));

        // --- 1. Status Panel (Top) ---
        Label timeLabel = new Label("Time: ");
        // BINDING: Binds the time label to the clock's property
        timeLabel.textProperty().bind(
            new SimpleStringProperty("Time: ").concat(controller.getClock().currentTimeProperty())        );
        
        Label costLabel = new Label("Total Cost: $0.00");
        // BINDING: Binds the cost label to the home's totalCost property
        costLabel.textProperty().bind(
            home.totalCostProperty().asString("Total Cost: $%.2f")
        );
        
        Label powerLabel = new Label("Net Power: 0.00 kW");
        // BINDING: Binds the power label to the home's netPowerDrawkW property
        powerLabel.textProperty().bind(
            home.netPowerDrawkWProperty().asString("Net Power: %.2f kW")
        );
        
        VBox statusPanel = new VBox(10, timeLabel, powerLabel, costLabel);
        statusPanel.setPadding(new Insets(10));
        statusPanel.setStyle("-fx-border-color: lightgray; -fx-border-width: 1;");
        layout.setTop(statusPanel);

        // --- 2. Device Table (Center) ---
        TableView<EnergyDevice> deviceTable = createDeviceTable();
        layout.setCenter(deviceTable);

        // --- 3. Control Panel (Bottom) ---
        Button stopButton = new Button("Stop Simulation");
        stopButton.setOnAction(e -> controller.stopSimulation());

        HBox controlPanel = new HBox(10, stopButton);
        controlPanel.setPadding(new Insets(10, 0, 0, 0));
        layout.setBottom(controlPanel);

        return layout;
    }
    
    @SuppressWarnings("unchecked")
    private TableView<EnergyDevice> createDeviceTable() {
        TableView<EnergyDevice> table = new TableView<>();
        
        TableColumn<EnergyDevice, String> idCol = new TableColumn<>("Device ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        
        TableColumn<EnergyDevice, Double> powerCol = new TableColumn<>("Base Power (kW)");
        powerCol.setCellValueFactory(new PropertyValueFactory<>("basePowerConsumptionkW"));
        
        TableColumn<EnergyDevice, String> statusCol = new TableColumn<>("Status");
        // Binds the column to the statusProperty() in EnergyDevice
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status")); 

        table.getColumns().addAll(idCol, powerCol, statusCol);
        
        // Populate the table with devices from the Home model
        table.setItems(FXCollections.observableArrayList(home.getDevices()));
        
        return table;
    }
}