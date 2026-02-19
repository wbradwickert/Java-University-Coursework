package edu.ilstu;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Deque;
import java.util.List;
import java.util.Queue;

/**
 * WidgetFactoryStore class that handles daily simulation of widget orders for each 100 days.
 * 
 * @author Brad Wickert
 */
public class WidgetFactoryStore 
{
	//Declare constants.
	private static final int DAYS = 100;
	private static final int BATCH_SIZE = 5;
	private static final int NUM_OF_BATCHES = 2;
	
	//Declare integers for the date.
	private static int dayCount = 0;
	private static int monthNum = 3;
	private static int dayNum = 13;
	
	//Declare integer inStock that keeps track of how many 
	//widgets are in stock.(By individual widget, not batches)
	private static int inStock = 0;
	
	//Declare doOldOrders boolean, which helps decide whether 
	//the dailySim method should start new orders or not.
	static boolean doOldOrders = false;
	
	//Declare the widgetStack: A List of Widgets that represents each batch.
	private static Deque<List<Widget>> widgetStack = new ArrayDeque<>();
	
	//Declare the orderQueue: A Queue of Orders that represents old orders waiting to be fulfilled.
	private static Queue<Order> orderQueue = new ArrayDeque<>();
	
	/**
	 * dailySim method that handles actions done on each day.
	 */
	public static void dailySim()
	{
		//Increment the day counter, because a new day has started.
		dayCount++;
		
		//When day 20, 50, or 81 arrives...
		if(dayCount == 20 || dayCount == 50 || dayCount == 81)
		{
			//Increment monthNum to move to the next month, and reset dayNum back to 1 because
			//a new month has started.
			monthNum++;
			dayNum = 1;
		}
		
		//If the day of the month is less than two digits...
		if(dayNum < 10)
		{
			//Print the following format since the day is one digit.
			System.out.println("Date: 2023-0" + monthNum + "-0" + dayNum);
		}
		else
		{
			//Print the following format since the day is two digits.
			System.out.println("Date: 2023-0" + monthNum + "-" + dayNum);
		}
		
		//For loop that runs for each batch that needs to be made each day(2).
		for(int i = 0; i < NUM_OF_BATCHES; i++)
		{
			//Declare batch, a LinkedList of Widget objects that represents the
			//batch being made.
			List<Widget> batch = new LinkedList<>();
			
			//For loop that runs for each widget that needs to be in a batch(5).
			for(int k = 0; k < BATCH_SIZE; k++)
			{
				//Add the Widget object to the batch and increment inStock.
				batch.add(new Widget());
				inStock++;
			}
			
			//Push the batch of widgets to widgetStack.
			widgetStack.push(batch);
		}
		
		//Print how many widgets are currently in stock to the console.
		System.out.println("Widgets in stock: " + inStock + "\n");
		
		//Check if orderQueue is full before starting any new orders.
		if(orderQueue.size() == 3)
		{
			//Set doOldOrders to true if it is full, which will skip new order creation.
			doOldOrders = true;
		}
		
		//If doOldOrders isn't true...
		if(!doOldOrders)
		{
			//Create a new order object.
			Order order = new Order();
			
			//Print the orders number and number of widgets ordered.
			System.out.println("New order: \n\t" + order.getOrder() );
			
			//Init widgetsToDeliver integer, which keeps track of how many more 
			//widgets need to be fulfilled for the order.
			int widgetsToDeliver = order.getWidgets();
			
			//If there are enough widgets in stock to deliver for the order...
			if(inStock >= widgetsToDeliver)
			{
				System.out.println("\nProcessing the New order...\nDelivering the following widgets:");
				
				//Subtract the amount of widgets being delivered from inStock.
				inStock -= widgetsToDeliver;
				
				//While there are widgets to deliver AND there are still widgets in the stock Stack...
				while(widgetsToDeliver > 0 && !widgetStack.isEmpty())
				{
					//Init a temporary List of a batch of widgets from the widgetStack to take from.
					List<Widget> currentList = widgetStack.peek();
					
					//If the batch of widgets are full(5)...
					if(currentList.size() == 5)
					{
						//Fulfill the order and pop the widget batch out of its stack.
						order.fulfillOrder(currentList);
						widgetsToDeliver -= BATCH_SIZE;
						widgetStack.pop();
					}
					
					//If the batch of widgets aren't full...
					else
					{
						//Fulfill the order BUT don't pop the widget batch unless all widgets
						//are taken out of it during fulfillment.
						order.fulfillOrder(currentList);
						if(currentList.isEmpty())
						{
							widgetStack.pop();
						}
						
					}
				}
				
				//Print the current amount of widgets in stock.
				System.out.println(order.toString() + "\n\nWidgets in stock: " + inStock + "\n");
				
			}
			
			//If theres not enough widgets in stock for the order...
			else
			{
				System.out.println("\nNot enough widgets for the order, saving it for future deliveries.\n\n");
				
				//Add the current order to orderQueue.
				orderQueue.add(order);
				
				//If the orderQueue is now full(3)...
				if(orderQueue.size() == 3)
				{
					//Print to the console the order from the queue that was first added.
					Order nextQueued = orderQueue.peek();
					System.out.println("Stop taking new orders, waiting to process the order:\n\t" + nextQueued.getOrder() + "\n\n");
				}
			}
		}
		
		//While orderQueue has any order in it...
		while(!orderQueue.isEmpty())
		{
			//Get the next order in the orderQueue.
			Order nextQueued = orderQueue.peek();
			
			//If there are enough widgets in stock to deliver for the old order...
			if(inStock >= nextQueued.getWidgets())
			{
				//Remove the next order from the queue.
				orderQueue.poll();
				
				//Init widgetsToDeliver int to keep track of how many widgets are needed to
				//fulfill the current order.
				int widgetsToDeliver = nextQueued.getWidgets();
				System.out.println("\nProcessing an old order:\n\t" + nextQueued.getOrder() + "\n\nDelivering the following widgets:");
				
				//Subtract the amount of widgets being delivered from inStock.
				inStock-=widgetsToDeliver;
				
				//While there are widgets to deliver AND there are still widgets in the stock Stack...
				while(widgetsToDeliver > 0 && !widgetStack.isEmpty())
				{
					//Init a temporary List of a batch of widgets from the widgetStack to take from.
					List<Widget> currentList = widgetStack.peek();
					
					//If the batch of widgets are full(5)...
					if(currentList.size() == 5)
					{
						//Fulfill the order and pop the widget batch out of its stack.
						nextQueued.fulfillOrder(currentList);
						widgetsToDeliver -= BATCH_SIZE;
						widgetStack.pop();
					}
					
					//If the batch of widgets aren't full...
					else
					{
						//Fulfill the order BUT don't pop the widget batch unless all widgets
						//are taken out of it during fulfillment.
						nextQueued.fulfillOrder(currentList);
						if(currentList.isEmpty())
						{
							widgetStack.pop();
						}
						
					}
				}
				
				//Print the current amount of widgets in stock.
				System.out.println(nextQueued.toString() + "\nWidgets in stock: " + inStock + "\n");
			}
			
			//If there aren't enough in stock to fulfill the old order...
			else
			{
				break;
			}
		}
		
		//If there are sill old orders to fulfill in the queue while doOldOrders is true...
		if(doOldOrders && !orderQueue.isEmpty())
		{
			//Print the next old order in the queue.
			System.out.println("Next order to process:\n\t" + orderQueue.peek().getOrder() + "\n\n");
		}
		
		//If doOldOrders is true BUT the orderQueue is now empty...
		else if(doOldOrders && orderQueue.isEmpty())
		{
			//Set doOldOrders to false, so new orders can be made the next day.
			doOldOrders = false;
		}
		
		//Incrememnt dayNum, to singify the end of a days work.
		dayNum++;
		
	}

	/**
	 * Main method that runs a loop of the dailySim method for 100 days.
	 * @param args
	 */
	public static void main(String[] args) 
	{
		System.out.println("\t\tWelcome to the Widget Factory Store Simulation System");
		
		//For 100 days...
		for(int i = 0; i < DAYS; i++)
		{
			//Run the dailySim method.
			dailySim();
		}
	}
}
