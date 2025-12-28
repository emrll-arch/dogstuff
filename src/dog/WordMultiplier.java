package dog;
import java.util.Scanner;

public class WordMultiplier {
	
	public static String wordMulitplier(String userWord, int userNumber) {
		String result = "";
		int orgNumber = userNumber;
		// loop counter
		int i = 0;
		
		
		while(userNumber > 0)
		{
			//// only add - if not first time in loop
			//if (i > 0)
			//{
			//	result += "-";
			//}
			
			result += userWord + "-";
			userNumber -= 1;
			i += 1;
		}
		
		result = result.substring(0,result.length()-1);
		int indexOfDash = result.indexOf('-');
		//System.out.printf("Index of the first dash - is" + indexOfDash + "\n");
		//System.out.printf("Substring following the dash " + result.substring(indexOfDash+1) + "\n");
		return result;
	}
	
	
	public static void main()
	{
		Scanner kBoard = new Scanner(System.in);
		System.out.println("Enter in a word.");
		String userWord = kBoard.next();
		
		System.out.println("Enter in a number.");
		int userNumber = kBoard.nextInt();
		
		String end = wordMulitplier(userWord, userNumber);
		System.out.println(end);
	}
	
	

}