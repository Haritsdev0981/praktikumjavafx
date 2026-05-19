package praktikumjavafx.stageandscene;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ImpCSS extends Application {
    @Override
    public void start(Stage primaryStage) {
        // Membuat Button dan Label
        Button btn = new Button("Styled Button");
        btn.getStyleClass().add("custom-button");
        Label label = new Label("Styled Label");
        label.getStyleClass().add("custom-label");
        // Membuat layout dan menambahkan komponen
        VBox root = new VBox(15);
        root.getChildren().addAll(btn, label);
        // Membuat scene dan menautkan file CSS eksternal
        Scene scene = new Scene(root, 300, 200);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());

        // Mengatur scene ke stage dan menampilkan stage
        primaryStage.setTitle("Percobaan Implementasi CSS JavaFX");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
