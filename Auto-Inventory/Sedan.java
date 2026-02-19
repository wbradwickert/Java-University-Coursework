/**
 * 
 */
package edu.ilstu;

/**
 * Sedan class that is a child of the Auto class.
 * 
 * @author Brad Wickert
 */
public class Sedan extends Auto
{
	private String type;
	private int capacity;
	
	/**
	 * Sedan parameter filled constructor.
	 * @param VIN
	 * @param make
	 * @param model
	 * @param year
	 * @param price
	 * @param type
	 * @param capacity
	 */
	public Sedan(String VIN, String make, String model, int year, double price, String type, int capacity)
	{
		super(VIN, make, model, year, price);
		this.type = type;
		this.capacity = capacity;
	}
	
	@Override
	/**
	 * getType method that returns the type of vehicle.
	 */
	public String getType()
	{
		return this.type;
	}
	
	/**
	 * toString method that returns basic information of the vehicle PLUS the capacity.
	 */
	public String toString()
	{
		//If/else statements that choose which dialogue to print based on the amount of passengers that can fit in the vehicle.
		if(capacity > 4)
		{
			return super.toString() + "Information: This " + capacity + "-passenger sedan is your family's best friend!";
		}
		else
		{
			return super.toString() + "Information: This sedan allows a maximum of " + capacity + " passengers and offers a luxury ride!";
		}
		 
	}

}
