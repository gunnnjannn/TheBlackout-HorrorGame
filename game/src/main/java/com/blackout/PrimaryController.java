package com.blackout;

import javafx.animation.Animation;
import javafx.animation.TranslateTransition;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer; // NEW: Audio import
import javafx.scene.paint.Color; // NEW: Audio import
import javafx.util.Duration;

public class PrimaryController {

    @FXML private Label batteryLabel;
    @FXML private TextArea storyTextArea;
    @FXML private Button choice1Button;
    @FXML private Button choice2Button;
    @FXML private ImageView backgroundImageView; 
    @FXML private Button replayButton; 

    private GameManager gameManager;
    private int currentScene = 1;
    private TranslateTransition panAnimation;
    
    // NEW: Audio Players
    private MediaPlayer bgMusicPlayer;
    private MediaPlayer sfxPlayer;

    @FXML
    public void initialize() {
        gameManager = GameManager.getInstance();
        setSceneImage("basement.png"); 
        
        // Start the general creepy background music
        playBackgroundMusic("general.mp3");
        
        updateUI();
    }

    @FXML
    private void handleChoice1() {
        try {
            switch (currentScene) {
                case 1:
                    gameManager.getPlayer().drainBattery(15);
                    storyTextArea.setText("You blindly search the dusty shelves. You knock over a glass jar. It shatters loudly.\n\nYou didn't find anything useful, but whatever is in the house definitely heard you.");
                    playBackgroundMusic("duringsuspense.mp3");
                    choice1Button.setText("Hide under desk");
                    choice2Button.setText("Run to hallway");
                    currentScene = 2;
                    break;
                case 2:
                    gameManager.getPlayer().drainBattery(10);
                    storyTextArea.setText("You duck under a rotting desk and turn off your flashlight. Heavy footsteps slowly walk past you, then fade away.\n\nYou creep up to the hallway. There is an exit door, but it requires a key.");
                    
                    playBackgroundMusic("general.mp3");
                    setSceneImage("hallway.png"); 
                    choice1Button.setText("Search the Coat Closet");
                    choice2Button.setText("Search the Kitchen");
                    currentScene = 4;
                    break;
                case 3:
                    gameManager.getPlayer().drainBattery(10);
                    storyTextArea.setText("You walk away from the door to search. You knock over a glass jar in the dark. It shatters loudly.\n\nWhatever is in the house definitely heard you.");
                    setSceneImage("hallway.png"); 
                    choice1Button.setText("Hide under desk");
                    choice2Button.setText("Run down hallway");
                    currentScene = 2;
                    break;
                case 4:
                    gameManager.getPlayer().drainBattery(20);
                    gameManager.getPlayer().pickUpKey();
                    storyTextArea.setText("You search the closet. Dust chokes you, but your hand brushes against cold metal. You found the KEY!\n\nSuddenly, a grotesque figure blocks the hallway. It lunges!");
                    setSceneImage("closet.png"); 
                    
                    // NEW: Change the music to high suspense!
                    playBackgroundMusic("duringsuspense.mp3");
                    
                    choice1Button.setText("Throw Flashlight and Run");
                    choice2Button.setText("Dodge and Unlock Door");
                    currentScene = 5;
                    break;
                case 5:
                    gameManager.getPlayer().drainBattery(100); 
                    break;
                case 6: 
                    triggerGameOver("You try to melt into the shadows, but your terrified breathing gives you away.");
                    break;
            }
            updateUI();
        } catch (BatteryDeadException e) {
            triggerGameOver(e.getMessage());
        }
    }

    @FXML
    private void handleChoice2() {
        try {
            switch (currentScene) {
                case 1:
                    gameManager.getPlayer().drainBattery(5);
                    storyTextArea.setText("You feel along the cold stone wall until your hand hits a wooden door frame. The door is locked. \n\nYou need a key.");
                    setSceneImage("door.png"); 
                    choice1Button.setText("Go back and search");
                    choice2Button.setText("Kick the door");
                    currentScene = 3;
                    break;
                case 2:
                    gameManager.getPlayer().drainBattery(20);
                    storyTextArea.setText("You sprint blindly into the hallway. You trip over debris, dropping your flashlight. It flickers but stays on.\n\nYou see the exit door, but it's locked.");
                    setSceneImage("hallway.png"); 
                    choice1Button.setText("Search the Coat Closet");
                    choice2Button.setText("Search the Kitchen");
                    currentScene = 4;
                    break;
                case 3:
                    gameManager.getPlayer().drainBattery(30);
                    storyTextArea.setText("You kick the heavy wood. It doesn't budge, but the massive noise echoes through the house. \n\nHeavy footsteps are sprinting toward you!");
                    setSceneImage("monster.png"); 
                    
                    // NEW: High suspense music starts immediately!
                    playBackgroundMusic("duringsuspense.mp3");
                    
                    choice1Button.setText("Hide in the shadows");
                    choice2Button.setText("Brace for impact");
                    currentScene = 6;
                    break;
                case 4:
                    gameManager.getPlayer().drainBattery(15);
                    storyTextArea.setText("You search the kitchen. No key. Just rusty knives and dead rats. \n\nYou must keep looking.");
                    setSceneImage("kitchen.png"); 
                    break;
                case 5:
                    gameManager.getPlayer().drainBattery(10);
                    if (gameManager.getPlayer().hasKey()) {
                        triggerWin();
                    }
                    break;
                case 6:
                    triggerGameOver("The creature found you. You were too loud.");
                    break;
            }
            updateUI();
        } catch (BatteryDeadException e) {
            triggerGameOver(e.getMessage());
        }
    }

    @FXML
    private void handleReplay() {
        gameManager.resetGame();
        currentScene = 1;

        storyTextArea.setText("You wake up. It is pitch black.\nYour head is throbbing. You feel the cold metal of a heavy flashlight in your hand.\n\nWhere are you?");
        choice1Button.setText("Search the Room");
        choice2Button.setText("Feel for a Door");
        batteryLabel.setTextFill(Color.web("#39ff14")); 
        
        setSceneImage("basement.png"); 
        
        // NEW: Reset music back to general
        playBackgroundMusic("general.mp3");

        choice1Button.setDisable(false);
        choice2Button.setDisable(false);
        replayButton.setVisible(false); 

        updateUI();
    }

    private void updateUI() {
        batteryLabel.setText("Battery: " + gameManager.getPlayer().getBatteryLevel() + "%");
    }

    private void triggerGameOver(String reason) {
        storyTextArea.setText("GAME OVER.\n\n" + reason);
        batteryLabel.setText("Battery: DEAD");
        batteryLabel.setTextFill(Color.RED);
        setSceneImage("gameover.gif"); 
        
        // NEW: Stop background music and play death sound
        if (bgMusicPlayer != null) bgMusicPlayer.stop();
        playSoundEffect("gameover.mp3");
        
        choice1Button.setDisable(true);
        choice2Button.setDisable(true);
        replayButton.setVisible(true); 
    }

    private void triggerWin() {
        storyTextArea.setText("You jam the key into the lock, twist, and shove the door open. You tumble out into the cold night air.\n\nYOU SURVIVED.");
        batteryLabel.setText("STATUS: ESCAPED");
        batteryLabel.setTextFill(Color.web("#39ff14")); 
        setSceneImage("win.png"); 
        
        // Optionally stop music on win
        if (bgMusicPlayer != null) bgMusicPlayer.stop();
        
        choice1Button.setDisable(true);
        choice2Button.setDisable(true);
        replayButton.setVisible(true); 
    }

    private void startPanningAnimation() {
        if (panAnimation != null) {
            panAnimation.stop();
            backgroundImageView.setTranslateX(0); 
        }

        panAnimation = new TranslateTransition(Duration.seconds(15), backgroundImageView);
        panAnimation.setByX(-100); 
        panAnimation.setAutoReverse(true); 
        panAnimation.setCycleCount(Animation.INDEFINITE); 
        panAnimation.play();
    }

    private void setSceneImage(String imageName) {
        try {
            String imagePath = getClass().getResource("images/" + imageName).toExternalForm();
            backgroundImageView.setImage(new Image(imagePath));
            startPanningAnimation(); 
        } catch (Exception e) {
            System.out.println("Could not load image: " + imageName);
        }
    }

    // NEW: Background Music Helper (Loops indefinitely)
    private void playBackgroundMusic(String fileName) {
        try {
            if (bgMusicPlayer != null) {
                bgMusicPlayer.stop(); // Stop current track before playing new one
            }
            String path = getClass().getResource("audio/" + fileName).toExternalForm();
            bgMusicPlayer = new MediaPlayer(new Media(path));
            bgMusicPlayer.setCycleCount(MediaPlayer.INDEFINITE); // Loop forever
            bgMusicPlayer.play();
        } catch (Exception e) {
            System.out.println("Could not load music: " + fileName);
        }
    }

    // NEW: Sound Effect Helper (Plays exactly once)
    private void playSoundEffect(String fileName) {
        try {
            String path = getClass().getResource("audio/" + fileName).toExternalForm();
            sfxPlayer = new MediaPlayer(new Media(path));
            sfxPlayer.play();
        } catch (Exception e) {
            System.out.println("Could not load SFX: " + fileName);
        }
    }
}