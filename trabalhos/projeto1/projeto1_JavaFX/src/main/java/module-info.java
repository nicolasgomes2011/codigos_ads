module com.mycompany.projeto1_javafx {
    requires javafx.controls;
    requires javafx.fxml;

    opens controlador to javafx.fxml;
    exports visao;
}
