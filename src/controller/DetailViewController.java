package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import model.Sportif;
import application.Manager;

import java.util.ArrayList;
import java.util.List;

public class DetailViewController {

    @FXML private Label nameLabel;
    @FXML private Label nomValue;
    @FXML private Label nationaliteValue;
    @FXML private Label anneeValue;
    @FXML private Label sport;

    @FXML private ImageView athleteImage;

    @FXML private FlowPane keywordsBox;

    @FXML private Button returnButton;
    @FXML private Button leftArrow;
    @FXML private Button rightArrow;

    private static Sportif selectedSportif;
    private static List<Sportif> allSportifs;

    private Sportif currentSportif;
    private int currentIndex;

    /** Called by GlobalViewController before switching to this view */
    public static void setSelectedSportif(Sportif s, List<Sportif> list) {
        selectedSportif = s;
        allSportifs = list;
    }

    private void backToGlobalView() {
        GlobalViewController.setSportifsFromDetail(new ArrayList<>(allSportifs));
        Manager.getInstance().switchScene("/view/global_view.fxml", "Collection de Sportifs");
    }


    @FXML
    public void initialize() {
        returnButton.setOnAction(e ->
                backToGlobalView()
        );

        leftArrow.setOnAction(e -> {
            if (allSportifs != null && currentIndex > 0) {
                currentIndex--;
                showSportif(allSportifs.get(currentIndex));
            }
        });

        rightArrow.setOnAction(e -> {
            if (allSportifs != null && currentIndex < allSportifs.size() - 1) {
                currentIndex++;
                showSportif(allSportifs.get(currentIndex));
            }
        });

        if (selectedSportif != null && allSportifs != null) {
            currentIndex = allSportifs.indexOf(selectedSportif);
            showSportif(selectedSportif);
        }
    }

    private void showSportif(Sportif s) {
        this.currentSportif = s;

        if (s == null) return;

        nameLabel.setText(s.getNom());
        nomValue.setText(s.getNom());
        nationaliteValue.setText(s.getNationalite());
        anneeValue.setText(String.valueOf(s.getAnneeNaissance()));
        sport.setText(s.getSport());

        try {
            if (s.getImagePath() != null) {
                Image image = new Image(getClass().getResourceAsStream("/" + s.getImagePath()));
                athleteImage.setImage(image);
            }

        } catch (Exception e) {
            athleteImage.setImage(new Image(getClass().getResourceAsStream("/default.png")));
        }

        keywordsBox.getChildren().clear();
        for (String kw : s.getMotsCles()) {
            Label tag = new Label(kw);
            tag.setStyle("-fx-background-color: lightgray; -fx-padding: 4 8; -fx-border-radius: 4; -fx-background-radius: 4;");
            keywordsBox.getChildren().add(tag);
        }
    }
}
