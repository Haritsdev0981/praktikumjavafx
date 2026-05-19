package praktikumjavafx.praktikumta;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        Label title = new Label("Form Registrasi Pengguna");
        title.setId("title");

        // Input nama
        TextField tfNama = new TextField();
        tfNama.setPromptText("Masukkan nama lengkap");

        // Input email
        TextField tfEmail = new TextField();
        tfEmail.setPromptText("Masukkan email");

        // Radio Button gender
        RadioButton pria = new RadioButton("Pria");
        RadioButton wanita = new RadioButton("Wanita");

        ToggleGroup gender = new ToggleGroup();
        pria.setToggleGroup(gender);
        wanita.setToggleGroup(gender);

        // Checkbox
        CheckBox setuju =
                new CheckBox("Saya setuju syarat & ketentuan");

        // ComboBox kota
        ComboBox<String> kota = new ComboBox<>();
        kota.getItems().addAll(
                "Jakarta",
                "Bandung",
                "Bogor",
                "Surabaya",
                "Yogyakarta"
        );
        kota.setPromptText("Pilih Kota");

        // Tombol daftar
        Button daftar = new Button("Daftar");
        daftar.setDisable(true);

        // Label output
        Label hasil = new Label();

        // Validasi tombol aktif
        Runnable cekForm = () -> {
            boolean lengkap =
                    !tfNama.getText().isEmpty()
                    && !tfEmail.getText().isEmpty()
                    && gender.getSelectedToggle() != null
                    && kota.getValue() != null
                    && setuju.isSelected();

            daftar.setDisable(!lengkap);
        };

        tfNama.textProperty().addListener(
                (obs,a,b)->cekForm.run());

        tfEmail.textProperty().addListener(
                (obs,a,b)->cekForm.run());

        gender.selectedToggleProperty().addListener(
                (obs,a,b)->cekForm.run());

        kota.valueProperty().addListener(
                (obs,a,b)->cekForm.run());

        setuju.selectedProperty().addListener(
                (obs,a,b)->cekForm.run());

        // Event tombol
        daftar.setOnAction(e -> {

            String jk =
                    ((RadioButton)
                    gender.getSelectedToggle())
                    .getText();

            hasil.setText(
                    "Registrasi berhasil!\n\n"
                    + "Nama : "
                    + tfNama.getText()
                    + "\nEmail : "
                    + tfEmail.getText()
                    + "\nJenis Kelamin : "
                    + jk
                    + "\nKota : "
                    + kota.getValue()
            );
        });

        VBox root = new VBox(
                12,
                title,
                tfNama,
                tfEmail,
                pria,
                wanita,
                kota,
                setuju,
                daftar,
                hasil
        );

        root.setPadding(new Insets(20));

        Scene scene =
                new Scene(root,400,500);

        scene.getStylesheets()
                .add("/registerta.css");

        stage.setTitle(
                "Registrasi Pengguna");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}