module co.edu.poli {
    requires javafx.controls;
    requires javafx.fxml;

    opens co.edu.poli.actividad9.vista to javafx.fxml;
    exports co.edu.poli.actividad9.model;
    exports co.edu.poli.actividad9.servicios;
    exports co.edu.poli.actividad9.vista;
}
