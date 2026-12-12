package mis.javafxguessnumber;

public class GuessGame {

    private int answer;        
    private int count;         
    private int low;           
    private int high;          
    private boolean finished;  

    public GuessGame() {
        restart();
    }

    public String guess(int n) {
        count++;
        if (n > answer) {
            high = Math.min(high, n - 1);   
            return "太大了";
        } else if (n < answer) {
            low = Math.max(low, n + 1);     
            return "太小了";
        } else {
            low = answer;
            high = answer;
            finished = true;
            return "答對了！";
        }
    }

    public int getCount() {
        return count;
    }

    public void restart() {
        answer = (int) (Math.random() * 100) + 1;   
        count = 0;
        low = 1;
        high = 100;
        finished = false;
    }

    public boolean isInRange(int n) {
        return n >= 1 && n <= 100;
    }

    public int getLow() {
        return low;
    }

    public int getHigh() {
        return high;
    }

    public boolean isFinished() {
        return finished;
    }

    public int getAnswer() {
        return answer;
    }
}
