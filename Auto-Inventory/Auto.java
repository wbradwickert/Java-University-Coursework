/**
 * 
 */
package edu.ilstu;

/**
 * Auto class that is a parent for the other types of car classes.
 * 
 * @author Brad Wickert
 */
public abstract class Auto implements AutoInterface{
	private String VIN;
	private String make;
	private String model;
	private int year;
	private double originalPrice;
	
	/**
	 * Auto parameter filled constructor.
	 * @param VIN
	 * @param make
	 * @param model
	 * @param year
	 * @param price
	 */
	public Auto(String VIN, String make, String model, int year, double price)
	{
		this.VIN = VIN;
		this.make = make;
		this.model = model;
		this.year = year;
		this.originalPrice = price;
	}
	
	/**
	 * getType temporary method.
	 */
	public String getType()
	{
		return "Auto";
	}
	
	/**
	 * calcMSRP method that calculates the MSRP of the vehicle.
	 */
	public double calcMSRP()
	{
		int yearDifference = 2024 - this.year;
		double percentOff = yearDifference * 0.05;
		return originalPrice * (1 - percentOff);
	}
	
	@Override
	/**
	 * toString method that returns basic information about the vehicle.
	 */
	public String toString()
	{
		return "VIN: " + VIN + "\n" + "Make: " + make + "\n" + "Model: " + model + "\n" + "Year: " + year + "\n";
	}

}
