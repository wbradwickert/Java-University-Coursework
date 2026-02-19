/**
 * 
 */
package edu.ilstu;

/**
 * SUV class that is a child of the Auto class.
 * 
 * @author Brad Wickert
 */
public class SUV extends Auto 
{
	private String type;
	private boolean offRoad;
	
	/**
	 * SUV parameter filled constructor.
	 * @param VIN
	 * @param make
	 * @param model
	 * @param year
	 * @param price
	 * @param type
	 * @param offRoad
	 */
	public SUV(String VIN, String make, String model, int year, double price, String type, boolean offRoad)
	{
		super(VIN, make, model, year, price);
		this.type = type;
		this.offRoad = offRoad;
	}
	
	@Override
	/**
	 * getType method that returns this classes type of car.
	 */
	public String getType()
	{
		return this.type;
	}
	
	/**
	 * toString method that returns all information on the vehicle PLUS the off-road information.
	 */
	public String toString()
	{
		//If/else statements that determine which dialouge to print based on if the vehicle is offroad compatible or not.
		if(!offRoad)
		{
			return super.toString() + "Information: This city suv does everything for you.";
		}
		else
		{
			return super.toString() + "Information: Enjoy the adventures!";
		}
	}

}
