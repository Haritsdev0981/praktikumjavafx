package praktikumjavafx.stageandscene;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ImpTextFielddanTextArea extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        TextField textField = new TextField("Text Field");
        TextArea textArea = new TextArea();
        textArea.setEditable(false);
        Button button = new Button("Submit");
        button.setOnAction(e -> {
            textArea.appendText(textField.getText() + "\n");
            textField.clear(); // Bersihkan TextField setelah submit
        });
        VBox root = new VBox(10, textField, button, textArea);
        Scene scene = new Scene(root, 300, 200);
        primaryStage.setTitle("Percobaan 2: TextField dan TextArea");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}