package dog;
import java.util.Scanner;
import java.util.Random;

public class RPS {

// NEVER change these values, or you have to fix up code !
private static int PAPER = 1;
private static int SCISSOR = 2;
private static int ROCK = 3;

public static String choiceIntToStr(int choice)
{
	String result = "";
	if (choice == PAPER)
	{
		result = "Paper";
	}
	else if (choice == SCISSOR)
	{
		result = "Scissors";
	}
	else if (choice == ROCK)
	{
		result = "Rock";
	}
	return result;
}

public static int choiceStrToInt(String choiceStr)
{
	int result = 0;
	if (choiceStr.equals("paper"))
	{
		result = PAPER;
	}
	else if (choiceStr.equals("scissors"))
	{
		result = SCISSOR;
	}
	else if (choiceStr.equals("rock"))
	{
		result = ROCK;
	}
	return result;
}

// decideWinner computes the winner and return a Game status message
public static String decideWinner(int playerChoice, int aiChoice)
{
	String result;
	
	if ((playerChoice == ROCK && aiChoice == SCISSOR) ||
	    (playerChoice == SCISSOR && aiChoice == PAPER) ||
	    (playerChoice == PAPER && aiChoice == ROCK))
	{
		result =  "Player won";
	}
	else {
		result = "AI won";
	}
	
	result += "The ";
	return result;
		
}

public static void playRps()
{
	
	
	Scanner kBoard = new Scanner(System.in);
	System.out.println("Welcome to Rock, Paper, Scissors!\n");
	
	// generate computer move
	// -------------------------------------------
	int aiChoiceValue = (int)(Math.random()*2.9) + 1;
	String aiChoice = " ";
	aiChoice = RPS.choiceIntToStr(aiChoiceValue);
	System.out.println("Rock, Paper, or Scissors?");
	
	// keep asking input until its correct
	// --------------------------------------------------------
	String playerChoice = "";
	int playerChoiceValue = 0;
	int i = 0;
	while(playerChoiceValue < PAPER || playerChoiceValue > ROCK) 
	{
		System.out.println("iteration " + i);
		playerChoice = kBoard.next();
		playerChoice = playerChoice.toLowerCase();
		playerChoiceValue = RPS.choiceStrToInt(playerChoice);
		
		i += 1;
	}
	System.out.println("computer chooses: " + aiChoice + "\n");
	
	// after while loop playerChoiceValue is now a valid int PAPER,SCISSOR, or ROCK
	
	
	//playerChoiceValue is good, decide winner
	//------------------------------------------------------------
	String gameResult = RPS.decideWinner(playerChoiceValue, aiChoiceValue);
	System.out.println(gameResult);
	return;

  }
}
