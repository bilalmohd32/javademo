package excices;

abstract class bank{
  	abstract void loan();

  	void atm() {
		
		System.out.println("your eligbile to atm card");
	}
}

class home extends bank{
	
	void loan() {
		System.out.println("your eligible for home loan");
		
	}
	
	
}

class car extends bank{
	
	void loan() {
		
		System.out.println("your eliglible to car loan");
		
	}
}


public class Abstac {
public static void main(String[] args) {
 
	car c1=new car();
	c1.loan();
	c1.atm();

	home h1=new home();
	h1.loan();
	h1.atm();
	
	
	
	}

}
