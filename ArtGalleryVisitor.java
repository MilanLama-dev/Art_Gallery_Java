//Created an abstract class
abstract class ArtGalleryVisitor{
    //Created instance variables representing all the visitors information
    protected int visitorId;    //this variable is for unique id of visitor
    protected String fullName;      //this variable is for full name of visitor
    protected String gender;        //this variable is for gender of visitor
    protected String contactNumber;     //this variable is for contact number of visitor
    protected String registrationDate;  //this variable is for registration date of visitor
    protected double ticketCost;        //this variable is for cost of ticket
    protected String ticketType;        //this variable is for type of ticket
    protected int visitCount;           //this variable is for the number of visitor has visited
    protected double rewardPoints;      //this variable is for reward points a visitor has
    protected final int cancelLimit;    //this variable is for cancel limit and it has a fixed value
    protected int cancelCount;          //this variable is for the number of cancellation visitor has made
    protected String cancellationReason;    //this variable is for reason of the cancellation
    protected double refundableAmount;      //this variable is for amount that is refundable, if cancellation occur
    protected boolean isActive;         //this variable is for checking if visitor is active or not
    protected boolean isBought;         //this variable is for checking if visitor has bought anything or not
    protected int buyCount;             //this variable is for the numbers of artwork visitor has bought
    protected double finalPrice;        //this variable is for the final price after applying discount
    protected double discountAmount;    //this variable is for how much discount applied on the final price
    protected String artworkName;       //this variable is for the name of the artwork
    protected double artworkPrice;      //this variable is for the price of the artwork
    
    //Constructor to initialize the information of the visitor
    public ArtGalleryVisitor(int visitorId, String fullName, String gender, String contactNumber, String registrationDate, double ticketCost, String ticketType){
        this.visitorId = visitorId;
        this.fullName = fullName;
        this.gender = gender;
        this.contactNumber = contactNumber;
        this.registrationDate = registrationDate;
        this.ticketCost = ticketCost;
        this.ticketType = ticketType;
        
        //initialize with exact number/amount
        this.visitCount = 0;
        this.rewardPoints = 0;
        this.cancelLimit  = 3;      //setting cancellimit to 3
        this.cancelCount = 0;
        this.buyCount = 0;
        this.discountAmount = 0;
        this.finalPrice = 0;
        this.refundableAmount = 0;
        this.isActive = false;
        this.isBought = false;
        this.cancellationReason = "EMPTY";      //Show empty when no cancellation reason is given
    }
    
    //Accessor or getter method of all fields/variables
    public int getvisitorId(){
        return visitorId;
    }
    
    public String getfullname(){
        return fullName;
    }
    
    public String getgender(){
        return gender;
    }
    
    public String getcontactNumber(){
        return contactNumber;
    }
    
    public String getregistrationDate(){
        return registrationDate;
    }
    
    public double getticketCost(){
        return ticketCost;
    }
    
    public String getticketType(){
        return ticketType;
    }
    
    public int getvisitCount(){
        return visitCount;
    }
    
    public double getrewardPoints(){
        return rewardPoints;
    }
    
    public int getcancelLimit(){
        return cancelLimit;
    }
    
    public int getcancelCount(){
        return cancelCount;
    }
    
    public String getcancellationReason(){
        return cancellationReason;
    }
    
    public double getrefundableAmount(){
        return refundableAmount;
    }
    
    public boolean getisActive(){
        return isActive;
    }
    
    public boolean getisBought(){
        return isBought;
    }
    
    public int getbuyCount(){
        return buyCount;
    }
    
    public double getfinalPrice(){
        return finalPrice;
    }
    
    public double getdiscountAmount(){
        return discountAmount;
    }
    
    public String getartworkName(){
        return artworkName;
    }
    
    public double getartnetworkPrice(){
        return artworkPrice;
    }
    
    //Setter method for visitor detail like name, gender and contact number
    public void setFullName(String fullName){
        this.fullName = fullName;
    }
    
    public void setgender(String gender){
        this.gender = gender;
    }
    
    public void setcontactNumber(String contactNumber){
        this.contactNumber = contactNumber;
    }
    
    //Method to log a visit, increase visitcount and setting isactive to true  
    public void logVisit(){
        visitCount += 1;        //this increase visit count by 1 when invoked/called
        isActive = true;        //this set boolean value of isActive to true when invoked/called
    }
    
    //abstract methods that can be implemented by subclasses, so the following actions can be performed by visitors
    abstract String buyProduct(String artworkName, double artworkPrice);
    
    abstract double calculateDiscount();
    
    abstract double calculateRewardPoints();
    
    abstract String cancelProduct(String artworkName, String cancellationReason);
    
    abstract void generateBill();
    
    
    //Method to display all the detail about the visitor
    public void display() {
        System.out.println("Visitor ID: \t\t" + visitorId);
        System.out.println("Full Name: \t\t" + fullName);
        System.out.println("Gender: \t\t" + gender);
        System.out.println("Contact Number: \t" + contactNumber);
        System.out.println("Registration Date: \t" + registrationDate);
        System.out.println("Ticket Type: \t\t" + ticketType);
        System.out.println("Ticket Cost: \t\t" + ticketCost);
        System.out.println("Visit Count: \t\t" + visitCount);
        System.out.println("Reward Points: \t\t" + rewardPoints);
        System.out.println("Cancel Count: \t\t" + cancelCount);
        System.out.println("Cancel Limit: \t\t" + cancelLimit);
        System.out.println("Cancellation Reason: \t" + cancellationReason);
        System.out.println("Refundable Amount: \t" + refundableAmount);
        System.out.println("Is Active: \t\t" + isActive);
        System.out.println("Is Bought: \t\t" + isBought);
        System.out.println("Buy Count: \t\t" + buyCount);
        System.out.println("Final Price: \t\t" + finalPrice);
        System.out.println("Discount Amount: \t" + discountAmount);
        System.out.println("Artwork Name: \t\t" + artworkName);
        System.out.println("Artwork Price: \t\t" + artworkPrice);
    }
}
