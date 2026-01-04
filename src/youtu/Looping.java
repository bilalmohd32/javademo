
package youtu;
import java.util.Scanner;



public class Looping {

	public static void main(String[] args) {
		
		
		int n;

		Scanner scan=new Scanner(System.in);
		System.out.println("enter the number");
		
		n=scan.nextInt();
		
		int i=n;
		while( i<=n) {
			if(i%2!=0) {
				
			System.out.println(n+"its odd");	
			}
			
			else {
				System.out.println(n+"its even");
			}
			i++;
		}
		
		}
		

	}


