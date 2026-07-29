package contructor_demo;

public class thisConstructor {
	int num; 
	String city; 
	
	thisConstructor(int num,String city)
	{
		this.city = city;   // this.city → the variable inside the class
		this.num = num;     // this.num → the variable inside the class.
		//if we use " city = city ; // Java gets confused: which 'city'?
		
	}

	public static void main(String[] args) {
		thisConstructor t1 = new thisConstructor(23,"Chennai");
		System.out.println(t1.city+" " + t1.num);

	}

}
