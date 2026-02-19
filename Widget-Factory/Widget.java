package edu.ilstu;

import java.util.Random;

/**
 * Widget class that contains the data for each widget object.
 * 
 * @author Brad Wickert
 */
public class Widget 
{
	//Declare price & id integers.
	private int price;
	private int id;
	
	//Declare static idCounter integer. This int keeps track of 
	//the current unique identifier number to give to the id int.
	private static int idCounter = 0;
	
	/**
	 * Widget constructor that creates the Widget object.
	 */
	public Widget()
	{
		//Init random to generate a random number in range
		//of 10-20 for the price int.
		Random random = new Random();
		this.price = random.nextInt(10) + 10;
		
		//Incrememnt idCounter and set id as the current unique identifier.
		idCounter++;
		this.id = idCounter;
	}
	
	/**
	 * getPrice getter method that returns the price of the widget.
	 * @return price
	 */
	public int getPrice()
	{
		return this.price;
	}
	
	/**
	 * toString method that returns the Widget objects ID and price in a String format.
	 */
	public String toString()
	{
		return "Widget ID:" + id + " Price:$" + price;
	}

}
