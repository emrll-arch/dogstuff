package dog;
import java.util.Scanner;
//charat
//length

public class WordEncrypter {

	public static char numberToChar(int num)
	{
	
		if (num >= 1 && num <= 26)
		{
			char a = (char) ('a' + num);
			return a;
		}
		else {
			return '!';
		}
		
		
	}
	public static String encryptedWord(String userWord, int decodeKey)
	{
		// lets say word is "cat"
		
		String encryptedWord = "";
		int i = 0;
		
		while (i < userWord.length())
		{
			char currLetter = userWord.charAt(i);
			char encryptedLetter = (char)(currLetter + decodeKey);
			if (currLetter == 'z')
			{
				encryptedLetter -= 26;
			} 
			encryptedWord += encryptedLetter;
			i++;
		}
		return encryptedWord;
	}
	
	public static void main()
	{	
		Scanner kBoard = new Scanner(System.in);
		System.out.println("Enter a word.");
		String userWord = kBoard.next();
		String newWord = encryptedWord(userWord, 1);
		System.out.println("Your encrypted word is: " + newWord);
		newWord = encryptedWord(userWord, 2);
		System.out.println("Your encrypted word is: " + newWord);
		newWord = encryptedWord(userWord, 3);
		System.out.println("Your encrypted word is: " + newWord);
		
	}

}
