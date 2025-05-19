package application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    Stage window;

    @Override
    public void start(Stage stage) throws Exception{
        window = stage;
        Parent root = FXMLLoader.load(getClass().getResource("/view/Main.fxml"));
        window.setScene(new Scene(root,500,475));
        window.setTitle("C Sportifs App");
        window.show();
    }

    public static void main(String[] args){
        launch(args);
    }
}



