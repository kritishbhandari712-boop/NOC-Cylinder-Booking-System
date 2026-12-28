public abstract   class  LPGCylinder{
private String Booking_ID;
private String cylinderId;
private String cylinderType;
private double basePrice;
private double weight; 
private String month;
// constructor
// including validation so any wrong input wont pass
// throw new Illegal argument wont let the program run if the value initialization is wrong
LPGCylinder( String Booking_ID,String  cylinderId, String cylinderType, double basePrice, double weight,String month){
    if(!Booking_ID.isEmpty()){
    this.Booking_ID=Booking_ID;
    }
    else{
        throw new IllegalArgumentException("Invalid Booking_ID cant be empty");
    }
    if (cylinderId.matches("NOC-[0-9]+")) {
        this.cylinderId= cylinderId;
    }
    else {
        throw new IllegalArgumentException("Invalid Cylinder ID it must start with NOC-xxxx ex:NOC-123");
    }
    this.cylinderType=cylinderType;
    if(basePrice>0){
        this.basePrice=basePrice;
    }
    else{
        throw new IllegalArgumentException("Invalid base price. Price should be always positive greater than Zero");
    }
    if(weight>0){
    this.weight=weight;
    }
    else {
    throw new IllegalArgumentException("Invalid Weight It should be greater than Zero");
    }
    this.month=month;
}
LPGCylinder() { 
}
// all getter method
String getBooking_ID(){
    return Booking_ID;
}

String getCylinderId() {
        return cylinderId;
}

String getcylinderType(){
    return cylinderType;
}

double getbasePrice(){
        return basePrice;
}

double getweight(){
    return weight;
    
}
String getmonth(){
    return month;
}

//all of setter method
void setBooking_ID(){
    if(!Booking_ID.isEmpty()){
    this.Booking_ID=Booking_ID;
    }
    else{
        throw new IllegalArgumentException("Invalid Booking_ID cant be empty");
    }
}
 void setcylinderId(String cylinderId){
     if (cylinderId.matches("NOC-[0-9]+")){
         this.cylinderId=cylinderId;
     }
     else{
         System.out.println("Invalid Cylinder ID it must start with NOC-xxxx ex:NOC-123");
     }
 }
 
 void setcylinderType(String cylinderType){
     this.cylinderType=cylinderType;
 }
 void setbasePrice(double basePrice){
     if(basePrice>0){
         this.basePrice=basePrice;
     }
     else{
         System.out.println("Base price should exceed 0");
     }
 }
 
 void setweight(double weight){
     if(weight>0){
         this.weight=weight;
     }
     else{
         System.out.println("Invalid weight it should exceed 0Kg");
     }
 }
 void setmonth(String month){
     this.month=month;
 }
 abstract double calculateFinalPrice();
 abstract void display();
  
}