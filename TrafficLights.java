import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.geometry.Insets; 


public class TrafficLights extends Application {

    private String currentLight = "";

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Traffic Light ");

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10));
        grid.setVgap(10);
        grid.setHgap(10);

        
        Canvas canvas = new Canvas(200, 300);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        drawLights(gc, currentLight);

        
        Button redButton = new Button("Red");
        Button yellowButton = new Button("Yellow");
        Button greenButton = new Button("Green");

     
        redButton.setOnAction(e -> {
            currentLight = "RED";
            drawLights(gc, currentLight);
        });

        yellowButton.setOnAction(e -> {
            currentLight = "YELLOW";
            drawLights(gc, currentLight);
        });

        greenButton.setOnAction(e -> {
            currentLight = "GREEN";
            drawLights(gc, currentLight);
        });

      
        grid.add(canvas, 0, 0, 3, 1);
        grid.add(redButton, 0, 1);
        grid.add(yellowButton, 1, 1);
        grid.add(greenButton, 2, 1);

        Scene scene = new Scene(grid, 250, 350);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void drawLights(GraphicsContext gc, String light) {
        gc.clearRect(0, 0, 200, 300);

        double x = 70;
        double y = 30;
        double radius = 60;

       
        gc.setFill(light.equals("RED") ? Color.RED : Color.DARKRED);
        gc.fillOval(x, y, radius, radius);

        
        gc.setFill(light.equals("YELLOW") ? Color.YELLOW : Color.GOLDENROD);
        gc.fillOval(x, y + 80, radius, radius);

        
        gc.setFill(light.equals("GREEN") ? Color.LIMEGREEN : Color.DARKGREEN);
        gc.fillOval(x, y + 160, radius, radius);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
