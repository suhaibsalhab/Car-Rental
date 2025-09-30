/*
 * Name: Suhaib_Salhab.
 * Student ID: "1243680".
 * Lap section number: "3".
 * */

package javaProject;

public class Vehicle 
{
	private int vehicleId;
	private String vehicleType;
	private boolean isRented;
	private int capacity;
	private double rentalPricePerDay;
	
	
	public Vehicle(int vehicleId, String vehicleType, boolean isRented, int capacity, double rentalPricePerDay) 
	{
		this.vehicleId = vehicleId;
		this.vehicleType = vehicleType;
		this.isRented = isRented;
		this.capacity = capacity;
		this.rentalPricePerDay = rentalPricePerDay;
	}

	/* This method checks whether the entered ID is within the allowed range  */
	public static boolean validateVehicleId(int id)
	{
		boolean flag = false;
		if(id >= 1001 && id <= 1050)
		{
			flag = true;
		}else
		{
			 flag = false;
		}
		return flag;
	}
	
	/* This method checks whether the car type is one of the three types mentioned 
	 * even if the letters are not identical in terms of capital and small letters.  */
	public static boolean validateVehicleType(String carType)
	{
		if(carType.equalsIgnoreCase("Sedan") || carType.equalsIgnoreCase("SUV") || carType.equalsIgnoreCase("Truck"))
		{
			return true;
		}else
		{
			return false;
		}
	}
	
	/* This method checks whether the capacity is within the allowed range.  */
	public static boolean validateCapacity(int capy)
	{
		return capy >= 2 && capy <= 7;
	}

	
	/* Infer Vehicle Type from Vehicle ID. */
	public static String inferVtfromId(int vehicleId)
	{
		if(validateVehicleId(vehicleId) == true)
		{
			if(vehicleId >= 1001 && vehicleId <= 1020)
			{
				return "Vehicle Type is: Sedan";
			}else if(vehicleId >= 1021 && vehicleId <= 1040)
			{
				return "Vehicle Type is: SUV";
			}else if(vehicleId >= 1041 && vehicleId <= 1050)
			{
				return "Vehicle Type is: Truck";
			}
		}
		return "Invalid vehicle ID you must enter an ID between 1001 and 1050!";
	}

	/* To string method.  */
	public String toString() {
		return "Vehicle [vehicleId= " + vehicleId + ", vehicleType= " + vehicleType + ", isRented= " + isRented
				+ ", capacity= " + capacity + ", rentalPricePerDay= " + rentalPricePerDay + "]";
	}
	
	/* Getters and setters.  */


	public int getVehicleId() {
		return vehicleId;
	}


	public void setVehicleId(int vehicleId) {
		this.vehicleId = vehicleId;
	}


	public String getVehicleType() {
		return vehicleType;
	}


	public void setVehicleType(String vehicleType) {
		this.vehicleType = vehicleType;
	}


	public boolean isRented() {
		return isRented;
	}


	public void setRented(boolean isRented) {
		this.isRented = isRented;
	}


	public int getCapacity() {
		return capacity;
	}


	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}


	public double getRentalPricePerDay() {
		return rentalPricePerDay;
	}


	public void setRentalPricePerDay(double rentalPricePerDay) {
		this.rentalPricePerDay = rentalPricePerDay;
	}

}