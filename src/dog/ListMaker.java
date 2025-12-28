package dog;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Arrays;
public class ListMaker {
	
	
	public static ArrayList<String> getWordsFromUser()
	{
		Scanner kBoard = new Scanner(System.in);
		ArrayList<String> players = new ArrayList<String>();
		
		   
		while (true)
		{
			System.out.println("Enter a name for the raffle: ");
			String item = kBoard.next();
			if (item.equals("done"))
			{
				break;
			}
			players.add(String.valueOf(item));
		}
		
		
		return players;
	}
	
	//Input: Array of Numbers, int number
	//Output: Array of Numbers without number.
	
	//list: [1, 2, 3, 4]
	//new list for number = "4": [1, 2, 3]
	public static ArrayList<Integer> numberListFilter(ArrayList<Integer> list, int number)
	{
		ArrayList<Integer> newList = new ArrayList<Integer>();
		for (int i = 0; i < list.size(); i++)
		{		
			if (list.get(i) != number)
			{
				newList.add(list.get(i));
			}
		}
		return newList;
	}
	
	public static ArrayList<Integer> getIntsFromUser()
	{
		Scanner kBoard = new Scanner(System.in);
		ArrayList<Integer> players = new ArrayList<Integer>();
		
		   
		while (true)
		{
			System.out.println("Enter a number: ");
			int item = kBoard.nextInt();
			if  (item == 0)
			{
				break;
			}
			players.add(item);
		}
		return players;
	}
	
	public static int Max(int a, int b)
	{
		if (a >= b)
		{
			return a;
		}
		else
			return b;
	}
	
	
	// finds the maximum int an an array of ints
	// Input: Array of ints
	// Output: the max of the array
	public static int maxOfArray(ArrayList<Integer> list)
	{
		int max = list.get(0);
		for (int i = 1; i < list.size(); i++)
		{		
			if (list.get(i) >= max)
			{
				max = list.get(i);
			}
		}
		return max;
	}
	
	// boolean isWordInArray(ArrayList<Strinkg> , String searchWord )
	// returns true if searchWord is in the array
	// returns false if its not in the array
	public static boolean isWordInArray(ArrayList<String> list, String searchWord)
	{
		for (int i = 0; i < list.size(); i++)
		{
			String curWord = list.get(i);
			//System.out.println("my item is " + list.get(i));
			if (curWord.equals(searchWord))
			{
				return true;
			}
		}
		
		return false;
	}
	
	
	// function that takes
	//	input: array of strings,  string
	// 	output: index where the first occurence string appears in array, or -1 if its not in the array
	public static int indexOfWord(ArrayList<String> list, String string )
	{
		for (int i = 0; i < list.size(); i++)
		{
			String curWord = list.get(i);
			//System.out.println("my item is " + list.get(i));
			if (curWord.equals(string))
			{
				return i;
			} 
		}
		
		return -1;
	}
	
	// function that takes
		//	input: array of strings,  string
		// 	output: index where the last string appears in array, or -1 if its not in the array
		// [a, b, c , d, c ], c  , the function returns 4 
	public static int indexOfLastWord(ArrayList<String> list, String string )
	{
		for (int i = list.size() - 1; i >= 0; i--)
		{
			String curWord = list.get(i);
			//System.out.println("my item is " + list.get(i));
			if (curWord.equals(string))
			{
				return i;
			} 
		}
		
		return -1;
	}
	
	
	// countOfWords
	//	Returns the count of appearances of word in the array of words
	// Input: array of strings, string word.
	// Output: count of occurences of the word in the array
	public static int countOfWord(ArrayList<String> list, String word)
	{
		int count = 0;
		for (int i = 0; i < list.size(); i++)
		{
			String curWord = list.get(i);
			//System.out.println("my item is " + list.get(i));
			if (curWord.equals(word))
			{
				count++;
			} 
		}
		
		return count;
	}
	
//	public static int Max()
//	{
//		
//	}
	
	/*
	 *  [1, 2, 3, 4]
	 *  
	 *  list = ["a", "b", "c", "d"]
	 *  indices	 0    1    2    3	
	 *  
	 *   list.get(index)
	 *   list.get(2)
	 *   c
	 *  
	 */
	public static ArrayList<String> reverseList(ArrayList<String> list)
	{
		ArrayList<String> result = new ArrayList<String>();
		for (int i = list.size() - 1; i >= 0; i--)
		{
			//System.out.println("my item is " + list.get(i));
			result.add(list.get(i));
		}
		return result;
	}
	
	public static ArrayList<String> everyOtherWordList(ArrayList<String> list)
	{
		int i = 0;
		ArrayList<String> result = new ArrayList<String>();
		while (i < list.size())
		{
			//System.out.println("my item is " + list.get(i));
			if ((i % 2) == 0)
			{
				result.add(list.get(i)); 
			}
			i++;
		}
		return result;
	}
	
	public static ArrayList<Integer> conjoinedArray(ArrayList<Integer> list1, ArrayList<Integer> list2)
	{
		ArrayList<Integer> conjoinedArray = new ArrayList<Integer>();
		int i = 0;
		while (i < list1.size() || i < list2.size())
		{		
			if (i < list1.size())
			{
				conjoinedArray.add(list1.get(i));
			}
			
			
			if (i < list2.size())
			{
				conjoinedArray.add(list2.get(i));
			}
			i++;
		}
		return conjoinedArray;
	}
	// unit test for countOfWords
	public static void testCountOfWords() {
		ArrayList<String> list1 = new ArrayList<>(Arrays.asList("a", "b", "c", "a"));
		int count1 = countOfWord(list1, "b");
		assert (count1 == 1);
		
		int count2 = countOfWord(list1, "e");
		assert (count2 == 0);
		
		int count3 = countOfWord(list1, "a");
		assert (count3 == 2);
		
	}

	public static void main()
	{
//		ArrayList<String> players = getWordsFromUser();
		
		//ArrayList<Integer> numbers = getIntsFromUser();
		
		//int max = maxOfArray(numbers);
		
		ArrayList<Integer> numbers2 = new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7));
		ArrayList<Integer> numbers3 = new ArrayList<>(Arrays.asList(10,11,12));
		// [1, 10, 2, 11, 12]
		
		//ArrayList<Integer> pureList = numberListFilter(numbers, 0);
		
		ArrayList<Integer> conjoinedList = conjoinedArray(numbers2, numbers3);
//		
//		boolean checker = isWordInArray(players, "q"); 
//		
//		int index =  indexOfWord(players, "q"); 
//
//		int lastIndex =  indexOfLastWord(players, "q");
//		
//	
//		ArrayList<String> reversed = everyOtherWordList(players);
//		
		//System.out.println("Checker is: " + checker);
		
		//System.out.println("index is: " + lastIndex);
//		int count = countOfWord(players, "q");
//		
//		System.out.println("count is: " + count);
		
		// Run the tests for countOfWord
		testCountOfWords();
		//System.out.println("number is: " + numbers);
		//System.out.println("Max is: " + max);
		//System.out.println("the new list is: " + pureList);
		System.out.println("the new list is: " + conjoinedList);
	}

}
