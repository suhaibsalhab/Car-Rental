/*
 * Name: Suhaib Salhab.
 * Student ID: 1243680.
 * Lap section number: 3.
 * */

package javaProject;

import java.util.Scanner;

public class Driver 
{
	/* In this method we print the menu on the screen according to the users choice and run the program.  */
	public static void main(String [] args)
	{
		Scanner scan = new Scanner(System.in);
		VehicleManagement vm = new VehicleManagement();
		int numInMenu = 0;
		
		while(numInMenu != 12)
		{
			System.out.println(" ------------------------------------------------");
			System.out.println(" Vehicle Rental Management System: \n ------------------------------------------------");
			System.out.println("  1. Show All Vehicles");
			System.out.println("  2. Show Available Vehicles");
			System.out.println("  3. Change Vehicle Type");
			System.out.println("  4. Search by Vehicle Type");
			System.out.println("  5. Search by Seating Capacity");
			System.out.println("  6. Add a Customer Records");
			System.out.println("  7. Search for Customer by Name");
			System.out.println("  8. Display all Customer Records");
			System.out.println("  9. Sort and display Vehicles by Vehicles type");
			System.out.println(" 10. Load Vehicle details from a file ");
			System.out.println(" 11. Save Vehicle data to file");
			System.out.println(" 12. Quit \n ________________________________________________");
			
			numInMenu = scan.nextInt();
			
			switch(numInMenu)
			{
				case 1: vm.showAllVehicles();
								break;
				case 2: vm.showAvailableV();
								break;
				case 3: 
						System.out.println("Enter the ID number between 1001-1050:");
						int id = scan.nextInt();
						if(Vehicle.validateVehicleId(id) == false)
						{
							System.out.println("Invaild value it should to be between 1001-1025!");
								break;
						}
						else
						{
							System.out.println("Enter the Vehicle Type:");
							String type = scan.next();
							if(Vehicle.validateVehicleType(type) == false)
							{
								System.out.println("This type is nut found!");
									break;
							}
							else
							{
								System.out.println("Is it Rented? answer by write true or false:");
								boolean isRented = scan.nextBoolean();
								
								System.out.println("Enter the Capacity between 2-7:");
								int cap = scan.nextInt();
								if(Vehicle.validateCapacity(cap) == false)
								{
									System.out.println("Capicity is out of range it should to be between 2-7.");
										break;
								}
								
								System.out.println("Enter the Rental Price Per Day:");
								double PricePerDay = scan.nextDouble();
							
								vm.update(id, type, isRented, cap, PricePerDay);
									break;
							}
								
								
						}
						
						
						
				case 4:	
						System.out.println("Enter the Vehicle Type:");
						String vt = scan.next();
					
						vm.searchByType(vt);
							break;
						
				case 5:	
						System.out.println("Enter the Capacity between 2-7:");
						int c = scan.nextInt();
					
						vm.searchByCap(c);
							break;
							
							
				case 6: 
						scan.nextLine();
					
						System.out.println("Enter the Customer Name: ");
						String theName = scan.nextLine();
						
						System.out.println("Enter the Vehicle ID to rent: ");
						String theId = scan.nextLine();
						
						vm.addCR(theName, theId);
							break;
							
				case 7:
						scan.nextLine();
						
						System.out.println("Enter the first or last name to search: ");
						String word = scan.nextLine();
						
						vm.searchCustomerByTheName(word);
							break;
							
				case 8:
						vm.displayAllCR();
							break;
							
				case 9:
						vm.sortVehicleType();
							break;
							
				case 10:
						vm.loadFromFile();
							break;
					
				case 11:
						vm.saveToFile();
							break;
				
							
				case 12: System.out.println("  QUIT");
							break;
							
				default : System.out.println("Invalid choice!");
			}
		}
	}
}