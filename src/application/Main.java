package application;

import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        Manager manager = Manager.getInstance();
        manager.setMainStage(primaryStage);
        manager.switchScene("/view/global_view.fxml", "Collection de Sportifs");
    }

    public static void main(String[] args) {
        launch(args);
    }
}



