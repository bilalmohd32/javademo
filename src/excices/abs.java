package excices;

abstract class banking{
	
	abstract void withdra();
	
}

class upi extends banking{
	
	void withdra() {
		System.out.println("your amount withdra by upi");
	}
}

class netbanking extends banking{
	
	void withdra() {
		System.out.println("yor amount withdra from netbanking");
	}
}

class slip extends banking{
	void withdra() {
		System.out.println("your balance is");
	}
}


public class abs{
		public static void main(String[] args) {
		// TODO Auto-generated method stub

			
			slip s1=new slip();
			s1.withdra();
			
			upi u1=new upi();
			u1.withdra();
			// anonimus way to
			new netbanking().withdra();
			
			
	}
}

