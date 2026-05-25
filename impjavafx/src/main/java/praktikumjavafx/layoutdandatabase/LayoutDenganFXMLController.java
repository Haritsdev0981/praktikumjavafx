package praktikumjavafx.layoutdandatabase;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;

public class LayoutDenganFXMLController {
@FXML
private TextField namaField;

@FXML
private TextField emailField;

    @FXML
    private Label statusLabel; // ← tambahkan ini

    @FXML
    private void handleSubmit() {
    String nama = namaField.getText().trim();
    String email = emailField.getText().trim();
    if (nama.isEmpty() && email.isEmpty()) {
    statusLabel.setText("Status: Mohon isi nama dan email terlebih dahulu.");
} else {
    statusLabel.setText("Nama: " + nama + ", Email: " + email);
}
}
}
