package contructor_demo;

public class contructor_example1 {
	
	public contructor_example1() //constructor name should be class name here constructor_example is the constructor
	{
		System.out.println("This is my first constructor class");
	}

	public static void main(String[] args)
	{
      contructor_example1 exp1 = new contructor_example1(); //Once the new keyword invovled then class will automatically call the constructor
	 // If we call this way then console will throw a error -- >  exp1.contructor_example1();
	}

}
