package ch.zhaw.it.pm2.taskhunter;


import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.CheckMenuItem;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;


public class GuiController {

    // controls in views

        @FXML
        private Button main_button;

        @FXML
        private Button leader_button;

        @FXML
        private Button new_tasks_button;

        @FXML
        private Button profile_button;

        @FXML
        private Button back_button;


        @FXML
        private VBox main_page;

        @FXML
        private VBox leader_page;

        @FXML
        private VBox new_tasks_page;

        @FXML
        private VBox profile_page;

        @FXML
        public void show_main(){
            main_page.setVisible(true);
            leader_page.setVisible(false);
            new_tasks_page.setVisible(false);
            profile_page.setVisible(false);
        };

        @FXML
        public void show_leader(){
            main_page.setVisible(false);
            leader_page.setVisible(true);
            new_tasks_page.setVisible(false);
            profile_page.setVisible(false);
        };

        @FXML
        public void show_new_tasks(){
            main_page.setVisible(false);
            leader_page.setVisible(false);
            new_tasks_page.setVisible(true);
            profile_page.setVisible(false);
        };

        @FXML
        public void show_profile(){
            main_page.setVisible(false);
            leader_page.setVisible(false);
            new_tasks_page.setVisible(false);
            profile_page.setVisible(true);
        };


        @FXML
        private Rectangle progress_bar;

        @FXML
        private Text progress_text;
        
        @FXML
        public void set_progress(int value){
            progress_text.setText(value+ " / 200");
            int width = (int) Math.floor((value/200.0) *494.0);
            main_page.setPrefWidth(width);
        };


        @FXML
        public VBox toDoBox;

        @FXML
        public VBox inProgressBox;

        @FXML
        public VBox doneBox;

        @FXML
        public void addToDo(Pane task){
            toDoBox.getChildren().add(task);
        }

        @FXML
        public void addInProgress(Pane task){
            inProgressBox.getChildren().add(task);
        }

        @FXML
        public void addDone(Pane task){
            doneBox.getChildren().add(task);
        }

        @FXML
        private ToggleButton filterAll;

        @FXML
        private ToggleButton filterUser;

        @FXML
        public void clickedBack(){

            GuiHandler handler = new GuiHandler();
            handler.makeTask("TEST", 15, "long text to smilulate a task description used ");
        }
}