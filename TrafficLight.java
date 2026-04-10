import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class TrafficLight extends Application {

    @Override
    public void start(Stage stage) {

        Circle redCircle = new Circle(30);
        redCircle.setFill(Color.RED);
        redCircle.setStroke(Color.DARKGRAY);
        redCircle.setStrokeWidth(2);

        Circle yellowCircle = new Circle(30);
        yellowCircle.setFill(Color.YELLOW);
        yellowCircle.setStroke(Color.DARKGRAY);
        yellowCircle.setStrokeWidth(2);

        Circle greenCircle = new Circle(30);
        greenCircle.setFill(Color.GREEN);
        greenCircle.setStroke(Color.DARKGRAY);
        greenCircle.setStrokeWidth(2);

        VBox vbox = new VBox(5); // spacing = 5
        vbox.setPadding(new Insets(20)); // padding = 20
        vbox.setAlignment(Pos.CENTER); // centered

        vbox.getChildren().addAll(redCircle, yellowCircle, greenCircle);

        Scene scene = new Scene(vbox, 200, 300);
        stage.setTitle("VBox Circles");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}