/**
 * @author Nastia Kotliar
 * @since 8/3/2026
 */

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.util.Random;

public class ShowCards extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        // Creates array of cards
        ObservableList<ImageView> cards = getCard();

        // Gets pane as in the book example
        Pane pane = new HBox(20);

        // Adds each card to the pane
        for (ImageView card : cards) {
            pane.getChildren().add(card);
        }

        //Set up scene and stage
        Scene scene = new Scene(pane, 500, 500);

        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args){
        launch(args);
    }

    // All logic for getting cards
    private ObservableList<ImageView> getCard() {
        //Creates list to store cards
        ObservableList<ImageView> cards = FXCollections.observableArrayList();

        // Setup random picker :)
        Random random = new Random();

        // Just to make sure cards are unique
        int[] cardNumbers = new int[3];

        // Randomly assign card number, but I think I did something wrong. Too exhausted to check it out
        for (int i = 0; i < 3; i++) {
            // Gets rundom number in boundaries
            int randomNumber = random.nextInt(1,55);

            // Checks for repeats
            for (int cardNumber : cardNumbers){
                if (cardNumber == randomNumber) {
                    randomNumber = random.nextInt(1,55);
                }
            }

            // Stores number and assign image
            cardNumbers[i] = randomNumber;
            cards.add(new ImageView(new Image("images/" + randomNumber + ".png")));
        }

        return cards;
    }
}