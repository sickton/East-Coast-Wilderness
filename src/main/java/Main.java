package main.java;

import main.java.controller.DataManager;
import main.java.controller.Navigation;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        Navigation.mainStage = stage;

        // THIS MUST MATCH out/production/.../main/resources/input/sample.csv
        DataManager.initialize("/main/resources/input/specimens.csv");

        Navigation.goTo("east_coast_wilderness.fxml", null);
    }

    public static void main(String[] args) {
        launch();
    }
}
