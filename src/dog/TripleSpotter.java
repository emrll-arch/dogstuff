package dog;
import java.util.Scanner;

public class TripleSpotter {
	public static void main(String[] args)
	{
		boolean triple = false;
		int numOfAppearances = 1;
		int prevNum = 0;
		Scanner kBoard = new Scanner(System.in);
		while (true)
		{
			System.out.println("Enter a number: ");
			int userNum = kBoard.nextInt();
			if (prevNum == userNum)
			{
				//System.out.println("double");
				numOfAppearances++;
			}
			else {
				numOfAppearances = 1;
			}
			prevNum = userNum;
			if (numOfAppearances == 3)
			{
				System.out.println("triple");
				numOfAppearances = 0;
			}
		}
	}
}
