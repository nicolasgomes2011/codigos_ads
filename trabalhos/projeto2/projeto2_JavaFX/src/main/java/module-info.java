module com.mycompany.projeto2_javafx {
    requires javafx.controls;
    requires javafx.fxml;

    opens controlador to javafx.fxml;
    opens modelo to javafx.base;
    exports visao;
}
