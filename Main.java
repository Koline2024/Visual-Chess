import board.*;
import enums.pieceColour;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application implements Runnable{
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        
        Board board = new Board();
        Group root = new Group();
        root.getChildren().add(board.drawBoard(pieceColour.WHITE));
        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.show();

    }
}