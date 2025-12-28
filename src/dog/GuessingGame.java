package dog;
import java.util.Scanner;

public class GuessingGame {
	
	
	public static String guessProximity(int playerGuess, int secretNumber)
	{
		String result  = "";
		if (playerGuess == secretNumber)
		{
			result = "you win!";
		}
		else if (playerGuess > (secretNumber))
		{
			result = "\nToo high!\n";
		}
		else if (playerGuess < (secretNumber))
		{
			result = "\nToo low!\n";
		}
		return result;
	}
	
	
	public static void playGuessingGame()
	{	
		int secretNumber = (int)(Math.random()*19.9) + 1;
		Scanner kBoard = new Scanner(System.in);
		
		
		System.out.println("Pick a number from 1 to 20. If you guess correctly, i'll give you a prize!\n");
		
		int playerGuess = 0;
		while (playerGuess != secretNumber)
		{
			playerGuess = kBoard.nextInt();
			String guess = "";
			guess = GuessingGame.guessProximity(playerGuess, secretNumber);
			System.out.println(guess);
		}
	}

}
