//EliteVisitor class extends ArtGalleryVisitor class
public class EliteVisitor extends ArtGalleryVisitor{
    //Instance variable of elitevisitor
    private boolean assignedPersonalArtAdvisor; //checks if visitor has been assigned personal art advisor
    private boolean exclusiveEventAccess;   //checks if visitor has access to exclusive event
    
    //Constructor to initialize a new elite visitor with visitor information
    public EliteVisitor(int visitorId, String fullName, String gender, String contactNumber, String registrationDate, double ticketCost, String ticketType){
        //this calls the parent class constructor to initialize same variables
        super(visitorId, fullName, gender, contactNumber, registrationDate, ticketCost, ticketType);
        this.assignedPersonalArtAdvisor = false;    //no personal art advisor assigned
        this.exclusiveEventAccess = false;      //no access to exclusive event
    }
    
    //Accessor or getter method of all fields/variables
    public boolean getassignedPersonalArtAdvisor(){
        return assignedPersonalArtAdvisor;
    }
    
    public boolean getexclusiveEventAccess(){
        return exclusiveEventAccess;
    }
    
    //this method checks if visitor has sufficient reward points to assign a personal art advisor
    public boolean assignPersonalArtAdvisor(){
        //checks if the visitor has more than 5000 reward points, if yes then assign an art advisor
        if(this.rewardPoints>5000){
            this.assignedPersonalArtAdvisor = true;
        }
            return assignedPersonalArtAdvisor;  //return whether the visitor was assigned an advisor or not
    }
    
    //this method checks if visitor has acces to exclusive event
    public boolean exclusiveEventAccess(){
         //checks if the visitor has an assigned art advisor, if yes then grant them access to exclusive events
        if(assignedPersonalArtAdvisor){
            this.exclusiveEventAccess = true;
        }
        return exclusiveEventAccess;    //return whether the visitor has access to exclusive events or not
    }
    
    // Overriding the buyProduct method from ArtGalleryVisitor to handle product purchase
    @Override
    public String buyProduct(String artworkName, double artworkPrice){
        // Checking if the visitor is active(logged in) or not
        if(!getisActive()){
            return "Login before making a purchase";    // If not active, return the value
        }
        
        //checks if artworkname already exists or not
        if(this.artworkName == null || !this.artworkName.equals(artworkName)){
            this.artworkName = artworkName;     // Set the purchased artwork name
            this.artworkPrice = artworkPrice;   // Set the artwork price
            this.isBought = true;   //this is a visitor has bought something
            this.buyCount += 1;      // increases the buy count by 1
            return "You have successfully purchased "+artworkName;  //return purchase success messege
        }
        else{
            return artworkName+"has already been bought.";  // If the artwork is already bought, return this message
        }
    } 
    
    //Overriding the calculateDiscount method from ArtGalleryVisitor to apply a discount on the artwork purchase
    @Override
    public double calculateDiscount(){
        if(isBought){   //this checks if an artwork has been purchased
                this.discountAmount = artworkPrice * 0.40;  //this calculates the discount amount based on 40%
                this.finalPrice = artworkPrice - discountAmount;    //this calculates the final price after applying the discount
                return discountAmount;  //Return the discount amount
        }
        return 0;   //Return 0 if no artwork has been bought
    }
    
    @Override
    public double calculateRewardPoints(){
        if(isBought){   //this checks if an artwork has been purchased
            calculateDiscount();    //this calculates the discount first
            rewardPoints += finalPrice * 10;    //reward points are 10 times the final price
            return rewardPoints;     //return the accumulated reward points
        }
        else{
            return rewardPoints;    //return the current reward points if no purchase is made
        }
    }
    
    //Overriding the generateBill method from ArtGalleryVisitor to generate and display a bill for the purchased artwork
    @Override
    public void generateBill(){
        if(isBought){   //this checks if an artwork has been purchased
            calculateDiscount();    //this calculates the discount first
            //displays the visitor's bill
            System.out.println("VisitorId: \t"+visitorId);
            System.out.println("VisitorName: \t" + fullName);
            System.out.println("ArtworkName: \t" + artworkName);
            System.out.println("ArtworkPrice: \t" + artworkPrice);
            System.out.println("DiscountAmount: " + discountAmount);
            System.out.println("FinalPrice: \t" + finalPrice);
        }
        else{
            System.out.println("There is no purchase made to generate bill.");  //displays if no purchases are made
        }
    }
    
    //Private method to terminate the visitor's visit and reset their data
    private void terminateVisitor(){
        this.isActive = false;  //shows the visitor is inactive
        this.assignedPersonalArtAdvisor = false;    //resets the personal art advisor status
        this.exclusiveEventAccess = false;      //resets the exclusive event access
        this.visitCount = 0;    //resets the visit count
        this.cancelCount = 0;   //resets the cancel count
        this.rewardPoints = 0;  //resets the reward points
    }
    
    //Overriding the cancelProduct method from ArtGalleryVisitor to handle product cancellations
    @Override
    public String cancelProduct(String artworkName, String cancellationReason){
        //this checks if the cancel count exceeds the cancel limit, if yes then terminates the visitor session
        if(cancelCount >= cancelLimit){
            terminateVisitor();     // Reset the visitor's session
            return "Cancel limit reached";  //Return a message indicating cancel limit is reached
        }
        
        //checks if the visitor has bought the artwork and matches the name
        if(buyCount > 0 && this.artworkName.equals(artworkName) && this.artworkName != null){
                //reset the artwork name and price
                this.artworkName = null;
                this.isBought = false;
                //this calculates the refundable amount (5% penalty fee)
                this.refundableAmount = artworkPrice - (artworkPrice*0.05);
                //this adjusts the reward points and cancel count
                this.rewardPoints -= finalPrice * 10;
                this.cancelCount += 1;
                this.buyCount -= 1;     //decreases the buy count by 1
                this.cancellationReason = cancellationReason;   //sets the cancellation reason
                return "Purchase has been cancelled and refunded";  //return success message
            }    
        else if(buyCount == 0){
                return "There is no product to cancel";     //return a message if no product was purchased
            }
        // If the artwork name doesn't match the one bought
        else{
             return "The artwork name is incorrect.";     //return an error message for incorrect artwork name
        }
    }
    
    //Overriding the display method from ArtGalleryVisitor to show the details of the StandardVisitor
    @Override
    public void display(){
        super.display();    //this calls the parent class display method to show common details
        //this displays additional details specific to elitvisitor
        System.out.println("Visitor has been assigned personal art advisor: " + assignedPersonalArtAdvisor);
        System.out.println("Visitor have access to exclusive event: " + exclusiveEventAccess);
    }
}