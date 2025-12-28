package dog;

public class Account {
	private int balance;
	private String name;
	
	Account(int balance, String name)
	{
		this.setBalance(balance);
		this.name = name;
	}

	public int getBalance() {
		return balance;
	}

	public void setBalance(int balance) {
		this.balance = balance;
	}
	public String getName() {
		return name;
	}
}
