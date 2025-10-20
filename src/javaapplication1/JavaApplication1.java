 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication1;

import java.util.Random;
import javafx.animation.Animation;
import javafx.animation.FadeTransition;
import javafx.animation.PathTransition;
import javafx.animation.PauseTransition;
import javafx.animation.RotateTransition;
import javafx.animation.ScaleTransition;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Line;
import javafx.scene.shape.LineTo;
import javafx.scene.shape.MoveTo;
import javafx.scene.shape.Path;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 *
 * @author 2494377
 */
public class JavaApplication1 extends Application {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        Pane root = new Pane();
        
        Circle circle = new Circle(20, 20, 20);
        circle.setFill(Color.RED);
        double rectangleLayoutX = 20;
        double rectangleLayoutY = 20;
        double rectangleWidth = 560;
        double rectangleHeigth = 280;
        Rectangle rectangle = new Rectangle(rectangleLayoutX, rectangleLayoutY, rectangleWidth, rectangleHeigth);
        rectangle.setFill(null);
        rectangle.setStroke(Color.BLACK);
        Line line = new Line(300, 260, 300, 60);
        Ellipse ellipse = new Ellipse(300, 260, 60, 20);
        
        Button start = new Button("Start");
        Button exit = new Button("Exit");
        Button reset = new Button("Reset");
        
        HBox hbox = new HBox(start, exit, reset);
        hbox.setSpacing(40);
        hbox.setLayoutX(200);
        hbox.setLayoutY(450);
        
        Path pathDirectionCircle = new Path();
        pathDirectionCircle.getElements().addAll(
                new MoveTo(rectangleLayoutX, rectangleLayoutY),
                new LineTo(rectangleLayoutX + rectangleWidth, rectangleLayoutY),
                new LineTo(rectangleLayoutX + rectangleWidth, rectangleLayoutY + rectangleHeigth),
                new LineTo(rectangleLayoutX, rectangleLayoutY + rectangleHeigth),
                new LineTo(rectangleLayoutX, rectangleLayoutY)
        );
        
        
        PathTransition pathCircle = new PathTransition();
        pathCircle.setDuration(Duration.millis(10000));
        pathCircle.setPath(pathDirectionCircle);
        pathCircle.setNode(circle);
        pathCircle.setOrientation(PathTransition.OrientationType.ORTHOGONAL_TO_TANGENT);
        pathCircle.setCycleCount(Animation.INDEFINITE);
        pathCircle.setAutoReverse(false);
        
        
        PathTransition pathEllipse = new PathTransition();
        pathEllipse.setDuration(Duration.millis(3000));
        pathEllipse.setPath(line);
        pathEllipse.setNode(ellipse);
        pathEllipse.setCycleCount(Animation.INDEFINITE);
        pathEllipse.setAutoReverse(true);
        
        FadeTransition fadeTransition = new FadeTransition(Duration.millis(1000), ellipse); 
        fadeTransition.setFromValue(1);
        fadeTransition.setToValue(0);
        fadeTransition.setCycleCount(Animation.INDEFINITE);
        fadeTransition.setAutoReverse(true);
        
        
        ScaleTransition scaleTransition = new ScaleTransition(Duration.millis(2500), ellipse);
        scaleTransition.setByX(0.5);
        scaleTransition.setByY(0.5);
        scaleTransition.setCycleCount(Animation.INDEFINITE);
        scaleTransition.setAutoReverse(true);
        
        RotateTransition rotateTransition = new RotateTransition(Duration.millis(1000), ellipse);
        rotateTransition.setByAngle(360);
        rotateTransition.setCycleCount(Animation.INDEFINITE);
        rotateTransition.setAutoReverse(false);
        
        PauseTransition pause = new PauseTransition(Duration.millis(2500));
        
        
        
        start.setOnMousePressed(e -> { 
            pathCircle.play();
            pathEllipse.play();
            fadeTransition.play();
            rotateTransition.play();
            scaleTransition.play();
        });
        
        
        
        exit.setOnMousePressed(e -> {
           pathCircle.pause(); 
           pathEllipse.pause();
           fadeTransition.pause();
           scaleTransition.pause();
           rotateTransition.pause();
           
        });
        
        reset.setOnMousePressed(e -> {
            
        });
        
        root.getChildren().addAll(circle, rectangle, hbox, ellipse);
        Scene scene = new Scene(root, 600, 600);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
   
}


