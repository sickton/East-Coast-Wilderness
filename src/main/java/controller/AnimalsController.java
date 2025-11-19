package main.java.controller;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.control.ScrollPane;
import main.java.Entity.Specimen;
import main.java.Entity.Type;
import main.java.Utility.Reader;
import main.java.controller.Navigation;

import java.util.List;

public class AnimalsController {

    @FXML
    private VBox animalsContainer;

    // Overlay popup nodes
    @FXML private StackPane detailsOverlay;
    @FXML private ImageView detailImage;
    @FXML private Label detailName;
    @FXML private Label detailMeta;
    @FXML private Label detailFact1;
    @FXML private Label detailFact2;
    @FXML private Label detailConservation;
    @FXML private Label detailStatus;

    private List<Specimen> animals;

    @FXML
    public void initialize() {

        // Get all animals for selected state
        animals = Reader.returnByStateAndType(
                DataManager.getSpecimens(),
                Navigation.selectedState,
                Type.ANIMAL
        );

        populateAnimals();
    }

    /** Builds animal cards dynamically */
    private void populateAnimals() {
        animalsContainer.getChildren().clear();

        for (Specimen s : animals) {
            HBox card = buildCard(s);
            animalsContainer.getChildren().add(card);
        }
    }

    /** Builds a single animal display card */
    private HBox buildCard(Specimen s) {
        HBox card = new HBox(20);
        card.setPadding(new Insets(15));
        card.setStyle("-fx-background-color: #faefd1; -fx-background-radius: 12; -fx-border-color: #777; -fx-border-radius: 12;");
        card.setOnMouseClicked(e -> showDetails(s));  // CLICK EVENT

        // Image
        ImageView img = new ImageView();
        img.setFitWidth(110);
        img.setFitHeight(90);
        img.setPreserveRatio(true);
        img.setImage(new Image(s.getImage().toString()));

        // Text Block
        VBox text = new VBox(5);

        Label name = new Label(s.getName());
        name.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        Label meta = new Label("Found in: " + Navigation.selectedStateFormatted + " • ANIMAL");

        Label f1 = new Label("• " + s.getFactOne());
        Label f2 = new Label("• " + s.getFactTwo());
        Label cons = new Label("Conservation: " + s.getPopularConservation());

        Label status = new Label("Status: " + s.getCurrent());
        status.setStyle("-fx-font-weight: bold; -fx-padding: 5 0 0 0;");

        text.getChildren().addAll(name, meta, f1, f2, cons, status);

        card.getChildren().addAll(img, text);
        return card;
    }

    /** Shows popup overlay */
    private void showDetails(Specimen s) {

        detailName.setText(s.getName());
        detailMeta.setText("Found in: " + Navigation.selectedStateFormatted + " • ANIMAL");

        detailFact1.setText("• " + s.getFactOne());
        detailFact2.setText("• " + s.getFactTwo());
        detailConservation.setText("Conservation: " + s.getPopularConservation());

        detailStatus.setText("Status: " + s.getCurrent());
        detailStatus.setStyle("-fx-font-weight: bold;");

        detailImage.setImage(new Image(s.getImage().toString()));

        detailsOverlay.setVisible(true);
        detailsOverlay.setMouseTransparent(false);
    }

    @FXML
    private void closeDetails() {
        detailsOverlay.setVisible(false);
        detailsOverlay.setMouseTransparent(true);
    }

    @FXML
    private void goBack() {
        Navigation.goTo("type_selection.fxml");
    }
}
