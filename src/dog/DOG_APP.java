package dog;
import java.util.ArrayList;

public class DOG_APP {
	
	/*
	public static ArrayList<Integer> getDogWeights(ArrayList<Dog> dogs)
	/*
	{
		ArrayList<Integer> results = new ArrayList<Integer>();
		for (Dog d: dogs)
		{
			results.add(d.getWeight());
		}
		
		return results;
	}
	
	public static ArrayList<String> getDogNames(ArrayList<Dog> dogs)
	{
		ArrayList<String> results = new ArrayList<String>();
		for (Dog d: dogs)
		{
			results.add(d.getName());
		}
		return results;
	}
	
	
	public static int totalWeight(ArrayList<Dog> dogs)
	{
		int sum = 0;
		ArrayList<Integer> weights = getDogWeights(dogs);
		
		for (int w: weights)
		{
			System.out.printf("Weights %d\n", w);
			sum += w;
		}
		System.out.println("Weights is " + weights);
		System.out.println("Total weight is " + sum);
		return sum;
	}
	*/
	
	
	public static void main(String[] args)    
	{
		
//		System.out.println("Hello hell");
//		System.out.println("First dogs name is " + bambi.getName());
//		System.out.println("Second dogs name is " + boomer.getName());
//
//		int combinedWeight = (bambi.getWeight()) + (boomer.getWeight());
//		System.out.println("Their total weight is: " + combinedWeight);
//		System.out.println("Boomer goes on diet");
//		int newWeight = boomer.getWeight() - 5;
//		boomer.setWeight(newWeight);
//		System.out.println("after setWeight newWeight = " + newWeight);
//		
//		String boomerNewName = "AnthonyBoomer";
//		boomer.setName(boomerNewName);
//		System.out.println("after callling setName boomerNewName = " + boomerNewName);
//	
//		combinedWeight = (bambi.getWeight()) + (boomer.getWeight());
//		System.out.println("Their new total weight is: " + combinedWeight);
//		
//		System.out.println("Total dogs known is + " + Dog.dogCounts);
//		Dog happy = new Dog("Happy", 90);
//		System.out.println("Total dogs known is + " + Dog.dogCounts);
//		
//		
//		
//		System.out.println("boomer name is " + boomer.getName());
//		doBoomer(boomer);
//		
//
//		System.out.println("boomer name is " + boomer.getName());
		/*
		ArrayList<Dog> myDogs = new ArrayList<Dog>();
		Dog boomer = new Dog("Boomer", 45);
		Dog bambi = new Dog("Bambi", 30);
		Dog popo = new Dog("Popo", 15);
		Dog happy = new Dog("Happy", 70);
		
		myDogs.add(boomer);	
		myDogs.add(bambi);	
		myDogs.add(popo);
		myDogs.add(happy);
		
//		for (int i = 0; i < myDogs.size(); i++)
//		{
//			Dog currentDog =  myDogs.get(i);
//			System.out.printf("Dogs #%d name is: %s\n", i+1, currentDog.getName());
//		}
//		
//		
//		System.out.println("");
//		for (Dog d: myDogs)
//		{
//			System.out.println("Dogs name is: " + d.getName());
//		}
		
		
		ArrayList<String> names = getDogNames(myDogs);
		
		for (String n: names)
		{
			System.out.printf("name %s\n", n);
		}
		int sum = totalWeight(myDogs);
		System.out.println("Total weight " + sum);
		// Rock paper scissor;
		//RPS.playRps();
		
		// GuessingGame
		//GuessingGame.playGuessingGame();
		
		// Password generator;
		//Password.main();
		
		// Word Multiplier
		//WordMultiplier.main();
		
		// ATM Machine
		//AtmMachine.main();
		
		// Word Encrypter
		//WordEncrypter.main();
		
		// Number Analyzer
		//NumberAnalyzer.main(args);
		
		// List Maker
		///*/
		//ArrayList<String> userWords = ListMaker.getWordsFromUser();
		ListMaker.main();
	}
	static void doBoomer(Dog dog) {
		dog.setName("Hahahaha");
	}
	
}
