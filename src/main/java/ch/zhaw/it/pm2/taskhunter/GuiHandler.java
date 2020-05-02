package ch.zhaw.it.pm2.taskhunter;

import javafx.scene.layout.*;
import javafx.scene.text.Text;

import javafx.event.EventHandler;
import javafx.scene.input.MouseEvent; 

import javafx.scene.control.Button;

public class GuiHandler {
    
    public static GuiController controller;

    public static void setController(GuiController contr){
        controller = contr;
    }

    public void makeTask(){
        String title = controller.new_task_title.getText();
        int points =  Integer.parseInt(controller.new_task_points.getText());
        String description = controller.new_task_description.getText(); 

        if (description.length() > 60) {description = description.substring(0, 60);}
        description = description.substring(0, 29) + "\n" + description.substring(29);

        Pane newTask = new Pane();
        newTask.setPrefSize(134.0, 95.0);
        newTask.getStylesheets().add(getClass().getResource("css/stylesheet.css").toExternalForm());
        newTask.getStyleClass().add("task");
        newTask.setId(title);
        
        Text titleText = new Text();
        newTask.getChildren().add(titleText);
        titleText.getStyleClass().add("large-text-tasks");
        titleText.setText(title);

        Text pointsText = new Text();
        newTask.getChildren().add(pointsText);
        pointsText.getStyleClass().add("large-text-tasks");
        pointsText.setText("POINTS: " + points);

        Text descriptionTitle = new Text();
        newTask.getChildren().add(descriptionTitle);
        descriptionTitle.setText("DESCRIPTION:");
        descriptionTitle.getStyleClass().add("small-text-tasks");

        Text descriptionBody = new Text();
        descriptionBody.setText(description);
        newTask.getChildren().add(descriptionBody);
        descriptionBody.getStyleClass().add("small-text-tasks");

        Button accept = new Button();
        newTask.getChildren().add(accept);
        accept.setId(title+"_button");
        accept.setText("ACCEPT");
        accept.setPrefSize(57, 18);
        accept.getStylesheets().add(getClass().getResource("css/stylesheet.css").toExternalForm());
        accept.getStyleClass().add("button-task");
        accept.getStyleClass().add("small-text-tasks");
        accept.setOnMouseClicked(
            new EventHandler<MouseEvent>() { 
                @Override 
                public void handle(MouseEvent e) { 
                    moveToInProgress(newTask);
                } 
            }  
        );


        titleText.setLayoutX(6);
        titleText.setLayoutY(13);

        pointsText.setLayoutX(50);
        pointsText.setLayoutY(13);

        descriptionTitle.setLayoutX(6);
        descriptionTitle.setLayoutY(32);

        descriptionBody.setLayoutX(6);
        descriptionBody.setLayoutY(43);

        accept.setLayoutX(39);
        accept.setLayoutY(60);

        controller.toDoBox.getChildren().add(newTask);
        controller.toDoBox.setPrefHeight(controller.toDoBox.getChildren().size() * 95.0 );
        
        newTask.setLayoutY(newTask.getLayoutY() + 10);

        //return newTask;

    }

    private void moveToInProgress(Pane task){
        controller.toDoBox.getChildren().remove(task);
        controller.inProgressBox.getChildren().add(task);

        Button button = (Button) task.lookup("#"+task.getId()+"_button");
        button.setOnMouseClicked(
            new EventHandler<MouseEvent>() { 
                @Override 
                public void handle(MouseEvent e) { 
                    moveToDone(task);
                } 
            }  
        );
        button.setText("CLOSE");
    }

    private void moveToDone(Pane task){
        controller.inProgressBox.getChildren().remove(task);
        controller.doneBox.getChildren().add(task);

        Button button = (Button) task.lookup("#"+task.getId()+"_button");

        button.setOnMouseClicked(
            new EventHandler<MouseEvent>() { 
                @Override 
                public void handle(MouseEvent e) { 
                    moveToInProgress(task);
                } 
            }  
        );

        button.setText("REOPEN");
    }

}