package edu.ilstu;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * AutoInventory class that handles and shows information about cars currently in inventory for the user.
 * 
 * @author Brad Wickert
 */
public class AutoInventory {
	/**
	 * displayMenu method that prints menu options for the user to the console.
	 */
	public static void displayMenu()
	{
		System.out.println("\n\t\tAuto Inventory System\n\t1. Show Sedans\n\t2. Show SUVs\n\t3. Show Trucks\n\t4. Show vehicles based on your budget\n\t5. Quit");
		System.out.print("\tPlease select: ");
	}
	
	/**
	 * readInput method that reads user input into a String.
	 * @param scnr
	 * @return userInput
	 */
	public static String readInput(Scanner scnr)
	{
		String input = scnr.nextLine();
		return input;
	}
	/**
	 * @param args
	 */
	public static void main(String[] args) 
	{
		//Initialize booleans used for error handling and quitting the program.
		boolean quitPrompt = false;
		boolean redoPrompt = false;
		
		//Initialize userOption String that will hold the user's menu option choice.
		String userOption = "";
		
		//Initialize autoArray and put all cars into it, and initialize the arrayCount int to keep track of how many cars are in inventory.
		Auto[] autoArray = new Auto[10];
		int arrayCount = 0;
		
		//Try to use input Scanner to scan the Auto_Inventory.csv file.
		try
		{
			Scanner input = new Scanner(new File("Auto_Inventory.csv"));
			
			//Initialize commaCount int. This makes it possible to know which parts of the file are being recorded.
			int commaCount = 0;
			//nextLine to skip the first line of the file that doesn't have any data.
			input.nextLine();
			
			//While loop that runs as long as there is text the scanner has not read yet on the file.
			while(input.hasNext())
			{
				//Initialize all temporary variables that are used to put recorded data in.
				String tempVIN = "";
				String tempMake = "";
				String tempModel = "";
				int tempYear = 0;
				String tempType = "";
				double tempPrice = 0.0;
				int tempPassengerCap = 0;;
				int tempTowingCap = 0;;
				boolean tempOffroad = false;
				
				//Initialize line String and scnr Scanner. These get each line of the file.
				String line = input.nextLine();
				Scanner scnr = new Scanner(line);
				
				//useDelimiter that seperates the data by the commas.
				scnr.useDelimiter(",");
				
				//value String that will hold data that is retrieved from in between the commas.
				String value = "";
				
				//While loop that will run until the whole line is read.
				while(scnr.hasNext())
				{
					//Move to the next data point.
					value = scnr.next();
					commaCount++;
					
					//Switch statement for each data type of a Vehicle from the file.
					switch(commaCount)
					{
					//1st comma contains the VIN.
					case 1:
						try
						{
							tempVIN = value;
							break;
						}
						catch (NumberFormatException e)
						{
							break;
						}
					//2nd comma contains the make.
					case 2:
						try
						{
							tempMake = value;
							break;
						}
						catch (NumberFormatException e)
						{
							break;
						}
					//3rd comma contains the model name.
					case 3:
						try
						{
							tempModel = value;
							break;
						}
						catch (NumberFormatException e)
						{
							break;
						}
					//4th comma contains the vehicles year.
					case 4:
						try
						{
							//Make the number retrived from the value String an integer. 
							tempYear = (Integer.valueOf(value).intValue());
							break;
						}
						catch (NumberFormatException e)
						{
							break;
						}
					//5th comma contains the type of vehicle.
					case 5:
						try
						{
							tempType = value;
							break;
						}
						catch (NumberFormatException e)
						{
							break;
						}
					//6th comma contains the vehicle's original price.
					case 6:
						try
						{
							//Make the price retrived from the value String a double.
							tempPrice = (Double.valueOf(value).doubleValue());
							break;
						}
						catch (NumberFormatException e)
						{
							break;
						}
					//7th comma contains the vehicles passenger capacity.
					case 7:
						try
						{
							//Make the passenger capacity from the value String an integer.
							tempPassengerCap = (Integer.valueOf(value).intValue());
							break;
						}
						catch (NumberFormatException e)
						{
							break;
						}
					//8th comma contains the vehicles towing capacity.
					case 8:
						try
						{
							//Make the towing capacity from the value String an integer.
							tempTowingCap = (Integer.valueOf(value).intValue());
							break;
						}
						catch (NumberFormatException e)
						{
							break;
						}
					//9th comma contains the offroad boolean. 
					case 9:
						try
						{
							//If/else that checks if tempOffroad should be true or false.
							if(value.equalsIgnoreCase("yes"))
							{
								tempOffroad = true;
							}
							else if(value.equalsIgnoreCase("no"))
							{
								tempOffroad = false;
							}
							break;
						}
						catch (NumberFormatException e)
						{
							break;
						}
					}
				}
				//Reset commaCount for next line.
				commaCount = 0;
				
				//If/else statements that use the corresponding constructor depending on the vehicle type.
				if(tempType.equalsIgnoreCase("Sedan"))
				{
					autoArray[arrayCount++] = new Sedan(tempVIN, tempMake, tempModel, tempYear, tempPrice, tempType, tempPassengerCap);
				}
				else if(tempType.equalsIgnoreCase("SUV"))
				{
					autoArray[arrayCount++] = new SUV(tempVIN, tempMake, tempModel, tempYear, tempPrice, tempType, tempOffroad);
				}
				else if(tempType.equalsIgnoreCase("Truck"))
				{
					autoArray[arrayCount++] = new Truck(tempVIN, tempMake, tempModel, tempYear, tempPrice, tempType, tempTowingCap);
				}
				scnr.close();
			}
			
		}
		catch (FileNotFoundException e)
		{
			System.out.println("File read error. File not found.");
			System.exit(1);
		}
		
		//While loop that loops the program until the user decides to quit.
		while(!quitPrompt)
		{
			//If statement that decides wether to print the menu again. 
			//In cases of invalid input, the menu should not print when asking for correct input.
			if(!redoPrompt)
			{
				displayMenu();
			}
			//Get the users input for their menu choice.
			Scanner scnr = new Scanner(System.in);
			userOption = readInput(scnr);
			redoPrompt = false;
			
			//If user picks 1, show all Sedan type cars. 
			if(userOption.equals("1"))
			{
				//Goes through the autoArray.
				for(int i = 0; i < arrayCount; i++)
				{
					//If the car at position i is a sedan...
					if(autoArray[i].getType().equals("Sedan"))
					{
						//Print it for the user to see.
						System.out.println("\n" + autoArray[i].toString());
					}
				}
				//Reset the userOption String.
				userOption = "";
			}
			//If user picks 2, show all SUV type cars. 
			else if(userOption.equals("2"))
			{
				//Goes through the autoAray.
				for(int i = 0; i < arrayCount; i++)
				{
					//If the car at position i is a SUV...
					if(autoArray[i].getType().equals("SUV"))
					{
						//Print it for the user to see.
						System.out.println("\n" + autoArray[i].toString());
					}
				}
				//Reset the userOption String.
				userOption = "";
			}
			//If user picks 3, show all Truck type cars. 
			else if(userOption.equals("3"))
			{
				//Goes through the autoAray.
				for(int i = 0; i < arrayCount; i++)
				{
					//If the car at position i is a truck...
					if(autoArray[i].getType().equals("Truck"))
					{
						//Print it for the user to see.
						System.out.println("\n" + autoArray[i].toString());
					}
				}
				//Reset the userOption String.
				userOption = "";
			}
			//If user picks 4, show all cars that are within the user's budget. 
			else if(userOption.equals("4"))
			{
				//Initialize validBudget boolean for while loop, and budget double.
				boolean validBudget = false;
				double budget = 0;
				//While loop that loops until a valid budget input is entered.
				while(!validBudget)
				{
					System.out.print("\nPlease type your budget: ");
					//If the input is a valid double...
					if(scnr.hasNextDouble())
					{
						//Set budget double to the input and exit the while loop.
						budget = scnr.nextDouble();
						validBudget = true;
					}
					//Else statement that occurs if the user input is invalid.
					else
					{
						//Consume scnr input so no infinite loop happens.
						scnr.next();
					}
				}
				//Initialize carsFound int to keep track of how many cars are found within budget.
				int carsFound = 0;
				
				//Goes through the autoArray.
				for(int i = 0; i < arrayCount; i++)
				{
					//Initialize carRate double that stores the current cars MSRP.
					double carRate = autoArray[i].calcMSRP();
					//If the current car's MSRP is within the user's budget...
					if(carRate <= budget)
					{
						//Incrememnt carsFound int and print the cars information.
						carsFound++;
						System.out.println("\n" + autoArray[i].toString());
					}	
				}
				//Only one car is found to be within budget.
				if(carsFound == 1)
				{
					System.out.println("\nCongratulations! We found 1 vehicle that's under your budget!");
				}
				//No cars are within budget.
				else if(carsFound < 1)
				{
					System.out.println("Sorry, there is no vehicle under your current budget.");
				}
				//There is more than 1 car within budget.
				else
				{
					System.out.println("\nCongratulations! We found " + carsFound + " vehicles that are under your budget!");
				}	
				//Reset the userOption String.
				userOption = "";
			}
			//If user picks 5, the program will say bye, exit the while loop and terminate. 
			else if(userOption.equals("5"))
			{
				System.out.println("\nSee you again!");
				quitPrompt = true;
				break;					
			}
			//Else statement that occurs when the user input is not within 1-5.
			else
			{
				//Checks each char in the userOption String for letters.
				for(int i = 0; i < userOption.length(); i++)
				{
					//If statement that occurs when a letter(s) is found.
					if(userOption.charAt(i) < '0' || userOption.charAt(i) > '9')
					{
						System.out.print("A valid input must be an integer.\nPlease provide a valid input: ");
						//Resets userOption String and sets redoPrompt to true, so that the if statement below wont run.
						userOption = "";
						redoPrompt = true;					
					}
				}
				//If statement that will only run if the for loop above failed to find any letters.
				if(!redoPrompt)
				{
					System.out.print("A valid input must be in [1,5].\nPlease provide a valid input: ");
					//Resets userOption String and sets redoPrompt to true, so that the displayMenu method wont be executd again, since the user needs to correct their input.
					userOption = "";
					redoPrompt = true;			
				}
			}
		}
	}
}
