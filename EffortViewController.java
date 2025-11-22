package viewcontroller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;

public class EffortViewController {

    @FXML
    private ComboBox<?> defect_cb;

    @FXML
    private Label effortInfo1_lbl;

    @FXML
    private Label effortInfo2_lbl;

    @FXML
    private Label effortInfo3_lbl;

    @FXML
    private ComboBox<?> effortcategory_cb;

    @FXML
    private ComboBox<?> lifecycstep_cb;

    @FXML
    private ComboBox<?> project_cb;

    @FXML
    private Button startActivity_btn;

    @FXML
    private Button stopActivity_btn;

    @FXML
    private Label timeElapsed_lbl;

    @FXML
    private Label timeStart_lbl;

    @FXML
    private Label title_lbl;

    @FXML
    void startFunc(ActionEvent event) {

    }

    @FXML
    void stopFunc(ActionEvent event) {

    }

}
