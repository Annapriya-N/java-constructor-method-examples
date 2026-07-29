package contructor_demo;

public class ParameterizedConstructor {
	int number;
	String name;
	ParameterizedConstructor(String name, int number)
	{
		this.name = name;
		this.number= number;

	}
	
	public static void main(String[] args) {
		ParameterizedConstructor p1 = new ParameterizedConstructor("Anna",500);
		System.out.println(p1.name);
		System.out.println(p1.number);
	}

}
