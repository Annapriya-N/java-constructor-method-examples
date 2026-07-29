package contructor_demo;

public class defualtConstructorAndValue 
{
	 int Number;   // instance variable → default value = 0
	 String Name;  // instance variable → default value = null
	
	public static void main(String[] args) 
	{
		defualtConstructorAndValue d1 = new defualtConstructorAndValue();
		System.out.println(d1.Number); // prints 0
        System.out.println(d1.Name);   // prints null

	}

}

//Here we haven't created a constructor so when the object is created java will call the default constructor by nature
//if we haven't provided values for those constructor then default values will be passed in the terminal
