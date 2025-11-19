package main.java.controller;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import main.java.Entity.State;

public class Navigation {

    public static Stage mainStage;

    // Stores the selected state
    public static State selectedState;

    // Nicely formatted version (e.g. NORTH_CAROLINA -> "North Carolina")
    public static String selectedStateFormatted;

    /** Basic navigation */
    public static void goTo(String fxml) {
        goTo(fxml, null);
    }

    /** Navigation with optional injected controller instance */
    public static void goTo(String fxml, Object controllerInit) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    Navigation.class.getResource("/main/resources/ui/" + fxml)
            );

            if (controllerInit != null)
                loader.setControllerFactory(c -> controllerInit);

            Parent root = loader.load();
            mainStage.setScene(new Scene(root));
            mainStage.show();

        } catch (Exception e) {
            System.out.println("❌ ERROR: Could not load: " + fxml);
            e.printStackTrace();
        }
    }

    /** Helper to set formatted name when state is chosen */
    public static void setSelectedState(State s) {
        selectedState = s;

        // Convert enum (NORTH_CAROLINA) → "North Carolina"
        String raw = s.toString().replace("_", " ").toLowerCase();
        selectedStateFormatted =
                raw.substring(0, 1).toUpperCase() + raw.substring(1);
    }
}
