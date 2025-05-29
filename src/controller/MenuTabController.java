package controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.MenuItem;

public class MenuTabController {

    @FXML private MenuItem importMenuItem;
    @FXML private MenuItem exportMenuItem;
    @FXML private MenuItem quitMenuItem;
    @FXML private MenuItem trierparnom;
    @FXML private MenuItem trierparannee;
    @FXML private MenuItem mode;


    // Static callbacks to be injected by GlobalViewController
    private static Runnable onImport = null;
    private static Runnable onExport = null;
    private static Runnable ontrinom = null;
    private static Runnable ontriann = null;
    private static Runnable modeAction;

    public static void setImportAction(Runnable importAction) {
        onImport = importAction;
    }
    public static void setModeAction(Runnable action) {
        modeAction = action;
    }

    public static void setExportAction(Runnable exportAction) {
        onExport = exportAction;
    }

    public static void trierParNom(Runnable trinom){
        ontrinom = trinom;
    }

    public static void trierParAnnee(Runnable triann){
        ontriann = triann;
    }

    @FXML
    public void initialize() {
        importMenuItem.setOnAction(e -> {
            if (onImport != null) onImport.run();
        });

        exportMenuItem.setOnAction(e -> {
            if (onExport != null) onExport.run();
        });

        trierparnom.setOnAction(e->{
            if(ontrinom != null) ontrinom.run();
        });

        trierparannee.setOnAction(e->{
            if(ontriann !=null) ontriann.run();
        });

        mode.setOnAction(e -> {
            if (modeAction != null) {
                modeAction.run();
            }
        });
    }

    @FXML
    private void handleQuit() {
        Platform.exit();
    }


}
