package controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import model.Sportif;

import java.io.IOException;

public class SportifCellController extends ListCell<Sportif> {

    @FXML private Label nameLabel;
    @FXML private ImageView imageView;

    private HBox root;

    public SportifCellController() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/SportifCell.fxml"));
            loader.setController(this);
            root = loader.load();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void updateItem(Sportif sportif, boolean empty) {
        super.updateItem(sportif, empty);

        if (empty || sportif == null) {
            setGraphic(null);
        } else {
            nameLabel.setText(sportif.getNom());

            try {
                imageView.setImage(new Image(getClass().getResourceAsStream("/" + sportif.getImagePath())));
            } catch (Exception e) {
                imageView.setImage(new Image(getClass().getResourceAsStream("/default.png")));
            }

            setGraphic(root);
        }
    }
}
