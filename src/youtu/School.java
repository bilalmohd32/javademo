package youtu;
import java.util.Scanner;
public class School {

	
	static void passorfail(int num) {
		
		if(250<num) {
			
			System.out.println("pass");
			
		}
		
		else {
			
			System.out.println("fail");
		}
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scan =new Scanner(System.in);

		System.out.println("enter mark");
	 int total= scan.nextInt();
		
	 
	 School sc=new School();
	 sc.passorfail(total);
	 
	 
	 
	 
	}

}
