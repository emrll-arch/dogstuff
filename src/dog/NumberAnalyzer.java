package dog;
import java.util.Scanner;
import java.util.ArrayList;
// sum of numbers
// count of numbers entered
// the biggest number
public class NumberAnalyzer {
	public static int max(int a, int b)
	{
		if (a >= b)
		{
			return a;
		}
		else
		{
			return b;
		}
	}
	
	public static int min(int a, int b)
	{
		if (a <= b)
		{
			return a;
		}
		else
		{
			return b;
		}
	}
	
	
	public static void main(String[] args)
	{
		int sum = 0;
		int count = 0;
		int currentMax = Integer.MIN_VALUE;
		int currentMin = Integer.MAX_VALUE;
		Scanner kBoard = new Scanner(System.in);
		int userNumber = 0;
		ArrayList<String> myStrings = new ArrayList<String>();
		
		do {
			System.out.println("Enter a number:");
			userNumber = kBoard.nextInt();
			if (userNumber == 0)
			{
				break;
			}
			//userNumber += sum;
			sum += userNumber;
			count++;
			currentMax = NumberAnalyzer.max(currentMax, userNumber);
			currentMin = NumberAnalyzer.min(currentMin, userNumber);
			myStrings.add(String.valueOf(userNumber));
			
		} while (userNumber != 0);
		
		System.out.println("The sum of your numbers are: " + sum + "\n");
		System.out.println("You entered: " + (count) + " numbers");
		System.out.println("The biggest number you entered was: " + currentMax);
		System.out.println("The smallest number you entered was: " + currentMin);
		for (String s: myStrings)
		{
			System.out.println(s);
		}
		kBoard.close();
	}

}
