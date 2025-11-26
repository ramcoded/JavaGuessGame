import java.util.Scanner;
public class GuessGame {
    Scanner scanner = new Scanner(System.in);
    int[] guessNumber = {1,1,1,0,0};
    boolean isGameOver = false;
    int numberOfHits = 0;
    int numberOfCorrectHits = 0;

    public void playGame() {
        while(!isGameOver) {
            System.out.print("Guess a number: ");
            int playerGuess = scanner.nextInt();

            if(guessNumber[playerGuess] == 1) {
                System.out.println("It's a hit");
                guessNumber[playerGuess] = 99;
                numberOfHits++;
                numberOfCorrectHits++;
            }
            else if(guessNumber[playerGuess] == 0) {
                System.out.println("It's a miss");
                numberOfHits++;
            }
            else if(guessNumber[playerGuess] == 99){
                System.out.println("You input the same number again! try again.");
            }
            else {
                System.out.println("Not a number or Out of Bounds.");
            }


            if(numberOfHits == 3) {
                System.out.println("Game is Over! You lost!");
                isGameOver = true;
            }
            else if(numberOfCorrectHits >= 2) {
                System.out.println("Game is Over! You Win!");
                isGameOver = true;
            }
        }
    }
}
