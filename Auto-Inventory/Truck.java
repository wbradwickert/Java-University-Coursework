/**
 * 
 */
package edu.ilstu;

/**
 * Truck class that is a child of Auto class.
 * 
 * @author Brad Wickert
 */
public class Truck extends Auto
{
	private String type;
	private int towingCapacity;
	
	/**
	 * Truck parameter filled constructor.
	 * @param VIN
	 * @param make
	 * @param model
	 * @param year
	 * @param price
	 * @param type
	 * @param capacity
	 */
	public Truck(String VIN, String make, String model, int year, double price, String type, int capacity)
	{
		super(VIN, make, model, year, price);
		this.type = type;
		this.towingCapacity = capacity;
	}
	
	@Override
	/**
	 * getType method that returns the vehicles type.
	 */
	public String getType()
	{
		return this.type;
	}
	
	/**
	 * toString method that returns basic information of the vehicle PLUS the towing capacity.
	 */
	public String toString()
	{
		//If/else statements that decide which dialouge to print based on the towing capacity of the truck.
		if(towingCapacity > 5000)
		{
			return super.toString() + "Information: This heavy-duty vehicle can tow up to " + towingCapacity + " lbs.";
		}
		else
		{
			return super.toString() + "Information: The towing capacity of this truck is " + towingCapacity + " lbs.";
		}
		
	}

}
