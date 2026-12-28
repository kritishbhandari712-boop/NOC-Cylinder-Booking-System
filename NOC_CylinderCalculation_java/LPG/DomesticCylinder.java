public class  DomesticCylinder extends  LPGCylinder{
    private double subsidyAmount;
    private String citizenshipNumber;
    private int total_booking;
    //
    DomesticCylinder( String Booking_ID,String cylinderId, String cylinderType, double basePrice, double weight, String month, double subsidyAmount, String citizenshipNumber, int total_booking){
        // using super since they are from parents class
        super(Booking_ID,cylinderId,cylinderType,basePrice,weight,month);
        if(subsidyAmount>0 && subsidyAmount<getbasePrice()){
            this.subsidyAmount=subsidyAmount;
        }
        else{
            System.out.println("Invalid Subsidy Should amount should exceed 0 and less than basePrice");
        }
        if(citizenshipNumber.matches("[0-9]{12}")){
            this.citizenshipNumber=citizenshipNumber;
        }
        else{
            System.out.println("Invalid CitizenshipNumber");
        }
        if(total_booking>0&&total_booking<=2){
            this.total_booking=total_booking;
        }
        else{
            System.out.println("Invalid Total Booking Should not exceed 2 cylinder per_month");
        }
    }
    //getter method
    double getsubsidyAmount()
    {
        return subsidyAmount;
    }
    
    String getcitizenshipNumber(){
        return citizenshipNumber;
    }
    
    int gettotal_booking(){
        return total_booking;
    }
    // all setter method
    void settotal_booking(int total_booking){
        if(total_booking>0&&total_booking<=2){
            this.total_booking=total_booking;
        }
        else{
            System.out.println("Invalid total booking");
        }
    }
    
    void setcitizenshipNumber(String citizenshipNumber){
        if(citizenshipNumber.matches("[0-9]{12}")){
            this.citizenshipNumber=citizenshipNumber;
        }
        else{
            System.out.println("Invalid Citizenship Number");
        }
    }
    
    void setsubsidyAmount(double subsidyAmount){
        if(subsidyAmount>0 && subsidyAmount<getbasePrice()){
            this.subsidyAmount=subsidyAmount;
        }
        else{
            System.out.println("Subsidy Amount must be greater than zero");
        }
    }
    // abstract method declared in the parents class
    @Override
    double calculateFinalPrice(){
    if (total_booking<=2){
            return  (getbasePrice()-subsidyAmount)*total_booking;
        }
        else{
            return (getbasePrice()*total_booking);
        }
    }
    // display all output
    @Override
    void display(){
    System.out.println("Booking ID: " +getBooking_ID());
    System.out.println("Cylinder ID: " + getCylinderId());
    System.out.println("Cylinder Type: " + getcylinderType());
    System.out.println("Base Price: " + getbasePrice());
    System.out.println("Weight: " + getweight());
    System.out.println("Month : " + getmonth());
    System.out.println("Subsidy Amount: " + subsidyAmount);
    System.out.println("Citizenship Number: " + citizenshipNumber);
    System.out.println("Total Booking: " + total_booking);
    System.out.println("Final Price: " + calculateFinalPrice());
    }
}