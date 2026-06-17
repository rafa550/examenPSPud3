module com.example.examenpspud3 {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;

    opens com.example.examenpspud3.ex2526.ej1 to javafx.fxml;
    opens com.example.examenpspud3.ex2425.ej2.cliente to javafx.fxml;
    opens com.example.examenpspud3.ex2425.ej2.servidor to javafx.fxml;

    exports com.example.examenpspud3;

    exports com.example.examenpspud3.ex2425.ej1;

    exports com.example.examenpspud3.ex2425.ej2.cliente;
    exports com.example.examenpspud3.ex2425.ej2.servidor;

    exports com.example.examenpspud3.ex2526.ej1;



}

