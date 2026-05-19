module praktikumjavafx {
    requires javafx.controls;
    requires javafx.fxml;

    opens praktikumjavafx to javafx.fxml;
    exports praktikumjavafx.praktikumta;
    exports praktikumjavafx.stageandscene;
}
