class Faculty{
    //Implement your code here
    private String name;
    private float basicSalary;
    private float bonusPercentage;
    private float carAllowancePercentage;
    
    public Faculty(String name, float basicSalary){
        this.name = name;
        this.basicSalary = basicSalary;
        bonusPercentage = 4f;
        carAllowancePercentage = 2.5f;
    }
    
    public double calculateSalary(){
        //double basicSal = basicSalary;
        //float bonus = basicSalary * (bonusPercentage/100f);
        //float carAllowance = basicSalary * (carAllowancePercentage/100f);
        //return (basicSalary + bonus + carAllowance);
        double amount = basicSalary * (1 + (bonusPercentage/100) + (carAllowancePercentage/100));
        return amount;
    }
    
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    
    public float getBasicSalary(){
        return basicSalary;
    }
    public void setBasicSalary(float basicSalary){
        this.basicSalary = basicSalary;
    }
    
    public float getBonusPercentage(){
        return bonusPercentage;
    }
    public void setBonusPercentage(float bonusPercentage){
        this.bonusPercentage = bonusPercentage;
    }
    
    public float getCarAllowancePercentage(){
        return carAllowancePercentage;
    }
    public void setCarAllowancePercentage(float carAllowancePercentage){
        this.carAllowancePercentage = carAllowancePercentage;
    }
}

class OfficeStaff extends Faculty{
    //Implement your code here
    private String designation;
    public OfficeStaff(String name, float basicSalary, String designation){
        super(name, basicSalary);
        this.designation = designation;
    }
    
    public double calculateSalary(){
        double amount = super.calculateSalary();
        double additionalPay;
        if(designation.equals("Accountant")){
            additionalPay = 10000;
        }
        else if(designation.equals("Clerk")){
            additionalPay = 7000;
        }
        else if(designation.equals("Peon")){
            additionalPay = 4500;
        }
        else{
            additionalPay = 0;
        }
        
        return (amount + additionalPay);
    }
    
    public String getDesignation(){
        return designation;
    }
    public void setDesignation(String designation){
        this.designation = designation;
    }
}

class Teacher extends Faculty{
    //Implement your code here
    private String qualification;
    public Teacher(String name, float basicSalary, String qualification){
        super(name, basicSalary);
        this.qualification = qualification;
    }
    
    public double calculateSalary(){
        double amount = super.calculateSalary();
        double additionalPay;
        if(qualification.equals("Doctoral")){
            additionalPay = 20000;
        }
        else if(qualification.equals("Masters")){
            additionalPay = 18000;
        }
        else if(qualification.equals("Bachelors")){
            additionalPay = 15500;
        }
        else if(qualification.equals("Associate")){
            additionalPay = 10000;
        }
        else{
            additionalPay = 0;
        }
        
        return (amount + additionalPay);
    }
    
    public String getQualification(){
        return qualification;
    }
    public void setQualification(String qualification){
        this.qualification = qualification;
    }
}


class MethodOverridingAssignment1 {
	public static void main(String[] args) {
		
		Teacher teacher = new Teacher("Caroline", 30500f, "Masters");
		OfficeStaff officeStaff = new OfficeStaff("James", 24000f, "Accountant");
		
		System.out.println("Teacher Details\n***************");
		System.out.println("Name: "+teacher.getName());
		System.out.println("Qualification: "+teacher.getQualification());
		System.out.println("Total salary: $" + Math.round(teacher.calculateSalary()*100)/100.0); 
		System.out.println();

		System.out.println("Office Staff Details\n***************");
		System.out.println("Name: "+officeStaff.getName());
		System.out.println("Designation: "+officeStaff.getDesignation());
		System.out.println("Total salary: $" + Math.round(officeStaff.calculateSalary()*100)/100.0); 

        //Create more objects for testing your code   

	}
}
