package contructor_demo;

public class NoArgumentConstructor {
	String  name;  // Added the parameter of the constructor
	int Age ;   // Added the parameter of the constructor
	
	NoArgumentConstructor()
	{
		 name ="Anna"; //Added argument to the parameter
		 Age = 23; //Added argument to the parameter
	}

	
	public static void main(String[] args)
	{
		NoArgumentConstructor n1 = new NoArgumentConstructor(); // no argument are passing the object that in case it will be called as no argument constructor
		System.out.println(n1.name);
		System.out.println(n1.Age);
	}

}
