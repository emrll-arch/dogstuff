package dog;

public class Dog {

	private String name;
	private int weight;

	static public int dogCounts = 0;

	Dog(String newname, int weight) {
		this.name = newname;
		this.weight = weight;
		Dog.dogCounts++;
	}

	public String getName() {
		return this.name;
	}

	public int getWeight() {
		return this.weight;
	}

	public void setWeight(int newWeight) {
		this.weight = newWeight;
		System.out.println("before newWeight = " + newWeight);
		newWeight = 100;
		System.out.println("after newWeight = " + newWeight);
	}

	public void setName(String name) {
		this.name = name;
		System.out.println("before name = " + name);
		name = "Boomer 2";
		;
		System.out.println("after name = " + name);
	}

}
