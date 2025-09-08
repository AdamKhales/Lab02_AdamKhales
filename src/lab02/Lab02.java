/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab02;

import javafx.application.Application;
import javafx.scene.*;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.scene.image.*;
import java.util.Random;
import javafx.geometry.Pos;
/**
 *
 * @author 2493077
 */
public class Lab02 extends Application{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        Random rand = new Random();
        int rdmNum = rand.nextInt(101, 121);
        Image image = new Image("file:images/" + rdmNum + ".jpg");        
        
        
                
        BorderPane root = new BorderPane();
        VBox middle = new VBox();
        Label top = new Label("Random Game");
        Label bottom = new Label("Waiting...");
        Label lblImage = new Label();
        Label empty = new Label();
        middle.setAlignment(Pos.CENTER);
        
        BorderPane.setAlignment(top, Pos.CENTER);
        BorderPane.setAlignment(middle, Pos.CENTER);
        BorderPane.setAlignment(bottom, Pos.CENTER);
        
        lblImage.setGraphic(new ImageView(image));
        root.setTop(top);
        root.setBottom(bottom);
        root.setCenter(middle);
        root.setLeft(new Label());
        root.setRight(new Label());
        middle.getChildren().add(lblImage);
        
        
        
        Scene scene = new Scene(root,250,300);
        
        primaryStage.setScene(scene);
        primaryStage.setTitle("Java Games");
        primaryStage.show();
        
    }
    
}
