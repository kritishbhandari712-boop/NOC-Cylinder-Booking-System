class CommercialCylinder extends LPGCylinder{
    private String businessLicense;
    private int  quantity;
    
    CommercialCylinder(String Booking_ID,String  cylinderId, String cylinderType, double basePrice, double weight,String month,String businessLicense, int quantity){
        super(Booking_ID,cylinderId, cylinderType, basePrice,  weight,month);
        // applying validation 
        if(!businessLicense.isEmpty()){
        this.businessLicense=businessLicense;
    }
    else{
        System.out.println("Invalid Business License");
    }
    if(quantity>0){
        this.quantity=quantity;
    }
    else{
        System.out.println("Invalid quantity Should Be greater than Zero");
    }
    }
    // all of getter method
    String getbusinessLicense(){
        return businessLicense;
    }
    int getquantity(){
        return quantity;
    }
    // all of setter method\
    void setbusinessLicense(String businessLicense){
        if(!businessLicense.isEmpty()){
        this.businessLicense=businessLicense;
    }
    else{
        System.out.println("BusinessLicense Should not be empty");
    }
    }
    void setquantity(int quantity){
        if(quantity>0){
        this.quantity=quantity;
    }
    else{
        System.out.println("Quantity Should not be empty");
    }
    }
    
    @Override
    double calculateFinalPrice(){
        if(quantity >= 10){
    return quantity*(getbasePrice() - (0.1 * getbasePrice()));
    }
      else if(quantity >= 5){
    return quantity*(getbasePrice() - (0.03 * getbasePrice()));
    }
       else{
    return getbasePrice()*quantity;
    }
        
    }
    @Override
    void display(){
    System.out.println("Booking ID: " +getBooking_ID());
    System.out.println("Cylinder ID: " + getCylinderId());
    System.out.println("Cylinder Type: " + getcylinderType());
    System.out.println("Base Price: " + getbasePrice());
    System.out.println("Weight: " + getweight());
    System.out.println("Month : " + getmonth());
    System.out.println("Business License: " + businessLicense);
    System.out.println("Quantity: " + quantity);
    System.out.println("Final Price: " + calculateFinalPrice());
    }
    
}