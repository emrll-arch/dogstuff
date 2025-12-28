package dog;
import java.util.Scanner;
public class AtmMachine {
	public static void main()
	{
		Scanner kBoard = new Scanner(System.in);
		System.out.println("Hello, and welcome to the ATM!\nYou currently have 100$ in your bank account, what would you like to do?\nPress 'b' to see your balance, 'd' to deposit, and 'w' to widthdrawl.");
		Account person1 = new Account(100, "Boomer");
		Account person2 = new Account(100, "Doomer");
		
		System.out.println("Select p1 or p2.");
		Account currentAccount = null;
		String accountUser = kBoard.next();
		
		if (accountUser.equals("p1"))
		{
			currentAccount = person1;
		}
		else if (accountUser.equals("p2"))
		{
			currentAccount = person2;
		}
		else {
			System.out.println("There is no account that goes by the name " + "'" + accountUser + "'");
			System.exit(1);
		}
		
		while(true)
		{
			System.out.println("Current account is: " + currentAccount.getName());
			
			System.out.println("What would you like to do now.\nPress 'b', 'd', 'w', 'p1', 'p2':\n");
			String userChoice = kBoard.next();
		    if (userChoice.equals("b"))
			{
				System.out.println("Your balance is: " + currentAccount.getBalance());

			}
		    else if (userChoice.equals("d"))
			{
				System.out.println("How much would you like to deposit?");
				int depositAmount = kBoard.nextInt();
				currentAccount.setBalance(currentAccount.getBalance() + depositAmount);
				System.out.println("\nYour balance is now: " + currentAccount.getBalance() + "\n");

			}
			else if (userChoice.equals("w"))
			{
				System.out.println("How much would you like to widthdrawl?");
				int widthdrawlAmount = kBoard.nextInt();
				currentAccount.setBalance(currentAccount.getBalance() - widthdrawlAmount);
				System.out.println("\nYour balance is now: " + currentAccount.getBalance());
			}
			else if (userChoice.equals("p1"))
			{
				currentAccount = person1;
			}
			else if (userChoice.equals("p2"))
			{
				currentAccount = person2;
			}
			else if (userChoice.equals("exit"))
			{
				System.out.println("Thank you for using the ATM!");
				break;
			}
		}
		
	}

}
