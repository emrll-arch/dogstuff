package dog;

public class Password {
	
	// numberToChar
	// input: number 1 to 26
	// output: returns 'a' - 'z' conversion of number
	// if input is out of range returns '!' as error
	
	public static char numberToChar(int num)
	{
	
		if (num >= 1 && num <= 26)
		{
			char a = (char) ('a' + num - 1);
			return a;
		}
		else {
			return '!';
		}
		
		
	}
	public static String genPass()
	{
		String result = "";
		int i = 8;
		double num2 = 0.0;
		while (i>0)
		{
			int num = (int)(Math.random()*26) + 1;
			result += Character.toString(Password.numberToChar(num));
			num2 += 1;
			i -= 1;
		}
		System.out.println("Num is " + num2);
		return result;
	}
	
	public static void main() {
		
		String a = Password.genPass();
		System.out.println("Random password is " + a); 
		return;
	}

}
