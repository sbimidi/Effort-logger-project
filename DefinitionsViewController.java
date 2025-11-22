package viewcontroller;

 

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class DefinitionsViewController {

    @FXML
    private TableColumn<?, ?> defectCategories_col;

    @FXML
    private TableView<?> defectCategories_tbl;

    @FXML
    private TableColumn<?, ?> deliverables_col;

    @FXML
    private TableView<?> deliverables_tbl;

    @FXML
    private TableColumn<?, ?> effortCategories_Col;

    @FXML
    private TableView<?> effortCategories_tbl;

    @FXML
    private TableColumn<?, ?> interruptions_col;

    @FXML
    private TableView<?> interruptions_tbl;

    @FXML
    private TableColumn<?, ?> lifeCycle_col;

    @FXML
    private TableView<?> lifeCycle_tbl;

    @FXML
    private TableColumn<?, ?> plans_col;

    @FXML
    private TableView<?> plans_tbl;

    @FXML
    private TableColumn<?, ?> projectName_col;

    @FXML
    private TableView<?> projectName_tbl;

    @FXML
    private Button selectFile_btn;

    @FXML
    private Label title_lbl;

    @FXML
    void selectFileFunc(ActionEvent event) {

    }

}
