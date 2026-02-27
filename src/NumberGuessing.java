
import java.util.Scanner;
import java.util.ArrayList;
public class NumberGuessing {

    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        int guess , random;
        int NumWins =0 , NumLoses =0;
        String PlayAgain = "Yes";
        
        while (PlayAgain.equals("Yes") || PlayAgain.equals("yes"))
        {
            random = (int)(Math.random()*100);
            boolean StillPlaying = true;
            int Attempts =0;
            ArrayList<Integer> UniqueGuesses = new ArrayList<>();
            System.out.println("The Generated Random Number is " + random);
            while (StillPlaying && Attempts <6) {
            System.out.println("Enter a number from 0 to 100 \" Attempts left are : " + (6 -Attempts) + " Attempts");
            guess = reader.nextInt();
            
            if (UniqueGuesses.contains(guess)) {
               System.out.println("You already guessed this number ! Try another one.");
               continue;
            }

            UniqueGuesses.add(guess);
            Attempts++;
            if (guess > random) 
            {
               System.out.println("Guess too large");
               System.out.println("Try one more time");
            }
            else if (guess < random)
            {
               System.out.println("Guess too small");
               System.out.println("Try one more time");
                    }
            else {
               System.out.println("You win!!"); 
               StillPlaying = false;
               NumWins++;
            }
        }
        if (StillPlaying) {
            System.out.println("Oops! you ran out of attempts and the number was " + random);
            NumLoses++;
        }
        System.out.println("Do you want to play again?"); 
        System.out.println("Please enter Yes or No"); 
        PlayAgain = reader.next();
      } 
      System.out.println("Thanks for playing");
      System.out.println("Hope you enjoyed your time Good bye!"); 
      System.out.println("You win " + NumWins + " time(s) during the whole rounds"); 
      System.out.println("You lost " + NumLoses + " time(s) during the whole rounds"); 
   }
}