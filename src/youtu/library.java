package youtu;


class Lib{
	
	String name;
	
	String clas;
	
	String return_book;
	
	String book_name;
	
	String number;
	
	
	
	
	
}



public class library {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	
	Lib l1=new Lib();
	
	Lib l2=new Lib();
	
	
	l1.name="bilal";
	l1.clas="final year";
	l1.return_book="4";
	l1.book_name="english,maths,java,tamil";
	l1.number="6383743737";
	
	l2.name="ashik";
	l2.clas="first mech";
	l2.return_book="2";
	l2.book_name="mech, java";
	l2.number="8608696990";
	
	
	System.out.println(l2.name);
	System.out.println(l2.book_name);
	System.out.println(l2.clas);
	System.out.println(l2.return_book);
	System.out.println(l2.number);
	
	}
	

}
