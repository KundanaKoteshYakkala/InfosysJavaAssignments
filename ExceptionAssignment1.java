// Implement user defined exception classes
class InvalidCouponCodeException extends Exception{
    public InvalidCouponCodeException(String message){
        super(message);
    }
}

class InvalidDestinationException extends Exception{
    public InvalidDestinationException(String message){
        super(message);
    }
}

class InvalidTripPackageException extends Exception{
    public InvalidTripPackageException(String message){
        super(message);
    }
}

class BusBooking{
    //Implement your code here
    private int bookingId;
    private String destination;
    private String tripPackage;
    private double totalAmount;
    
    public BusBooking(int bookingId, String destination, String tripPackage){
        this.bookingId = bookingId;
        this.destination = destination;
        this.tripPackage = tripPackage;
        totalAmount = 0;
    }
    
    public double getTotalAmount(){
        return totalAmount;
    }
    public void setTotalAmount(double totalAmount){
        this.totalAmount = totalAmount;
    }
    
    public int getBookingId(){
        return bookingId;
    }
    public void setBookingId(int bookingId){
        this.bookingId = bookingId;
    }
    
    public String getDestination(){
        return destination;
    }
    public void setDestination(String destination){
        this.destination = destination;
    }
    
    public String getTripPackage(){
        return tripPackage;
    }
    public void setTripPackage(String tripPackage){
        this.tripPackage = tripPackage;
    }
    
    public String bookTrip(String couponCode, int numberOfMembers){
        try{
            String[] dest = {"Washington DC", "Philadelphia", "Orlando", "Boston", "Atlanta"};
            int i=0;
            for(;i<dest.length;i++){
                if(destination.equals(dest[i])){
                    break;
                }
            }
            if(i == dest.length){
                throw new InvalidDestinationException("Invalid destination");
            }
            
            if(tripPackage.equals("Regular")==false && tripPackage.equals("Premium")==false){
                throw new InvalidTripPackageException("Invalid package");
            } 
            
            validateCouponCode(couponCode, numberOfMembers);
            
            if(tripPackage.equals("Regular")){
                totalAmount = numberOfMembers*500.0;
            }
            else{
                totalAmount = numberOfMembers*800.0;
            }
        }
        catch(Exception e){
            return e.getMessage();
        }
        return "Booking successful";
    }
    
    public boolean validateCouponCode(String couponCode, int numberOfMembers) throws InvalidCouponCodeException{
        if(couponCode.equals("BIGBUS") && numberOfMembers>=10){
            return true;
        }
        else if(couponCode.equals("MAGICBUS") && numberOfMembers>=15){
            return true;
        }
        else{
            throw new InvalidCouponCodeException("Invalid coupon code");
        }
    }
}

class ExceptionAssignment1{
    public static void main(String[] args) {
		BusBooking booking = new BusBooking(101,"Orlando", "Regular");
		String result = booking.bookTrip("BIGBUS", 11);
		if(result.equals("Booking successful")){
			System.out.println(result);
			System.out.println("Total amount for the trip: " + booking.getTotalAmount());
		}
		else{
			System.out.println(result);
			System.out.println("Your booking was not successful, please try again!");
		}
	}
}