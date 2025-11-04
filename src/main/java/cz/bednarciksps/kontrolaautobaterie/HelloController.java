package cz.bednarciksps.kontrolaautobaterie;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private Label lblVnitrniOdpor;

    @FXML
    private TextField txtNapeti1;

    @FXML
    private TextField txtNapeti2;

    @FXML
    private TextField txtProud1;

    @FXML
    private TextField txtProud2;

    @FXML
    void onVypocti(ActionEvent event) {
        lblVnitrniOdpor.setText("Zatím nic");
    }
}