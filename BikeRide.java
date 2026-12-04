package utility;

public class BikeRide extends Ride {

	private String bikeNumber;
	private boolean helmetProvided;
	
	public BikeRide() {
		super();
		
	}

	public BikeRide(int rideid, String custname, String bikeNumber, boolean helmetProvided) {
		super(rideid, custname);
		this.bikeNumber = bikeNumber;
		this.helmetProvided = helmetProvided;
	}

	
	public void display() {
		super.display();
		System.out.println("Enter the bike number:"+bikeNumber);
		System.out.println("Enter if Helmet Provided:"+helmetProvided);
	}

	public String toString() {

		return super.toString()+bikeNumber+"\n"+helmetProvided;
	}
	
	
	
	
}
