package praktikumjavafx.stageandscene;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ImpRadiodanCheckBox extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        CheckBox checkBox = new CheckBox("Saya Setuju");
        RadioButton rb1 = new RadioButton("Pria");
        RadioButton rb2 = new RadioButton("Wanita");
        ToggleGroup group = new ToggleGroup();
        rb1.setToggleGroup(group);
        rb2.setToggleGroup(group);
        Label label = new Label("Belum Memilih");
        Button button = new Button("Tampilkan Pilihan");
        button.setOnAction(e -> {
            String gender = rb1.isSelected() ? "Pria" : "Wanita";
            String agreement = checkBox.isSelected() ? "Setuju" : "Tidak setuju";
            label.setText("Gender: " + gender + ", Persetujuan: " + agreement);
        });
        VBox root = new VBox(10, checkBox, rb1, rb2, button,
                label);
        Scene scene = new Scene(root, 300, 200);
        primaryStage.setTitle("Percobaan 3: CheckBox dan RadioButton");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
