module praktikumjavafx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql; 


    opens praktikumjavafx to javafx.fxml;
    exports praktikumjavafx.praktikumta;
    exports praktikumjavafx.stageandscene;
    exports praktikumjavafx.layoutdandatabase;
    opens praktikumjavafx.layoutdandatabase to javafx.fxml;
}
