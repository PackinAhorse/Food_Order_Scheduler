/**
 * Jake Sheahan
 * 11/6/25
 * 
 * Represents a customer's food order.
 * Implements Comparable so orders can be compared by cooking time.
 */
public class Order implements Comparable<Order>
{
    private String customer;      // name of customer
    private String foodOrder;     // food item ordered
    private int cookingTime;      // total time required to cook
    private int arrivalTime;      // time the order was placed
    private int cookingTimeLeft;  // time remaining to finish cooking

    // Default constructor – sets all values to defaults
    public Order(){
        customer = "none";
        foodOrder = "none";
        cookingTime = 1;
        arrivalTime = 0;
        cookingTimeLeft = 1;
    }
    
    // Parameterized constructor with validation
    public Order(String customer, String foodOrder, int cookingTime, int arrivalTime) {
        // validate customer name
        if (customer != null && !customer.trim().isEmpty()) {
            this.customer = customer;
        } else {
            this.customer = "none";
        }

        // validate food order name
        if (foodOrder != null && !foodOrder.trim().isEmpty()) {
            this.foodOrder = foodOrder;
        } else {
            this.foodOrder = "none";
        }

        // ensure cooking time is positive
        if (cookingTime >= 1) {
            this.cookingTime = cookingTime;
        } else {
            this.cookingTime = 1;
        }

        // ensure arrival time is not negative
        if (arrivalTime >= 0) {
            this.arrivalTime = arrivalTime;
        } else {
            this.arrivalTime = 0;
        }

        // set remaining time equal to total cooking time
        this.cookingTimeLeft = this.cookingTime;
    }
    
    // ---------- Accessor methods ----------
    public String getCustomer(){
        return customer;
    }

    public String getFoodOrder(){
        return foodOrder;
    }
    
    public int getCookingTime(){
        return cookingTime;
    }
    
    public int getArrivalTime(){
        return arrivalTime;
    }
    
    public int getCookingTimeLeft(){
        return cookingTimeLeft;
    }
    
    // ---------- Mutator methods (setters) ----------
    
    // sets the customer's name, or "none" if invalid
    public void setCustomer(String customer) {
        if (customer != null && !customer.trim().isEmpty()) {
            this.customer = customer;
        } else {
            this.customer = "none";
        }
    }
    
    // sets the food order name, or "none" if invalid
    public void setFoodOrder(String foodOrder) {
         if (foodOrder != null && !foodOrder.trim().isEmpty()) {
            this.foodOrder = foodOrder;
        } else {
            this.foodOrder = "none";
        }
    }
    
    // sets cooking time (must be >= 1)
    public void setCookingTime(int cookingTime) {
        if (cookingTime >= 1) {
            this.cookingTime = cookingTime;
        } else {
            this.cookingTime = 1;
        }
        // keep remaining time consistent
        this.cookingTimeLeft = this.cookingTime;
    }
    
    // sets arrival time (must be >= 0)
    public void setArrivalTime(int arrivalTime) {
        if (arrivalTime >= 0) {
            this.arrivalTime = arrivalTime;
        } else {
            this.arrivalTime = 0;
        }
    }
    
    // sets remaining cooking time within valid range
    public void setCookingTimeLeft(int cookingTimeLeft) {
        if (cookingTimeLeft < 0) {
            this.cookingTimeLeft = 0;
        } else if (cookingTimeLeft > this.cookingTime) {
            this.cookingTimeLeft = this.cookingTime;
        } else {
            this.cookingTimeLeft = cookingTimeLeft;
        }
    }
    
    // ---------- Behavior methods ----------
    
    // compare orders by total cooking time (shorter time = higher priority)
    @Override
    public int compareTo(Order other) {
        return Integer.compare(this.cookingTime, other.getCookingTime());
    }
    
    // reduces cooking time left by one minute
    public void cookForOneMinute(){
        if(cookingTimeLeft > 0){
            cookingTimeLeft--;
        }
    }
    
    // returns true if the order is finished cooking
    public boolean isDone(){
        if(cookingTimeLeft == 0){
            return true;
        }else{
            return false;
        }
    }
    
    // returns a readable string showing order details
    @Override
    public String toString(){
        return "Customer: " + customer + ", Order: " + foodOrder + ", Cooking Time Left: " 
            + cookingTimeLeft;
    }
}