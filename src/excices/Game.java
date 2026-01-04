package excices;
import java.util.Scanner;
public class Game {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

int money=5;

int target =7;
Scanner scan=new Scanner(System.in);

while(money>0) {
	  System.out.println("Enter your guessing number");
			
	          int user=scan.nextInt();   
	          if(user==target) {
	        	  
	        	  System.out.println("your won the game");
	        	  System.out.println("your balance money is:"+money) ;
	        	  
	        	  if(money==5) {
	        		  System.out.println("your genius won your first attempt");
	        		  
	        	  }
	        	  break;
	          }
	        
			
	          else if(user>target) {
	        	  System.out.println("your preduction is high");
	        	  
	        	  
	        	  money--;
	        	  
	        	  System.out.println("your bal is:"+ money);
	          }
	          
	          else if(user<target) {
	        	  System.out.println("your preduction is very low");
	        	  money--;
	        	  System.out.println("your bal is:"+ money);
	          }
	          
	          else if(money==0) {
	        	  System.out.println("you lose the game");
	        	  System.out.println("your balance is:"+ money);
	        	  System.out.println("dont'worry you can do it");
	        	  
	          }
		}

	}
}	
	
	
	



