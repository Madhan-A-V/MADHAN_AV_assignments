import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HelloJavaFX extends Application {

    public void start(Stage stage) {
        String javaVersion = System.getProperty("java.version");
        String javafxVersion = System.getProperty("javafx.version");

        Label hello = new Label("Hello, JavaFX!");
        Label javaVer = new Label("Java Version: " + javaVersion);
        Label fxVer = new Label("JavaFX Version: " + javafxVersion);

        VBox root = new VBox(10, hello, javaVer, fxVer);
        root.setStyle("-fx-padding: 20; -fx-alignment: center;");

        Scene scene = new Scene(root, 300, 150);
        stage.setTitle("JavaFX Version Info");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
