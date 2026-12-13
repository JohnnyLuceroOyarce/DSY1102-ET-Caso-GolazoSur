module duoc.cl.dsy1102etcasogolazosur {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens duoc.cl.dsy1102etcasogolazosur to javafx.fxml;
    exports duoc.cl.dsy1102etcasogolazosur;
    exports duoc.cl.dsy1102etcasogolazosur.app;
    opens duoc.cl.dsy1102etcasogolazosur.app to javafx.fxml;
    exports duoc.cl.dsy1102etcasogolazosur.controller;
    opens duoc.cl.dsy1102etcasogolazosur.controller to javafx.fxml;
}