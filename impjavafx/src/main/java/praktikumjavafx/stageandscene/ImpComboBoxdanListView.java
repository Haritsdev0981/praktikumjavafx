package praktikumjavafx.stageandscene;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ImpComboBoxdanListView extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        ComboBox<String> comboBox = new ComboBox<>();
        comboBox.getItems().addAll("Java", "Python", "C++");
        ListView<String> listView = new ListView<>();
        listView.getItems().addAll("Item 1", "Item 2", "Item 3");
        Button button = new Button("Submit");
        button.setOnAction(e -> listView.getItems().add(comboBox.getValue()));
        VBox root = new VBox(10, comboBox, button, listView);
        Scene scene = new Scene(root, 300, 200);
        primaryStage.setTitle("Percobaan 3: ComboBox dan ListView");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}