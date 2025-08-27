module com.example.mvc {
    requires javafx.controls;
    requires javafx.fxml;

    // Exporta apenas o módulo principal
    exports com.example.mvc;

    // Necessário para FXML instanciar os controllers
    opens com.example.mvc.controller to javafx.fxml;

    // Necessário para TableView acessar os getters do modelo (via reflexão)
    opens com.example.mvc.domain to javafx.base;
}
