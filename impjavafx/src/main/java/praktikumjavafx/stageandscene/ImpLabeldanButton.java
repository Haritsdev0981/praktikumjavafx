package praktikumjavafx.stageandscene;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ImpLabeldanButton extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        Label label = new Label("Tombol belum diklik!");
        Button button = new Button("Click!");
        button.setOnAction(e -> label.setText("Tombol telah ditekan"));
        VBox root = new VBox(label, button);
        Scene scene = new Scene(root, 300, 200);
        primaryStage.setTitle("Percobaan 1: Label dan Tombol");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}