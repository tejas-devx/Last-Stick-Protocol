import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.FlowPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.util.Random;

public class MatrixCyberMatchstickFX extends Application {

    int matchsticks = 21;

    FlowPane matchPane = new FlowPane();
    Label status = new Label("Your Move");

    Random random = new Random();

    @Override
    public void start(Stage stage) {

        Canvas canvas = new Canvas(600,600);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        int columns = 60;
        int[] drops = new int[columns];

        new AnimationTimer() {
            public void handle(long now) {

                gc.setFill(Color.rgb(0,0,0,0.1));
                gc.fillRect(0,0,600,600);

                gc.setFill(Color.LIME);
                gc.setFont(Font.font(14));

                for(int i=0;i<columns;i++){

                    String text = String.valueOf((char)(random.nextInt(93)+33));

                    gc.fillText(text,i*10,drops[i]*10);

                    if(drops[i]*10>600 && random.nextDouble()>0.975){
                        drops[i]=0;
                    }

                    drops[i]++;
                }
            }
        }.start();


        Label title = new Label("CYBER MATCHSTICK AI");
        title.setStyle("-fx-text-fill:#00ff9f; -fx-font-size:28px; -fx-font-weight:bold;");

        status.setStyle("-fx-text-fill:white; -fx-font-size:16px;");

        matchPane.setAlignment(Pos.CENTER);
        matchPane.setHgap(4);
        matchPane.setVgap(4);

        drawMatchsticks();

        Button b1=createButton(1);
        Button b2=createButton(2);
        Button b3=createButton(3);
        Button b4=createButton(4);

        Button restart=new Button("Restart");
        restart.setStyle(buttonStyle());
        restart.setOnAction(e->restartGame());

        VBox gameUI=new VBox(15,title,matchPane,status,b1,b2,b3,b4,restart);
        gameUI.setAlignment(Pos.CENTER);

        StackPane root=new StackPane(canvas,gameUI);

        Scene scene=new Scene(root,600,600);

        stage.setTitle("Matrix Cyber Matchstick");
        stage.setScene(scene);
        stage.show();
    }

    Button createButton(int num){

        Button btn=new Button("Pick "+num);

        btn.setStyle(buttonStyle());

        btn.setOnAction(e->playerMove(num));

        return btn;
    }

    String buttonStyle(){

        return "-fx-background-color:black;"
                +"-fx-border-color:#00ff9f;"
                +"-fx-text-fill:#00ff9f;"
                +"-fx-font-size:14px;"
                +"-fx-padding:8 20;";
    }

    void drawMatchsticks(){

        matchPane.getChildren().clear();

        for(int i=0;i<matchsticks;i++){

            Label stick=new Label("|");

            stick.setStyle(
                    "-fx-text-fill:orange;"
                            +"-fx-font-size:22px;"
                            +"-fx-font-weight:bold;"
            );

            matchPane.getChildren().add(stick);
        }
    }

    void playerMove(int pick){

        if(pick>matchsticks || pick>4){
            status.setText("Invalid Move");
            return;
        }

        matchsticks-=pick;

        if(matchsticks==1){
            drawMatchsticks();
            status.setText("You took the last matchstick. YOU LOSE.");
            return;
        }

        int computerPick=5-pick;

        matchsticks-=computerPick;

        status.setText("Computer picked "+computerPick);

        drawMatchsticks();

        if(matchsticks==1){
            status.setText("Computer forced you to lose.");
        }
    }

    void restartGame(){

        matchsticks=21;
        status.setText("New Game Started");
        drawMatchsticks();
    }

    public static void main(String[] args){
        launch();
    }
}