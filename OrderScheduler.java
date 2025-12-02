/**
 * Jake Sheahan
 * 11/6/25
 * 
 * Manages orders using a MinHeap to minimize average waiting time.
 */
public class OrderScheduler {
    private MinHeap<Order> orders;      // heap storing waiting orders
    private Order currentOrder;         // order currently being cooked
    private int currentMinute;          // current simulated minute
    private int totalOrders;            // total orders added so far
    private int summedWaitingTimes;     // total of all waiting times

    // Default constructor initializes all variables
    public OrderScheduler() {
        orders = new MinHeap<>();       // create empty heap
        currentOrder = null;            // no order cooking yet
        currentMinute = 0;              // start time
        totalOrders = 0;                // no orders added
        summedWaitingTimes = 0;         // total wait time starts at 0
    }

    // Adds a new order to the scheduler
    public void addOrder(Order o) {
        if (o == null) {                // ignore null orders
            return;
        }
        if (currentOrder == null) {     // if kitchen is free, start this order
            currentOrder = o;
        } else {                        // otherwise, add to waiting heap
            orders.add(o);
        }
        totalOrders++;                  // increase total count
    }

    // Simulate one minute passing
    public void advanceOneMinute() {
        currentMinute++;                // move time forward

        if (currentOrder != null) {     // if there’s an order cooking
            currentOrder.cookForOneMinute(); // cook it for one minute

            if (currentOrder.isDone()) { // check if order is finished
                int waitingTime = currentMinute - currentOrder.getArrivalTime(); 
                summedWaitingTimes += waitingTime; // update total waiting time

                currentOrder = orders.remove();    // start next order from heap
            }
        }
    }

    // Returns true if no order is currently cooking
    public boolean isDone() {
        return currentOrder == null;
    }
    
    // Calculates and returns average waiting time
    public double getAverageWaitingTime() {
        if (totalOrders == 0){           // avoid division by zero
            return 0.0;
        }
        return (double) summedWaitingTimes / (double) totalOrders;
    }
    
    // Getter for current simulated minute
    public int getCurrentMinute() {
        return currentMinute;
    }

    // Getter for total number of orders added
    public int getTotalOrders() {
        return totalOrders;
    }

    // Getter for total waiting time sum
    public int getSummedWaitingTimes() {
        return summedWaitingTimes;
    }

    // Getter for current order
    public Order getCurrentOrder() {
        return currentOrder;
    }

    // Getter for waiting heap
    public MinHeap<Order> getWaitingHeap() {
        return orders;
    }
}
