package praktikumjavafx.stageandscene;

import javafx.animation.ScaleTransition;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class ImpSceneGraph extends Application {
    @Override
    public void start(Stage primaryStage) {
        // Judul stage
        primaryStage.setTitle("JavaFX Scene Graph Example");
        // ROOT NODE: VBox sebagai root node
        VBox root = new VBox(20);
        root.setBackground(new Background(new BackgroundFill(Color.LIGHTGRAY, null, null)));
        root.setPrefSize(400, 300);
        // LEAF NODES
        Text text = new Text("Selamat Datang di JavaFX!");
        text.setFont(Font.font("Arial", 24)); // Mengatur font dan ukuran
        text.setFill(Color.DARKBLUE); // Warna teks
        Button button = new Button("Klik Aku!");
        button.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 16px;"); // Gaya CSS untuk tombol
        button.setEffect(new DropShadow()); // Efek bayangan
        Circle circle = new Circle(50, Color.ORANGE);
        circle.setStroke(Color.BLACK); // Garis tepi lingkaran
        circle.setStrokeWidth(2);
        // Animasi untuk lingkaran saat tombol ditekan
        ScaleTransition scaleTransition = new ScaleTransition(Duration.seconds(1), circle);
        scaleTransition.setToX(1.5); // Skala horizontal
        scaleTransition.setToY(1.5); // Skala vertikal
        scaleTransition.setAutoReverse(true); // Kembali ke ukuran semula

        scaleTransition.setCycleCount(2); // Ulangi animasi dua kali
        // Mengatur aksi tombol untuk memicu animasi
        button.setOnAction(event -> scaleTransition.play());
        // Menambahkan leaf nodes ke branch node (VBox)
        root.getChildren().addAll(text, button, circle);
        // Membuat scene dengan root node
        Scene scene = new Scene(root);
        // Menetapkan scene ke stage dan menampilkannya
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // Metode main untuk menjalankan aplikasi
    public static void main(String[] args) {
        launch(args);
    }
}