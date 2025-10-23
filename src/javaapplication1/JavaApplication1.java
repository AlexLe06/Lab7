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
import javafx.application.Platform;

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
        pathCircle.setDuration(Duration.millis(12000));
        pathCircle.setPath(pathDirectionCircle);
        pathCircle.setNode(circle);
        pathCircle.setOrientation(PathTransition.OrientationType.ORTHOGONAL_TO_TANGENT);
        pathCircle.setCycleCount(1);
        pathCircle.setAutoReverse(false);
        
        
        PathTransition pathEllipse = new PathTransition();
        pathEllipse.setDuration(Duration.millis(1000));
        pathEllipse.setPath(line);
        pathEllipse.setNode(ellipse);
        pathEllipse.setCycleCount(2);
        pathEllipse.setAutoReverse(true);
        
        FadeTransition fadeTransition = new FadeTransition(Duration.millis(2000), ellipse); 
        fadeTransition.setFromValue(1);
        fadeTransition.setToValue(0);
        fadeTransition.setCycleCount(2);
        fadeTransition.setAutoReverse(true);
        
        
        ScaleTransition scaleTransition = new ScaleTransition(Duration.millis(1000), ellipse);
        scaleTransition.setByX(0.5);
        scaleTransition.setByY(0.5);
        scaleTransition.setCycleCount(2);
        scaleTransition.setAutoReverse(true);
        
        RotateTransition rotateTransition = new RotateTransition(Duration.millis(4000), ellipse);
        rotateTransition.setByAngle(360);
        rotateTransition.setCycleCount(1);
        rotateTransition.setAutoReverse(false);
        
        PauseTransition delay1 = new PauseTransition(Duration.millis(4000));
        delay1.setOnFinished(e -> {
            fadeTransition.stop();
            scaleTransition.play();
        });
        
        PauseTransition delay2 = new PauseTransition(Duration.millis(6000));
        delay2.setOnFinished(e -> {
            scaleTransition.stop();
            rotateTransition.play();
        });
        
        PauseTransition delay3 = new PauseTransition(Duration.millis(10000));
        delay3.setOnFinished(e -> {
            rotateTransition.stop();
            pathEllipse.play();
        });
        
        start.setOnMousePressed(e -> { 
            pathCircle.play();
            fadeTransition.play();
            delay1.play();
            delay2.play();
            delay3.play();
        });
        
        reset.setOnMousePressed(e -> {
            pathCircle.stop();
            fadeTransition.stop();
            delay1.stop();
            delay2.stop();
            delay3.stop();
            pathCircle.playFromStart();
            fadeTransition.playFromStart();
            delay1.playFromStart();
            delay2.playFromStart();
            delay3.playFromStart();
        });

        exit.setOnMousePressed(e -> {
            pathCircle.pause();
            fadeTransition.pause();
            delay1.pause();
            delay2.pause();
            delay3.pause();
        });
        
        root.getChildren().addAll(circle, rectangle, hbox, ellipse);
        Scene scene = new Scene(root, 600, 600);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
   
}


