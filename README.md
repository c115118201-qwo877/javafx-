# 猜數字遊戲

用 JavaFX 寫的猜數字遊戲。電腦隨機選一個 1～100 的整數，玩家輸入數字來猜，程式會回答「太大了」或「太小了」，並記錄猜了幾次。

<p align="center">
  <img src="screenshot.png" alt="執行畫面：猜到一半" width="380">
  &nbsp;
  <img src="screenshot-win.png" alt="執行畫面：猜中了" width="380">
</p>

## 程式檔案

| 檔案 | 說明 |
| --- | --- |
| [`AppGuessNumber.java`](src/main/java/mis/javafxguessnumber/AppGuessNumber.java) | 畫面和按鈕事件：讀取輸入、交給 `GuessGame`，再把結果顯示出來 |
| [`GuessGame.java`](src/main/java/mis/javafxguessnumber/GuessGame.java) | 計算類別：產生答案、判斷猜的數字太大或太小、記錄次數和答案的範圍，沒有任何畫面元件 |
| [`style.css`](src/main/resources/css/style.css) | 畫面的顏色、字體、圓角和陰影 |

`GuessGame` 的方法：

| 方法 | 作用 |
| --- | --- |
| `GuessGame()` | 建構子，用 `(int) (Math.random() * 100) + 1` 產生 1～100 的答案 |
| `guess(int n)` | 傳回「太大了」、「太小了」或「答對了！」，並把次數加 1 |
| `getCount()` | 傳回猜了幾次 |
| `restart()` | 產生新的答案，次數歸零 |
| `getLow()` / `getHigh()` | 答案目前可能的範圍 |
| `isInRange(int n)` | `n` 是不是 1～100 之間的數字 |
| `isFinished()` | 這一局是不是已經猜中 |


## 作者
資訊管理一乙 陳玨澔
<!-- 當我在寫 https://github.com/qwo877/GateFlow 這種東西時 我卻被要求 且固定的去做這東西.... 我到底在幹嘛? -->
