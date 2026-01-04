package excices;

class RiderBooking{
	
	private int Available=0;
	public synchronized void riderbooking(String name) {
		System.out.println(name+" driver waiting");
		if(Available==0) {
			try{wait();} catch(InterruptedException ex) {}
		}
		
		if(Available !=0) {
			System.out.println(name+" rider booked");
			Available--;	
		}
		}

	public synchronized void userbooking(String name) {
	try{Thread.sleep(3000);} catch(InterruptedException ex) {}	
	System.out.println(name+" your booking is waiting");	
	Available++;
	
	}
}

class Rider extends Thread{
	
	RiderBooking rid;
	private String name;
	
	Rider(RiderBooking rid,String name){
		
		this.rid=rid;
		this.name=name;
	}
	public void run() {
		rid.riderbooking(name);
	}
	
}

class User extends Thread{
	
	RiderBooking ride;
	String username;
	User(RiderBooking ride,String username){
		this.ride=ride;
		this.username=username;
	}
	public void run() {
		ride.userbooking(username);
	}
}

public class RealTimeprog {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		RiderBooking ride=new RiderBooking();
		
		Rider r1=new Rider(ride, "bilal");
		Rider r2=new Rider(ride, "kathir");
		Rider r3=new Rider(ride, "siva kumar");
		
		r1.start();
		r2.start();
		r3.start();
		
		User u1=new User(ride, "samantha");
		User u2=new User(ride, "hansika");
		u1.start();
		u2.start();
		
	}

}
