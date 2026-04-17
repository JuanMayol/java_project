import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class SpaceMemoryUI extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Create a button simulating a memory card
        Button cardButton = new Button("Select Star System");

        // Event Handler: What happens when the button is clicked/touched
        cardButton.setOnAction(event -> {
            cardButton.setText("Sirius Binary System Revealed!");
            cardButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        });

        // Setup the layout and scene
        StackPane root = new StackPane();
        root.getChildren().add(cardButton);
        Scene scene = new Scene(root, 300, 250);

        primaryStage.setTitle("Planetarium Memory Game UI");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
} 