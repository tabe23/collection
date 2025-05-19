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
        Parent root = FXMLLoader.load(getClass().getResource("sample.fxml"));
        window.setScene(new Scene(root,300,275));
        window.setTitle("First application");
        window.show();
    }

    public static void main(String[] args){
        launch(args);
    }
}
