package praktikumjavafx.stageandscene;

import javafx.application.Application;
import javafx.stage.Stage;

public class ImpStageEvent extends Application {
    @Override
    public void start(Stage primaryStage) {
        // Judul stage
        primaryStage.setTitle("JavaFX Stage Event Example");
        // Mengatur ukuran awal stage
        primaryStage.setWidth(400);
        primaryStage.setHeight(300);
        // Menambahkan ikon (opsional)
        // primaryStage.getIcons().add(new Image("file:icon.png")); // Ganti dengan path
        // ke file gambar
        // EVENT HANDLING
        // 1. Event saat jendela ditutup
        primaryStage.setOnCloseRequest(event -> {
            System.out.println("Jendela akan ditutup...");
            // Jika Anda ingin mencegah penutupan, gunakan:
            // event.consume();
        });
        // 2. Event saat jendela pertama kali ditampilkan
        primaryStage.setOnShowing(event -> {
            System.out.println("Jendela sedang ditampilkan.");
        });
        // 3. Event setelah jendela sepenuhnya ditampilkan
        primaryStage.setOnShown(event -> {
            System.out.println("Jendela sudah ditampilkan.");
        });
        // 4. Event saat jendela diubah ukurannya
        primaryStage.widthProperty().addListener((obs, oldVal,
                newVal) -> {
            System.out.println("Lebar jendela berubah menjadi: "
                    + newVal.intValue());
        });
        primaryStage.heightProperty().addListener((obs, oldVal,
                newVal) -> {
            System.out.println("Tinggi jendela berubah menjadi:" + newVal.intValue());
        });

        // 5. Event saat jendela dipindahkan
        primaryStage.xProperty().addListener((obs, oldVal,
                newVal) -> {
            System.out.println("Posisi X jendela: " +
                    newVal.intValue());
        });
        primaryStage.yProperty().addListener((obs, oldVal,
                newVal) -> {
            System.out.println("Posisi Y jendela: " +
                    newVal.intValue());
        });
        // Menampilkan stage
        primaryStage.show();
    }

    // Metode main untuk menjalankan aplikasi
    public static void main(String[] args) {
        launch(args);
    }
}
