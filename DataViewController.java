package viewcontroller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class DataViewController {

    @FXML
    private TableColumn<?, ?> avgTimeSpent_tblcol;

    @FXML
    private TableView<?> dataTbl_tbl;

    @FXML
    private TableColumn<?, ?> effortDefect_tblCol;

    @FXML
    private TableColumn<?, ?> projectName_tblCol;

    @FXML
    private Label title_lbl;

    @FXML
    private TableColumn<?, ?> totalTimeSpent_tblCol;

}

