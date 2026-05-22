class Point1 {
    //Implement your code here
    private double xCoordinate;
    private double yCoordinate;
    public Point1(double xCoordinate, double yCoordinate){
        this.xCoordinate = xCoordinate;
        this.yCoordinate = yCoordinate;
    }
    
    public double calculateDistance(){
        double distance = Math.pow(xCoordinate,2) + Math.pow(yCoordinate,2);
        distance = Math.sqrt(distance);
        return Math.round(distance*100.0)/100.0;
    }
    
    public double calculateDistance(Point1 point){
        double xDistance = Math.pow((xCoordinate - point.getxCoordinate()),2);
        double yDistance = Math.pow((yCoordinate - point.getyCoordinate()),2);
        double distance = Math.sqrt(xDistance + yDistance);
        return Math.round(distance*100.0)/100.0;
    }
    
    public double getxCoordinate(){
        return xCoordinate;
    }
    
    public void setxCoordinate(double xCoordinate){
        this.xCoordinate = xCoordinate;
    }
    
    public double getyCoordinate(){
        return yCoordinate;
    }
    
    public void setyCoordinate(double yCoordinate){
        this.yCoordinate = yCoordinate;
    }
}


class MethodOverloadingExercise1 {

	public static void main(String[] args) {
		Point1 point1 = new Point1(3.5, 1.5);
        Point1 point2 = new Point1(6, 4);
                                
        System.out.println("Distance of point1 from origin is "+point1.calculateDistance());
        System.out.println("Distance of point2 from origin is "+point2.calculateDistance());
        System.out.println("Distance of point1 from point2 is "+point1.calculateDistance(point2));
        
        //Create more objects for testing your code                

	}
}
