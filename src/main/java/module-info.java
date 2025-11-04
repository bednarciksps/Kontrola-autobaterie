module cz.bednarciksps.kontrolaautobaterie {
    requires javafx.controls;
    requires javafx.fxml;


    opens cz.bednarciksps.kontrolaautobaterie to javafx.fxml;
    exports cz.bednarciksps.kontrolaautobaterie;
}