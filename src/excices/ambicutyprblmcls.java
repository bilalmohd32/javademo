package excices;

class Uniq{
	void display(int a, double b ) {
		System.out.println(a+b);
		
	}
}

class Staff extends Uniq{
	
	void display(double b,int a) {
		System.out.println(a+b);
	}
}


public class ambicutyprblmcls {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Staff st=new Staff();
		st.display(19, 1.5);
		
	}

}
