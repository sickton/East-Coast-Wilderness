package main.java.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class TypeController {


    @FXML
    private Label stateLabel;

    @FXML
    public void initialize() {
        // Show the selected state
        if (Navigation.selectedState != null) {
            stateLabel.setText(Navigation.selectedState.toString());
        }
    }

    @FXML
    public void showAnimals() {
        Navigation.goTo("animals.fxml", null);
    }

    @FXML
    public void showPlants() {
        Navigation.goTo("plants.fxml", null);
    }

    @FXML
    public void goBack() {
        Navigation.goTo("east_coast_wilderness.fxml", null);
    }
}
