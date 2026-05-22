class Bill{
    //Implement your code here
    public double findPrice(int itemId){
        if(itemId==1001){
            return 25;
        }
        else if(itemId==1002){
            return 20;
        }
        else if(itemId==1003){
            return 23;
        }
        else if(itemId==1004){
            return 18;
        }
        else{
            return 0;
        }
    }
    
    public double findPrice(String brandName, String itemType, int size){
        if(brandName.equals("Puma")){
            if(itemType.equals("T-shirt") && (size==34 || size==36)){
                return 25;
            }
            else if(itemType.equals("Skirt") && (size==38 || size==40)){
                return 20;
            }
            else{
                return 0;
            }
        }
        else if(brandName.equals("Reebok")){
            if(itemType.equals("T-shirt") && (size==34 || size==36)){
                return 23;
            }
            else if(itemType.equals("Skirt") && (size==38 || size == 40)){
                return 18;
            }
            else{
                return 0;
            }
        }
        else{
            return 0;
        }
    }
}

class MethodOverloadingAssignment1 {

	public static void main(String[] args) {
		
		Bill bill = new Bill();
		
		double price = bill.findPrice(1001);
		if(price>0)
		    System.out.println("Price of the selected item is $"+price);
		else
		    System.out.println("The Item Id is invalid");
		
		price = bill.findPrice("Reebok","T-shirt",34);
		if(price>0)
		    System.out.println("Price of the selected item is $"+price);
		else
		    System.out.println("The values are not valid");
	}
	
}
