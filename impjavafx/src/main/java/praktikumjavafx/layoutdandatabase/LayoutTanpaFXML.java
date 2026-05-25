package praktikumjavafx.layoutdandatabase;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LayoutTanpaFXML extends Application {
    @Override
    public void start(Stage primaryStage) {
        // Membuat HBox dengan tombol
        HBox hbox = new HBox(10);
        hbox.setPadding(new Insets(15));
        hbox.setAlignment(Pos.CENTER);
        hbox.getChildren().addAll(new Button("Tombol 1"), new Button("Tombol 2"), new Button("Tombol 3"));

        // Membuat VBox dengan label
        VBox vbox = new VBox(10);
        vbox.setPadding(new Insets(15));
        vbox.setAlignment(Pos.CENTER_LEFT);
        vbox.getChildren().addAll(new Label("Label A"), new Label("Label B"), new Label("Label C"));

        // Membuat root VBox untuk menampung HBox dan VBox
        VBox root = new VBox(20);
        root.setPadding(new Insets(20));
        root.getChildren().addAll(hbox, vbox);
        Scene scene = new Scene(root, 400, 200);
        primaryStage.setTitle("Percobaan Layout Tanpa FXML");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
