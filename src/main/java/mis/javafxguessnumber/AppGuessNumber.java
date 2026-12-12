package mis.javafxguessnumber;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

/*當我在寫 https://github.com/qwo877/GateFlow 這種東西時 我卻被要求 且固定的去做這東西....
* 我到底在幹嘛?
*/

public class AppGuessNumber extends Application {

    private static final double CARD_WIDTH = 400;  
    private static final double BAR_WIDTH = 320;   

    private final GuessGame game = new GuessGame(); 

    // 元件
    private TextField guessField;    
    private Button guessButton;      
    private Button restartButton;    
    private Label rangeLabel;        
    private Region rangeFill;        
    private Label hintLabel;         
    private Label countLabel;        
    private FlowPane historyPane;    

    @Override
    public void start(Stage stage) {

        Label title = new Label("猜數字");
        title.setId("title");
        Label subtitle = new Label("我心裡想了一個 1～100 的整數，猜猜看！");
        subtitle.getStyleClass().add("subtitle");
        VBox titleBox = new VBox(2, title, subtitle);
        titleBox.setAlignment(Pos.CENTER);

        Label rangeCaption = new Label("答案的範圍");
        rangeCaption.getStyleClass().add("caption");
        rangeLabel = new Label();
        rangeLabel.setId("rangeLabel");

        rangeFill = new Region();
        rangeFill.setId("rangeFill");
        rangeFill.setPrefHeight(10);
        Pane rangeTrack = new Pane(rangeFill);   
        rangeTrack.setId("rangeTrack");
        rangeTrack.setPrefSize(BAR_WIDTH, 10);
        rangeTrack.setMaxSize(BAR_WIDTH, 10);

        VBox rangeBox = new VBox(4, rangeCaption, rangeLabel, rangeTrack);
        rangeBox.setAlignment(Pos.CENTER);

        guessField = new TextField();
        guessField.setId("guessField");
        guessField.setPromptText("輸入 1～100");
        guessField.setOnAction(e -> onGuess());   

        guessButton = new Button("猜");
        guessButton.setId("guessButton");
        guessButton.setOnAction(e -> onGuess());

        HBox inputRow = new HBox(10, guessField, guessButton);
        inputRow.setAlignment(Pos.CENTER);

        hintLabel = new Label();
        hintLabel.setId("hintLabel");
        hintLabel.setWrapText(true);
        hintLabel.setAlignment(Pos.CENTER);
        hintLabel.setTextAlignment(TextAlignment.CENTER);
        hintLabel.setMaxWidth(BAR_WIDTH);
        countLabel = new Label();
        countLabel.setId("countLabel");

        VBox resultBox = new VBox(4, hintLabel, countLabel);
        resultBox.setAlignment(Pos.CENTER);

        Label historyCaption = new Label("猜過的數字");
        historyCaption.getStyleClass().add("caption");
        historyPane = new FlowPane(6, 6);
        historyPane.setId("historyPane");
        historyPane.setAlignment(Pos.CENTER);
        historyPane.setPrefWrapLength(BAR_WIDTH);

        VBox historyBox = new VBox(6, historyCaption, historyPane);
        historyBox.setAlignment(Pos.CENTER);

        restartButton = new Button("重新開始");
        restartButton.setId("restartButton");
        restartButton.setOnAction(e -> onRestart());

        VBox card = new VBox(20, titleBox, rangeBox, inputRow, resultBox, historyBox, restartButton);
        card.setId("card");
        card.setAlignment(Pos.TOP_CENTER);
        card.setPrefWidth(CARD_WIDTH);
        card.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);

        StackPane root = new StackPane(card);
        Scene scene = new Scene(root, 480, 660);

        scene.getStylesheets().add(getClass().getResource("/css/style.css").toExternalForm());

        stage.setTitle("猜數字遊戲");
        stage.setScene(scene);
        stage.setMinWidth(460);
        stage.setMinHeight(640);
        stage.show();

        showNewGame("我想好一個數字了，開始猜吧！");
    }

    private void onGuess() {
        try {
            int n = Integer.parseInt(guessField.getText().trim());
            if (!game.isInRange(n)) {
                showHint("請輸入 1～100 之間的數字！", "hint-error");
                guessField.selectAll();
                guessField.requestFocus();
                return;
            }

            String result = game.guess(n);

            addHistory(n, result);
            updateRange();
            if (game.isFinished()) {
                showHint(result + "答案就是 " + n, "hint-win");
                countLabel.setText("你總共猜了 " + game.getCount() + " 次");
                endGame();
            } else {
                if (result.equals("太大了")) {
                    showHint(result + "，再小一點", "hint-high");
                } else {
                    showHint(result + "，再大一點", "hint-low");
                }
                countLabel.setText("已經猜了 " + game.getCount() + " 次");
                guessField.clear();
                guessField.requestFocus();
            }

        } catch (NumberFormatException ex) {
            showHint("請輸入數字！", "hint-error");
            guessField.selectAll();
            guessField.requestFocus();
        }
    }

    private void onRestart() {
        game.restart();
        showNewGame("換了一個新的數字，再猜一次吧！");
    }

    private void showNewGame(String message) {
        historyPane.getChildren().setAll(placeholder());
        guessField.clear();
        guessField.setDisable(false);
        guessButton.setDisable(false);
        restartButton.getStyleClass().remove("primary");
        restartButton.setDefaultButton(false);

        showHint(message, "hint-info");
        countLabel.setText("已經猜了 " + game.getCount() + " 次");
        updateRange();
        guessField.requestFocus();

        System.out.println("（測試用）這一局的答案是 " + game.getAnswer());
    }

    private void endGame() {
        guessField.setDisable(true);
        guessButton.setDisable(true);
        restartButton.getStyleClass().add("primary");
        restartButton.setDefaultButton(true);
        restartButton.requestFocus();
    }

    private void showHint(String text, String styleClass) {
        hintLabel.getStyleClass().removeAll("hint-info", "hint-high", "hint-low", "hint-win", "hint-error");
        hintLabel.getStyleClass().add(styleClass);
        hintLabel.setText(text);
    }

    private void updateRange() {
        int low = game.getLow();
        int high = game.getHigh();
        rangeLabel.setText(low == high ? String.valueOf(low) : low + " ～ " + high);

        rangeFill.setLayoutX(BAR_WIDTH * (low - 1) / 100);
        rangeFill.setPrefWidth(BAR_WIDTH * (high - low + 1) / 100);
    }

    private void addHistory(int n, String result) {
        if (game.getCount() == 1) {
            historyPane.getChildren().clear();
        }
        Label chip = new Label();
        chip.getStyleClass().add("chip");
        if (result.equals("太大了")) {
            chip.setText(n + " 太大");
            chip.getStyleClass().add("too-big");
        } else if (result.equals("太小了")) {
            chip.setText(n + " 太小");
            chip.getStyleClass().add("too-small");
        } else {
            chip.setText(n + " 答對");
            chip.getStyleClass().add("correct");
        }
        historyPane.getChildren().add(chip);
    }

    private Label placeholder() {
        Label label = new Label("還沒有猜過");
        label.getStyleClass().add("placeholder");
        return label;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
