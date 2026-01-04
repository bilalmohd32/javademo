package excices;
import java.util.Scanner;

public class Find {

  static void evenorodd(int num) {
	  
	if(num %2==0) {
		System.out.println(num+"even number");
		
	}
	else {
		
		System.out.println(num+"odd number");
	}
	  
  } 
  
  
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scan=new Scanner(System.in);
		
		System.out.println("enter number");
		int num=scan.nextInt();
		
		Find f1=new Find();
		f1.evenorodd(num);
		
	}

}
