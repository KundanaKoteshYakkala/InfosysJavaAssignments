package FinalBigCode;
class Asset {
	//Implement your code here
	private String assetId;
	private String assetName;
	private String assetExpiry;
	
	public Asset(String assetId, String assetName, String assetExpiry) {
		setAssetId(assetId);
		this.assetName = assetName;
		this.assetExpiry = assetExpiry;
	}
	
	public String getAssetId() {
		return assetId;
	}
	public void setAssetId(String assetId) {
		String regex = "(DSK|LTP|IPH)-[0-9]{6}([Hh]|[Ll])";
		if(assetId.matches(regex)) this.assetId = assetId;
	}
	
	public String getAssetName() {
		return assetName;
	}
	public void setAssetName(String assetName) {
		this.assetName = assetName;
	}
	
	public String getAssetExpiry() {
		return assetExpiry;
	}
	public void setAssetExpiry(String assetExpiry) {
		this.assetExpiry = assetExpiry;
	}
	
	//Do not modify the code given below
	@Override
	public String toString() {
		return "Asset Id: "+getAssetId()+", Asset Name: "+getAssetName()+", Asset Expiry: "+getAssetExpiry();
	}
}

class Resources {
	//Implement your code here
	public static int getMonth(String month) {
		String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
		int i=0;
		for(;i<months.length;i++) {
			if(month.equals(months[i])) break;
		}
		if(i == months.length)return 0;
		return i+1;
	}
}

class InvalidAssetsException extends Exception{
	//Implement your code here
	public InvalidAssetsException(String message) {
		super(message);
	}
}

class InvalidExperienceException extends Exception{
	//Implement your code here
	public InvalidExperienceException(String message) {
		super(message);
	}
}

abstract class Employee {
	//Implement your code here
	private String employeeId;
	private String employeeName;
	private double salary;
	private static int contractIdCounter;
	private static int permenantIdCounter;
	static {
		contractIdCounter = 10000;
		permenantIdCounter = 10000;
	}
	
	public Employee(String employeeName) {
		setEmployeeName(employeeName);
		if(this instanceof PermanentEmployee) {
			employeeId = "E" + ++permenantIdCounter;
		}
		else {
			employeeId = "C" + ++contractIdCounter;
		}
	}
	
	abstract public void calculateSalary(float salaryFactor);
	
	public String getEmployeeId() {
		return employeeId;
	}
	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}
	
	public String getEmployeeName() {
		return employeeName;
	}
	public void setEmployeeName(String employeeName) {
		String regex = "([A-Z][a-zA-Z]+)( {1}[A-Z][a-zA-Z]+){1,}";
		if(employeeName.matches(regex)) this.employeeName = employeeName;
	}
	
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		if(salary>0) this.salary = salary;
		else this.salary = 0;
	}
	
	public static int getContractIdCounter() {
		return contractIdCounter;
	}
	public static void setContractIdCounter(int contractIdCounter) {
		Employee.contractIdCounter = contractIdCounter;
	}
	
	public static int getPermenantIdCounter() {
		return permenantIdCounter;
	}
	public static void setPermenantIdCounter(int permenantIdCounter) {
		Employee.permenantIdCounter = permenantIdCounter;
	}
	
	//Do not modify the code given below
	@Override
	public String toString() {
		return "Employee Id: "+getEmployeeId()+", Employee Name: "+getEmployeeName();
	}
}

class ContractEmployee extends Employee{
    //Implement your code here
	private double wagePerHour;
	
	public ContractEmployee(String employeeName, double wagePerHour) {
		super(employeeName);
		this.wagePerHour = wagePerHour;
	}
	
	public void calculateSalary(float hoursWorked) {
		double total = wagePerHour*hoursWorked;
		double deduction = 0;
		if(hoursWorked<190) {
			deduction = (wagePerHour/2)*(190-hoursWorked);
		}
		setSalary(Math.round(total-deduction));
	}
	
	public double getWagePerHour() {
		return wagePerHour;
	}
	public void setWagePerHour(double wagePerHour) {
		this.wagePerHour = wagePerHour;
	}
	
	//Do not modify the code given below
	@Override 
	public String toString() { 
	  	return "Employee Id: "+getEmployeeId()+", Employee Name: "+getEmployeeName()+", Wage Per Hour: "+getWagePerHour(); 
	}
}

class PermanentEmployee extends Employee {
	//Implement your code here
	private double basicPay;
	private String[] salaryComponents;
	private float experience;
	private Asset[] assets;
	
	public PermanentEmployee(String employeeName, double basicPay, String[] salaryComponents, Asset[] assets) {
		super(employeeName);
		this.basicPay = basicPay;
		this.salaryComponents = salaryComponents;
		this.assets = assets;
	}
	
	public double calculateBonus(float experience) throws InvalidExperienceException{
		if(experience>=2.5f && experience<4.0f) return 2550;
		else if(experience>=4.0f && experience<8.0f) return 5000;
		else if(experience>=8.0f && experience<12.0f) return 8750;
		else if(experience>=12.0f) return 13000;
		else throw new InvalidExperienceException("A minimum of 2.5 years is required for bonus");
	}
	
	public void calculateSalary(float experience) {
		this.experience = experience;
		//bonus calculartion:
		double bonus = 0;
		try {
			bonus = calculateBonus(experience);
		}
		catch(InvalidExperienceException e) {
			bonus = 0;
		}
		finally {
			//DA and HRA calculation:
			double DA = 0, HRA = 0;
			for(int i=0;i<2;i++) {
				if(salaryComponents[i].charAt(0) == 'D') {
					DA = Double.parseDouble(salaryComponents[i].substring(salaryComponents[i].length()-2, salaryComponents[i].length()));
				}
				else {
					HRA = Double.parseDouble(salaryComponents[i].substring(salaryComponents[i].length()-2, salaryComponents[i].length()));
				}
			}
			double da = basicPay*(DA/100.0);
			double hra = basicPay*(HRA/100.0);
			setSalary(Math.round(basicPay+bonus+da+hra));
		}
	}
	
	public Asset[] getAssetsByDate(String lastDate) throws InvalidAssetsException {
		Asset[] finalAssets = new Asset[assets.length];
		int index = 0;
		Resources r = new Resources();
		int yearL = Integer.parseInt(lastDate.substring(0,4));
		String month = lastDate.substring(5,8);
		int monthL = r.getMonth(month);
		int dateL = Integer.parseInt(lastDate.substring(9,11));
		
		for(int i=0;i<assets.length;i++) {
			String expiry = assets[i].getAssetExpiry();
			int yearC = Integer.parseInt(expiry.substring(0,4));
			month = expiry.substring(5,8);
			int monthC = r.getMonth(month);
			int dateC = Integer.parseInt(expiry.substring(9,11));
			
			if(yearC<yearL) {
				finalAssets[index] = assets[i];
				index++;
			}
			else if(yearC==yearL){
			    if(monthC<monthL) {
			    	finalAssets[index] = assets[i];
			    	index++;
			    }
			    else if(monthC==monthL){
			        if(dateC<=dateL) {
			        	finalAssets[index] = assets[i];
			        	index++;
			        }
			    }
			}
		}
		int i=0;
		for(;i<finalAssets.length;i++) {
			if(finalAssets[i] != null) break;
		}
		if(i==finalAssets.length) throw  new InvalidAssetsException("No assets found for the given criteria!");
		return finalAssets;
	}
	
	public double getBasicPay() {
		return basicPay;
	}
	public void setBasicPay(double basicPay) {
		this.basicPay = basicPay;
	}
	
	public String[] getSalaryComponents() {
		return salaryComponents;
	}
	public void setSalaryComponents(String[] salaryComponents) {
		this.salaryComponents = salaryComponents;
	}
	
	public float getExperience() {
		return experience;
	}
	public void setExperience(float experience) {
		this.experience = experience;
	}
	
	public Asset[] getAssets() {
		return assets;
	}
	public void setAssets(Asset[] assets) {
		this.assets = assets;
	}
	
	//Do not modify the code given below
	@Override
	public String toString() {
		return "Employee Id: "+getEmployeeId()+", Employee Name: "+getEmployeeName()+", Basic Pay: "+getBasicPay()+", Salary Components: "+getSalaryComponents()+", Assets: "+getAssets();
	}
}

class Admin {
	//Implement your code here
	public void generateSalarySlip(Employee[] employees, float[] salaryFactor) {
		for(int i=0;i<employees.length;i++) {
			employees[i].calculateSalary(salaryFactor[i]);
		}
	}
	
	public int generateAssetsReport(Employee[] employees, String lastDate) {
		int count = 0;
		for(int i=0;i<employees.length;i++) {
			Asset[] assets = null;
			if(employees[i] instanceof PermanentEmployee) {
				PermanentEmployee p = (PermanentEmployee)employees[i];
				try {
					assets = p.getAssetsByDate(lastDate);
				}
				catch(InvalidAssetsException e) {
					count = -1;
				}
				finally {
					if(count == -1) return count;
					for(int j=0;j<assets.length;j++) {
						if(assets[j] != null) count++;
					}
				}
			}
		}
		return count;
	}
	
	public String[] generateAssetsReport(Employee[] employees, char assetCategory) {
		String[] assetIds = new String[3*employees.length];
		int index = 0;
		for(int i=0;i<employees.length;i++) {
			if(employees[i] instanceof PermanentEmployee) {
				PermanentEmployee p = (PermanentEmployee)employees[i];
				for(int j=0;j<p.getAssets().length;j++) {
					String ch = ""+p.getAssets()[j].getAssetId().charAt(0);
					String aC = ""+assetCategory;
					if(ch.equalsIgnoreCase(aC) ) {
						assetIds[index] = p.getAssets()[j].getAssetId();
						index++;
					}
				}
			}
		}
		return assetIds;
	}
}

class IntegratedAssignment{
    public static void main(String[] args) {
    	Admin admin = new Admin();
    	
    	Asset asset1 = null;
    	Asset asset2 = null;
    	Asset asset3 = null;
    	Asset asset4 = null;
    	Asset asset5 = null;
    	Asset asset6 = null;
    	Asset asset7 = null;
    	Asset asset8 = null;
    	Asset asset9 = null;
    	Asset asset10 = null;
    	
    	PermanentEmployee permanentEmployee1 = null;
    	PermanentEmployee permanentEmployee2 = null;
    	PermanentEmployee permanentEmployee3 = null;
    	PermanentEmployee permanentEmployee4 = null;
    	PermanentEmployee permanentEmployee5 = null;
		
		ContractEmployee contractEmployee1 = null;
		ContractEmployee contractEmployee2 = null;
		
		Employee[] employees = null;
		float[] salaryFactor = null;
		
		try {
			asset1 = new Asset("DSK-876761L", "Dell-Desktop", "2020-Dec-01");
	    	asset2 = new Asset("DSK-876762L", "Acer-Desktop", "2021-Mar-31");
	    	asset3 = new Asset("DSK-876763L", "Dell-Desktop", "2022-Jun-12");
	    	asset4 = new Asset("LTP-987123H", "Dell-Laptop", "2021-Dec-31");
	    	asset5 = new Asset("LTP-987124h", "Dell-Laptop", "2021-Sep-20");
	    	asset6 = new Asset("LTP-987125L", "HP-Laptop", "2022-Oct-25");
	    	asset7 = new Asset("LTP-987126l", "HP-Laptop", "2021-Oct-02");
	    	asset8 = new Asset("IPH-110110h", "VoIP", "2021-Dec-12");
	    	asset9 = new Asset("IPH-1101201h", "VoIP", "2020-Dec-31");
	    	asset10 = new Asset("IPH-110130h", "VoIP", "2020-Nov-30");
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
		System.out.println("Details of all available assets");
		System.out.println();
		
		try {
			Asset[] assets = { asset1, asset2, asset3, asset4, asset5, asset6, asset7, asset8, asset9, asset10 };
			int counter = 1;
			for (Asset asset : assets) {
				System.out.println("Details of asset"+counter++);
				System.out.println("\tAsset Id: "+asset.getAssetId());
				System.out.println("\tAsset Name: "+asset.getAssetName());
				System.out.println("\tAsset Valid Till: "+asset.getAssetExpiry());
				System.out.println();
			}
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
		System.out.println("Correcting all the invalid assetIds");
		System.out.println();
		
		try {
			asset9.setAssetId("IPH-110120h");
			System.out.println("Details of asset9");
			System.out.println("\tAsset Id: "+asset9.getAssetId());
			System.out.println("\tAsset Name: "+asset9.getAssetName());
			System.out.println("\tAsset Valid Till: "+asset9.getAssetExpiry());
			System.out.println();
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
		try {
			permanentEmployee1 = new PermanentEmployee("Roger Fed", 15500.0, new String[] {"DA-50","HRA-40"}, new Asset[] {asset1, asset10});
			permanentEmployee2 = new PermanentEmployee("Serena W", 14000.0, new String[] {"DA-40","HRA-40"}, new Asset[] {asset6, asset9});
			permanentEmployee3 = new PermanentEmployee("James Peter", 18500.0, new String[] {"DA-50","HRA-45"}, new Asset[] {asset4});
			permanentEmployee4 = new PermanentEmployee("Catherine Maria", 20000.0, new String[] {"DA-50","HRA-45"}, new Asset[] {asset2, asset5});
			permanentEmployee5 = new PermanentEmployee("Jobin Nick", 21000.0, new String[] {"DA-50","HRA-50"}, null);

			contractEmployee1 = new ContractEmployee("Rafael N", 70);			
			contractEmployee2 = new ContractEmployee("Ricky Neol", 72.5);
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
		System.out.println();
		System.out.println("Initiating salary calculation...");
		
		try {
			employees = new Employee[] { permanentEmployee1, permanentEmployee2, permanentEmployee3, permanentEmployee4, permanentEmployee5,
					contractEmployee1, contractEmployee2 };
			salaryFactor = new float[] { 3.9f, 2.3f, 4f, 8.1f, 12.5f, 189, 211 };
			
			admin.generateSalarySlip(employees, salaryFactor);
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
		permanentEmployee5.setSalary(-1);
		
		System.out.println();
		System.out.println("Details of employees");
		System.out.println();
		
		try {
			int pCounter = 1, cCounter = 1;
			for (Employee employee : employees) {
				if (employee instanceof PermanentEmployee) {
					PermanentEmployee permanentEmployee = (PermanentEmployee) employee;
					System.out.println("Details of permanentEmployee"+pCounter++);
					System.out.println("\tEmployee Id: "+permanentEmployee.getEmployeeId());
					System.out.println("\tEmployee Name: "+permanentEmployee.getEmployeeName());
					System.out.println("\tSalary: "+permanentEmployee.getSalary());	
					System.out.println("\tExperience: "+permanentEmployee.getExperience());	
					System.out.print("\tAssets Allocated: ");
					if (permanentEmployee.getAssets() != null) {
						for (Asset asset : permanentEmployee.getAssets()) {
							System.out.print(asset.getAssetId()+" ");
						}
						System.out.println();
					}
					else
						System.out.println("No assets allocated!");
				}
				else {
					System.out.println("Details of contractEmployee"+cCounter++);
					System.out.println("\tEmployee Id: "+employee.getEmployeeId());
					System.out.println("\tEmployee Name: "+employee.getEmployeeName());
					System.out.println("\tSalary: "+employee.getSalary());
				}
				System.out.println();
			}
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
		System.out.println();	
		System.out.println("Reports");
		System.out.println();
		
		try {
			
			employees = new Employee[] { permanentEmployee1, permanentEmployee2, permanentEmployee3, permanentEmployee4,
					contractEmployee1, contractEmployee2 };
			
			int assetCount = admin.generateAssetsReport(employees, "2021-Dec-31");
			if (assetCount >= 0)
				System.out.println("Number of allocated assets expiring on or before 2021-Dec-31: "+assetCount);
			else
				System.out.println("Sorry, report cannot be generated!");
			
			System.out.println();
			
			assetCount = admin.generateAssetsReport(employees, "2020-Sep-30");
			if (assetCount >= 0)
				System.out.println("Number of allocated assets expiring on or before 2020-Sep-30: "+assetCount);
			else
				System.out.println("Sorry, report cannot be generated!");
						
			System.out.println();
			
			
			String[] desktopAssetIds = admin.generateAssetsReport(employees, 'D');

			System.out.println("All the allocated desktop assets");
			for (String assetId : desktopAssetIds) {
				if (assetId != null)
					System.out.println("\t"+assetId);
			}
			
			System.out.println();
			
			String[] laptopAssetIds = admin.generateAssetsReport(employees, 'L');
			
			System.out.println("All the allocated laptop assets");
			for (String assetId : laptopAssetIds) {
				if (assetId != null)
					System.out.println("\t"+assetId);
			}
			
			System.out.println();
			
		
			String[] voipAssetIds = admin.generateAssetsReport(employees, 'i');
			
			System.out.println("All the allocated VoIP assets");
			for (String assetId : voipAssetIds) {
				if (assetId != null)
					System.out.println("\t"+assetId);
			}
			
			System.out.println();
					
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
    }
}
