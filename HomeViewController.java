package viewcontroller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;

public class HomeViewController {

    @FXML
    private Button decrypt_btn;

    @FXML
    private ComboBox<?> fileNames_cb;

    @FXML
    private Button fileSearch_btn;

    @FXML
    private PasswordField password_tf;

    @FXML
    private Label title_lbl;

    @FXML
    void decryptFunc(ActionEvent event) {
    	System.out.println("Decrypt file");
    }

    @FXML
    void searchFileFunc(ActionEvent event) {
    	System.out.println("search file func");
    }

}
