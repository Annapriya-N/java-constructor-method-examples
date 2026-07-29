package contructor_demo;

public class constructorPLUSmethod {
	
	constructorPLUSmethod() //Constructor --> it will work after new construcrorPLUSmethod invoked
	{
		System.out.println("This is the constructor");
	}
	
	public void method1() //Method 
	{
		System.out.println("This is my method"); //This line will be print only when wee call the method explicitly 
	}

	public static void main(String[] args) {
		constructorPLUSmethod c1 = new constructorPLUSmethod();
		c1.method1(); // calling the method, to execute the flow mentioned in the method

	}

}
