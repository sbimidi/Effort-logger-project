package viewcontroller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class LogViewController {

    @FXML
    private TableColumn<?, ?> defectCategory_tblCol;

    @FXML
    private TableColumn<?, ?> defectDate_tblCol;

    @FXML
    private TableColumn<?, ?> defectDetail_tblCol;

    @FXML
    private TableColumn<?, ?> defectFix_tblCol;

    @FXML
    private TableColumn<?, ?> defectInject_tblCol;

    @FXML
    private TableColumn<?, ?> defectNumber_tblCol;

    @FXML
    private TableColumn<?, ?> defectRemoved_tblCol;

    @FXML
    private TableColumn<?, ?> defectStart_tblCol;

    @FXML
    private TableColumn<?, ?> defectStatus_tblCol;

    @FXML
    private TableColumn<?, ?> defectStop_tblCol;

    @FXML
    private TableView<?> defectTable_tbl;

    @FXML
    private Label defectTbl_lbl;

    @FXML
    private TableColumn<?, ?> defectTime_tblCol;

    @FXML
    private TableColumn<?, ?> effortDate_tblCol;

    @FXML
    private TableColumn<?, ?> effortDeliverable_tblCol;

    @FXML
    private TableColumn<?, ?> effortLifeCycle_tblCol;

    @FXML
    private TableColumn<?, ?> effortNumber_tblCol;

    @FXML
    private TableColumn<?, ?> effortStart_tblCol;

    @FXML
    private TableColumn<?, ?> effortStop_tblCol;

    @FXML
    private TableView<?> effortTable_tbl;

    @FXML
    private Label effortTbl_lbl;

    @FXML
    private TableColumn<?, ?> effortTime_tblCol;

    @FXML
    private TableColumn<?, ?> efforteffortCategory_tblCol;

    @FXML
    private Button redo_btn;

    @FXML
    private Button save_btn;

    @FXML
    private Label title_lbl;

    @FXML
    private Button undo_btn;

    @FXML
    void redoFunc(ActionEvent event) {

    }

    @FXML
    void saveFunc(ActionEvent event) {

    }

    @FXML
    void undoFunc(ActionEvent event) {

    }

}
