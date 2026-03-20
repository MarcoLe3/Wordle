import java.util.Scanner;
import java.util.Arrays;

public class Board {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
    
        int row = 6;
        while (row != 0){
            String word = scanner.nextLine();
            if (word.length() != 5){
                System.out.println("not good");
            } else {
                CheckWord("Worde",word);
                row-=1;
            }
        }

        scanner.close();
    }

    public static void CheckWord(String GuessWord, String Word){
        int[] correct = new int[5];
        String lowerCaseGuessWord = GuessWord.toLowerCase();
        String lowerCaseWord = Word.toLowerCase();

        for (int i = 0; i < 5; i++){
            if (lowerCaseGuessWord.charAt(i) == lowerCaseWord.charAt(i)){
                correct[i] = 1;
            } else if (lowerCaseGuessWord.indexOf(lowerCaseWord.charAt(i)) != -1){
                correct[i] = 2;
            } else {
                correct[i] = 0;
            }

        }
        System.out.println(Arrays.toString(correct));
    }
}
