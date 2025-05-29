package controller;

import application.Manager;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import model.Sportif;
import utils.DummyDataLoader;
import utils.JsonHandler;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class GlobalViewController {

    @FXML private ListView<Sportif> sportifListView;
    @FXML private Label headerLabel;
    @FXML private TextField searchField;
    @FXML private BorderPane rootPane;
    private final ContextMenu suggestionsPopup = new ContextMenu();

    private final ArrayList<Sportif> sportifs = new ArrayList<>();
    private boolean isEditionMode = false;

    @FXML
    public void initialize() {
        if (updatedSportifsFromDetail != null) {
            sportifs.clear();
            sportifs.addAll(updatedSportifsFromDetail);
            updateUI();
            updatedSportifsFromDetail = null;
        }
        else {
            sportifs.clear();
            sportifs.addAll(DummyDataLoader.loadDummyData());
        }
        sportifListView.getItems().clear();
        sportifListView.getItems().addAll(sportifs);

        sportifListView.setCellFactory(list -> new SportifCellController());

        // Setup menu actions
        MenuTabController.setImportAction(this::handleImport);
        MenuTabController.setExportAction(this::handleExport);
        MenuTabController.trierParNom(this::trierParNom);
        MenuTabController.trierParAnnee(this::trierParAnnee);
        MenuTabController.setModeAction(this::toggleMode);


        // Search field: ENTER triggers search
        searchField.setOnAction(event -> handleSearch());

        // Autocomplete suggestions on typing
        searchField.textProperty().addListener((obs, oldText, newText) -> {
            if (newText.isEmpty()) {
                suggestionsPopup.hide();
            } else {
                showSuggestions(newText);
            }
        });

        // Handle click on list items (single click)
        sportifListView.setOnMouseClicked(event -> {
            if (event.getClickCount() == 1) {
                Sportif selected = sportifListView.getSelectionModel().getSelectedItem();
                if (selected != null) {
                    openDetailView(selected);
                }
            }
        });
        updateUI();
    }

    private void trierParNom() {
        sportifs.sort(Comparator.comparing(Sportif::getNom));
        updateUI();
    }

    private void trierParAnnee() {
        sportifs.sort(Comparator.comparing(Sportif::getAnneeNaissance));
        updateUI();
    }

    private void toggleMode() {
        isEditionMode = !isEditionMode;

        if (isEditionMode) {
            rootPane.setStyle("-fx-background-color: yellow;");
            setupEditionContextMenu();
        } else {
            rootPane.setStyle("-fx-background-color: white;");
            sportifListView.setContextMenu(null);
        }
    }

    private void setupEditionContextMenu() {
        ContextMenu contextMenu = new ContextMenu();

        MenuItem modifyItem = new MenuItem("Modifier ce sportif");
        modifyItem.setOnAction(e -> openModifyPopup());

        MenuItem deleteItem = new MenuItem("Supprimer ce sportif");
        deleteItem.setOnAction(e -> deleteSelectedSportif());

        MenuItem addItem = new MenuItem("Ajouter un nouveau sportif");
        addItem.setOnAction(e -> openAddPopup());

        MenuItem switchToConsult = new MenuItem("Passer en mode consultation");
        switchToConsult.setOnAction(e -> toggleMode());

        contextMenu.getItems().addAll(modifyItem, deleteItem, addItem, switchToConsult);
        sportifListView.setContextMenu(contextMenu);
    }

    private void openModifyPopup() {
        Sportif selected = sportifListView.getSelectionModel().getSelectedItem();
        if (selected == null) return;

        Dialog<Void> dialog = new Dialog<>();
        dialog.setTitle("Modifier Sportif");

        TextField nomField = new TextField(selected.getNom());
        TextField anneeField = new TextField(String.valueOf(selected.getAnneeNaissance()));
        TextField sportField = new TextField(selected.getSport());
        TextField nationaliteField = new TextField(selected.getNationalite());
        TextField imagePathField = new TextField(selected.getImagePath());
        TextField keywordsField = new TextField(String.join(", ", selected.getMotsCles()));

        VBox content = new VBox(10,
                new Label("Nom:"), nomField,
                new Label("Année de naissance:"), anneeField,
                new Label("Sport:"), sportField,
                new Label("Nationalité:"), nationaliteField,
                new Label("Image Path:"), imagePathField,
                new Label("Mots-clés (séparés par des virgules):"), keywordsField
        );

        dialog.getDialogPane().setContent(content);

        ButtonType saveBtn = new ButtonType("Enregistrer", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(saveBtn, ButtonType.CANCEL);

        dialog.setResultConverter(btn -> {
            if (btn == saveBtn) {
                try {
                    selected.setNom(nomField.getText());
                    selected.setAnneeNaissance(Integer.parseInt(anneeField.getText()));
                    selected.setSport(sportField.getText());
                    selected.setNationalite(nationaliteField.getText());
                    selected.setImagePath(imagePathField.getText());

                    ArrayList<String> motsCles = new ArrayList<>();
                    for (String mot : keywordsField.getText().split(",")) {
                        String trimmed = mot.trim();
                        if (!trimmed.isEmpty()) {
                            motsCles.add(trimmed);
                        }
                    }
                    selected.setMotsCles(motsCles);

                    updateUI();
                } catch (NumberFormatException e) {
                    showError("Année de naissance invalide.");
                }
            }
            return null;
        });

        dialog.showAndWait();
    }


    private void deleteSelectedSportif() {
        Sportif selected = sportifListView.getSelectionModel().getSelectedItem();
        if (selected == null) return;

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Supprimer ce sportif ?", ButtonType.YES, ButtonType.NO);
        confirm.setHeaderText(null);
        confirm.showAndWait().ifPresent(result -> {
            if (result == ButtonType.YES) {
                sportifs.remove(selected);
                updateUI();
            }
        });
    }

    private void openAddPopup() {
        Dialog<Void> dialog = new Dialog<>();
        dialog.setTitle("Ajouter un Sportif");

        TextField nomField = new TextField();
        TextField anneeField = new TextField();
        TextField sportField = new TextField();
        TextField nationaliteField = new TextField();
        TextField imagePathField = new TextField();
        TextField keywordsField = new TextField();

        VBox content = new VBox(10,
                new Label("Nom:"), nomField,
                new Label("Année de naissance:"), anneeField,
                new Label("Sport:"), sportField,
                new Label("Nationalité:"), nationaliteField,
                new Label("Image Path:"), imagePathField,
                new Label("Mots-clés (séparés par des virgules):"), keywordsField
        );

        dialog.getDialogPane().setContent(content);

        ButtonType saveBtn = new ButtonType("Ajouter", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(saveBtn, ButtonType.CANCEL);

        dialog.setResultConverter(btn -> {
            if (btn == saveBtn) {
                try {
                    String nom = nomField.getText();
                    int annee = Integer.parseInt(anneeField.getText());
                    String sport = sportField.getText();
                    String nationalite = nationaliteField.getText();
                    String imagePath = imagePathField.getText();
                    String keywordsText = keywordsField.getText();

                    Sportif s = new Sportif(nom, sport, annee, nationalite, imagePath);

                    // Convert keywordsText to ArrayList<String>
                    ArrayList<String> motsCles = new ArrayList<>();
                    for (String mot : keywordsText.split(",")) {
                        String trimmed = mot.trim();
                        if (!trimmed.isEmpty()) {
                            motsCles.add(trimmed);
                        }
                    }
                    s.setMotsCles(motsCles);

                    sportifs.add(s);
                    updateUI();
                } catch (NumberFormatException e) {
                    showError("Année de naissance invalide. Veuillez entrer un nombre.");
                }
            }
            return null;
        });

        dialog.showAndWait();
    }


    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }



    private void handleImport() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Import JSON File");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("JSON files", "*.json"));
        File file = fileChooser.showOpenDialog(null);

        if (file != null) {
            try {
                ArrayList<Sportif> imported = JsonHandler.importFromJson(file.getAbsolutePath());
                int addedCount = 0;
                for (Sportif s : imported) {
                    if (!sportifs.contains(s)) {
                        sportifs.add(s);
                        addedCount++;
                    }
                }
                System.out.println("Imported " + addedCount + " new sportif(s).");
                updateUI();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }

    private void handleExport() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save JSON File");
        fileChooser.setInitialFileName("sportifs.json");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("JSON files", "*.json"));

        File file = fileChooser.showSaveDialog(null);
        if (file != null) {
            if (!file.getName().toLowerCase().endsWith(".json")) {
                file = new File(file.getAbsolutePath() + ".json");
            }

            try {
                JsonHandler.exportToJson(sportifs, file.getAbsolutePath());
                System.out.println("Exported to: " + file.getAbsolutePath());
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }


    public void updateUI() {
        sportifListView.getItems().setAll(sportifs);
    }

    @FXML
    private void handleSearch() {
        String searchText = searchField.getText().trim().toLowerCase();
        if (searchText.isEmpty()) return;

        for (Sportif s : sportifs) {
            if (s.getNom().toLowerCase().equals(searchText)) {
                selectSportif(s);
                return;
            }
        }

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Recherche");
        alert.setHeaderText(null);
        alert.setContentText("Aucun sportif trouvé avec ce nom.");
        alert.showAndWait();
    }

    private void showSuggestions(String input) {
        String lowerInput = input.toLowerCase();
        ArrayList<Sportif> filtered = new ArrayList<>();

        for (Sportif s : sportifs) {
            if (s.getNom().toLowerCase().startsWith(lowerInput)) {
                filtered.add(s);
            }
        }

        if (filtered.isEmpty()) {
            suggestionsPopup.hide();
            return;
        }

        List<CustomMenuItem> menuItems = new ArrayList<>();
        for (Sportif s : filtered) {
            Label suggestionLabel = new Label(s.getNom());
            suggestionLabel.setStyle("-fx-padding: 5 10; -fx-font-size: 13px;");
            CustomMenuItem item = new CustomMenuItem(suggestionLabel, true);
            item.setOnAction(e -> {
                searchField.setText(s.getNom());
                suggestionsPopup.hide();
                selectSportif(s);
            });
            menuItems.add(item);
        }

        suggestionsPopup.getItems().setAll(menuItems);
        if (!suggestionsPopup.isShowing()) {
            suggestionsPopup.show(searchField,
                    searchField.localToScreen(0, searchField.getHeight()).getX(),
                    searchField.localToScreen(0, searchField.getHeight()).getY());
        }
    }

    //navigation to detailview
    private void selectSportif(Sportif s) {
        openDetailView(s);
    }

    private void openDetailView(Sportif s) {
        DetailViewController.setSelectedSportif(s, sportifs); // Pass both selected and full list
        Manager.getInstance().switchScene("/view/detailView.fxml", s.getNom());
    }
    private static ArrayList<Sportif> updatedSportifsFromDetail = null;

    public static void setSportifsFromDetail(ArrayList<Sportif> updatedList) {
        updatedSportifsFromDetail = updatedList;
    }



}
