package edu.ilstu;

import java.util.LinkedList;
import java.util.List;
import java.util.Random;

/**
 * Order class that holds data for each order.
 * 
 * @author Brad Wickert
 */
public class Order 
{
	//Declare widgets & orderNumber integers.
	private int widgets;
	private int orderNumber;
	
	//Declare static orderCounter integer. This int keeps track of 
	//the current unique identifier number to give to the ordrNumber int.
	private static int orderCounter = 0;
	
	//Declare theOrder, a LinkedList of widget objects.
	private List<Widget> theOrder = new LinkedList<>();
	
	/**
	 * Order constructor with no parameters. Creates a new order.
	 */
	public Order()
	{
		//Assign a random number between 1-30 to represent the number of widgets required for the order.
		Random random = new Random();
		this.widgets = random.nextInt(29) + 1;
		
		//Incrememnt orderCounter and set orderNumber as the current unique identifier.
		orderCounter++;
		orderNumber = orderCounter;
	}
	
	/**
	 * getWidgets getter method that returns the amount of widgets needed for the order.
	 * @return widgets
	 */
	public int getWidgets()
	{
		return this.widgets;
	}
	
	/**
	 * fulfillOrder method that takes the List of widgets theOrders from the parameter, and
	 * takes however many widgets is needed for the order from it.
	 * @param theOrders
	 */
	public void fulfillOrder(List<Widget> theOrders)
	{
		//While theOrders list isn't empty, and the amount of widgets left to fulfill isn't zero...
		while(!theOrders.isEmpty() && widgets != 0)
		{
			//Remove a widget from theOrders List and move it to theOrder List in the order object.
			this.theOrder.add(theOrders.remove(theOrders.size() - 1));
			
			//Decrement widgets counter to track how many widgets left to take.
			widgets--;
		}
        
	}
	
	/**
	 * getOrder method that returns the order number and number of widgets ordered in a 
	 * presentable String format.
	 * @return String
	 */
	public String getOrder()
	{
		return "Order number: " + orderNumber + " Widgets ordered: " + widgets;
	}
	
	/**
	 * toString method that returns an order summary that consists of all the widgets that are in 
	 * the order, order number, and the total cost.
	 */
	public String toString()
	{
		//Init int total that keeps track of what the total cost of all widgets will be.
		 int total = 0;
		 
		 //Init StringBuilder that will append information for each widget to a single string.
	     StringBuilder output = new StringBuilder();
	     
	     //For each widget in theOrder List...
	     for (Widget widget : theOrder) 
	     {
	    	 //Add widget information and add to the total cost. 
	    	 output.append(widget).append("\n\t");
	    	 total += widget.getPrice();
	     }
	     //Calculate tax.
	     double tax = total * 0.08;
	     
	     //Declare taxTotal. This String holds the total including the 8% tax.
	     String taxTotal = String.valueOf(((int) ((total + tax) * 100)) / 100.0);
	     
	     //Return all information gathered.
	     return "\t" + output + "Order number:" + orderNumber + " Order total: $" + taxTotal;
	}

}
