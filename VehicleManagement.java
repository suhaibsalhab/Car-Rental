/*
 * Name: Suhaib Salhab.
 * Student ID: 1243680.
 * Lap section number: 3.
 * */

package javaProject;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class VehicleManagement 
{
	 Vehicle [] arr;
	 String [][] customerRecords = new String[50][2];
	 private int count = 0;

	/* In this constructor we create an array with a capacity of 50
	 *  and fill the array individually according to the ID number.  */
	public VehicleManagement()
	{
		arr = new Vehicle[50];
		
		for(int i = 0; i < 50;i++)
		{
			int idNumber = i + 1001;
			
			if(idNumber >= 1001 && idNumber <= 1020)
			{
				arr[i] = new Vehicle(idNumber,"Sedan",false,5,60.0);
			}else if(idNumber >= 1021 && idNumber <= 1040)
			{
				arr[i] = new Vehicle(idNumber,"SUV",false,7,100.0);
			}else if(idNumber >= 1041 && idNumber <= 1050)
			{
				arr[i] = new Vehicle(idNumber,"Truck",false,2,120.0);
			}
		}
	}
	
	/* In this method we print all vehicles existing inside the array.  */
	public void showAllVehicles()
	{
		for(Vehicle i : arr)
		{
			System.out.println(i);
		}
	}
	
	/* In this method we print all vehicles existing inside the array Except for all rental vehicles  */
	public void showAvailableV()
	{
		for(Vehicle i : arr)
		{
			if(i.isRented() == false)
			{
				System.out.println(i);
			}
		}
	}
	
	/* In the method we change the type of vehicle also whether we want to rent it or not
	 *  and the seating capacity in addition the daily rental price.  */
	public void update(int id, String type, boolean rented, int cap, double PricePerDay)
	{
		int theIndex = id - 1001;
		
		 if(Vehicle.validateVehicleId(id) == true)
		 {
			 
			 if(Vehicle.validateVehicleType(type) == false)
			 {
				 System.out.println("Unvaild Vehicle Type!");
				 	
			 }
			 else if(Vehicle.validateCapacity(cap) == false)
			 {
				 System.out.println("Unvaild Capacity!");
				 	
			 }
			
			 arr[theIndex].setVehicleType(type) ;
			 arr[theIndex].setRented(rented) ;
			 arr[theIndex].setCapacity(cap);
			 arr[theIndex].setRentalPricePerDay(PricePerDay);
			 
		 }
	}
	
	/* In this method we search for the vehicle according to its name. */
	public void searchByType(String type)
	{
		boolean found = false;
		for(Vehicle t : arr)
		{
			if(t.getVehicleType().equalsIgnoreCase(type))
			{
				System.out.println(t);
				found = true;
			}
		}
		if(found == false)
			System.out.println("This Type is not found!");
	}

	/* In this method we search for the capacity of seats in the vehicle according to the capacity.  */
	public void searchByCap(int cap)
	{
		boolean found = false;
		for(Vehicle t : arr)
		{
			if(t.getCapacity() == cap)
			{
				System.out.println(t);
				found = true;
			}
		}
		if(Vehicle.validateCapacity(cap) == false)
		{
			System.out.println("Capicity is out of range it should to be between 2-7.");
		}else if(found == false)
		{
			System.out.println("This Capacity is not exist!");
		}
	}
	
	/* Adds a customer record if the cehicle is not rented. */
	public void addCR(String name, String id)
	{
		try 
		{
			if(count < 50)
			{
				int integerId = Integer.parseInt(id);
				
				customerRecords[count][0]= name;

				
				if(Vehicle.validateVehicleId(integerId) == true)
				{
					int index = integerId - 1001;
					Vehicle v = arr[index];
					
					if(v.isRented() == true)
					{
						System.out.println("This Vehicle is rented!");
					}else
					{
						customerRecords[count][1]= String.valueOf(integerId);
						count++;
						System.out.println("Customer added successfully.");
					}
				}else
				{
					System.out.println("Invalid ID it must to be between 1001-1050!");
				}
				
				
				
			}else
			{
				System.out.println("The list is full!");
			}
		}catch(NumberFormatException e)
		{
			System.out.println("Vehicle id must be a numeric value!");
		}
		
	}
	
	/* Searches for a customer by name and print their record if found */
	public void searchCustomerByTheName(String word)
	{
		boolean isFound = false;
		
		for(int i = 0; i < count;i++)
		{
			String customerName = customerRecords[i][0];
			
			if(customerName.toLowerCase().contains(word.toLowerCase()))
			{
				System.out.println("Customer: "+ customerName + " Vehicle ID: "+ customerRecords[i][1]);
				isFound = true;
			}
		}
		if(isFound == false)
		{
			System.out.println("No customer found!");
		}
	}
	
	/* Print all customer records. */
	public void displayAllCR()
	{
		if(count == 0)
		{
			System.out.println("No customer records found!");
		}
		for(int i = 0; i < count; i++)
		{
			System.out.println("Customer: " + customerRecords[i][0]+" Vehicle ID: "+ customerRecords[i][1]);
		}
	}
	
	
	/* Sorts vehicles alphabetically by their type and prints them. */
	public void sortVehicleType()
	{
		for(int i = 0;i<arr.length-1;i++)
		{
			for(int j = 0;j<arr.length-i-1;j++)
			{
				String type1 = arr[j].getVehicleType().toLowerCase();
				String type2 = arr[j+1].getVehicleType().toLowerCase();
				
				if(type1.compareTo(type2) > 0)
				{
					Vehicle temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
				}
			}
		}
		
		System.out.println("Vehicles sorted by type: ");
		for(Vehicle v : arr)
		{
			System.out.println(v);
		}
	}
	
	/* Loads vehicle data from the file and updates the array. */
	public void loadFromFile()
	{
		try 
		{
			File file = new File("Vehicle.txt");
			Scanner input = new Scanner(file);
			
			while(input.hasNextLine() == true)
			{
				String line = input.nextLine();
				String [] parts = line.split(",");
				if(parts.length != 4)
				{
					System.out.println("Skipping line: " + line);
					continue;
				}
				int id = Integer.parseInt(parts[0].trim());
				boolean rented = Boolean.parseBoolean(parts[1].trim());
				int capacity = Integer.parseInt(parts[2].trim());
				double price = Double.parseDouble(parts[3].trim());
				
				if(Vehicle.validateVehicleId(id) == false)
				{
					System.out.println("Skipping invalid ID: "+id);
					continue;
				}
				
				String type = Vehicle.inferVtfromId(id);
				int index = id - 1001;
				
				arr[index].setVehicleType(type);
				arr[index].setRented(rented);
				arr[index].setCapacity(capacity);
				arr[index].setRentalPricePerDay(price);
			}
			input.close();
			System.out.println("Vehicle data loaded from file.");
		}catch(FileNotFoundException e)
		{
			System.out.println("File not found: "+ e.getMessage());
		}catch(NumberFormatException e)
		{
			System.out.println("Number format error: " + e.getMessage());
		}
	}
	
	/* Saves the current vehicle data to the file Vehicle.txt. */
	public void saveToFile()
	{
		try
		{
			PrintWriter writer = new PrintWriter("Vehicle.txt");
			
			for(Vehicle v : arr)
			{
				int id = v.getVehicleId();
				boolean rented = v.isRented();
				int capacity = v.getCapacity();
				double price = v.getRentalPricePerDay();
				String line = id +","+ rented + "," + capacity + "," + price + "\n";
				writer.write(line);
			}
			writer.close();
			System.out.println("Vehicle data saved to vehicle.txt file");
		}catch(IOException e)
		{
			System.out.println("Error while saving data: "+ e.getMessage());
		}
		
	}
}