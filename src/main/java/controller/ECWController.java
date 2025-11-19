package main.java.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import main.java.Entity.State;

public class ECWController {

    public void stateClicked(ActionEvent e) {
        javafx.scene.control.Button b = (javafx.scene.control.Button) e.getSource();

        // Button text: "North Carolina"
        String formatted = b.getText();

        // Convert to enum: NORTH_CAROLINA
        String enumValue = formatted.toUpperCase().replace(" ", "_");

        State selected = State.valueOf(enumValue);

        // This sets BOTH:
        // 1. Navigation.selectedState
        // 2. Navigation.selectedStateFormatted
        Navigation.setSelectedState(selected);

        Navigation.goTo("type_selection.fxml");
    }

    private State convertToState(String text) {

        switch (text) {
            case "Maine": return State.MAINE;
            case "New Hampshire": return State.NEW_HAMPSHIRE;
            case "Massachusetts": return State.MASSACHUSETTS;
            case "Rhode Island": return State.RHODE_ISLAND;
            case "Connecticut": return State.CONNECTICUT;
            case "New York": return State.NEW_YORK;
            case "New Jersey": return State.NEW_JERSEY;
            case "Delaware": return State.DELAWARE;
            case "Maryland": return State.MARYLAND;
            case "Virginia": return State.VIRGINIA;
            case "North Carolina": return State.NORTH_CAROLINA;
            case "South Carolina": return State.SOUTH_CAROLINA;
            case "Georgia": return State.GEORGIA;
            case "Florida": return State.FLORIDA;
            default:
                return null;
        }
    }
}
