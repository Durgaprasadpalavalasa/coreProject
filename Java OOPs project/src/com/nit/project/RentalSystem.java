package com.nit.project;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Car {
	
	private String carId;
	private String brand;
	private String model;
	private double basePricePerDay;
    private boolean isAvailble;
	
	public Car(String carId, String brand, String model, double basePricePerDay) {
		this.carId= carId;
		this.brand= brand;
		this.model= model;
		this.basePricePerDay= basePricePerDay;
		this.isAvailble = true;
	}
	
	public String getCarId() {
		return carId;
	}
	public String getBrand() {
		return brand;
	}
	public String getModel() {
		return model;
	}
	public double calculatePrice(int rentalDays) {
		return basePricePerDay * rentalDays;
	}
	public boolean isAvailable() {
		return isAvailble;
	}
	public void rent() {
		isAvailble = false;
	}
	public void returnCar() {
		isAvailble= true;
	}
}

class Customer {
	private String customerId;
	private String name;
	
	public Customer(String customerId,String name) {
		this.customerId = customerId;
		this.name = name;
	}
	public String getCustomerId() {
		return customerId;
	}
	public String getName() {
		return name;
	}
}

class Rental {
	private Car car;
	private Customer customer;
	private int days;
	
	public Rental(Car car, Customer customer, int days) {
		this.car = car;
		this.customer = customer;
		this.days= days;
	}
	
	public Car getCar() {
		return car;
	}
	public Customer getCustomer() {
		return customer;
	}
	public int getDays() {
		return days;
	}
}

class CarRentalSystem{
	private List<Car> cars;
	private List<Customer> customers;
	private List<Rental> rentals;
	private String Customerid;
	private String anotherString;
	
	public CarRentalSystem() {
		cars = new ArrayList<>();
		customers = new ArrayList<>();
		rentals = new ArrayList<>();
}
	public void addCar(Car car) {
		cars.add(car);
	}
	public void addCustomer(Customer customer) {
		customers.add(customer);
	}
	public void rentCar(Car car, Customer customer , int days) {
		if(car.isAvailable()) {
			car.rent();
			rentals.add(new Rental(car,customer,days));
		}else {
			System.out.println("car is not available for rent");
		}
	}
	 
	public void returnCar(Car car) {
		car.returnCar();
		Rental rentalToRemove = null;
		for(Rental rental : rentals) {
			if(rental.getCar() == car) {
				rentalToRemove = rental;
				break;
			}
		}
	    if(rentalToRemove != null) {
	    	rentals.remove(rentalToRemove);
	    	System.out.println("car returned successfully");
	    }else {
	    	System.out.println("car was not returned");
	    }	
	}
	
	public void menu() {
		Scanner scn = new Scanner(System.in);
		
		while(true) {
			System.out.println("====Car Rental System");
			System.out.println("1. Rent Car");
			System.out.println("2.Return a Car");
			System.out.println("3.Exit");
			System.out.println("Enter your choice:");
			
			int choice = scn.nextInt();
			scn.nextLine();
			
			if(choice == 1) {
				System.out.println("\n== rent a car");
				System.out.println("Enter your name:");
				String customerName = scn.nextLine();
				
				System.out.println("\nAvailable Cars");
				for(Car car : cars) {
					if(car.isAvailable()) {
						System.out.println(car.getCarId()+" - "+car.getBrand()+" "+car.getModel());
					}
				}
				
				System.out.println("\nEnter the car ID you want to rent:");
				String carId = scn.nextLine();
				
				System.out.println("Enter the number of days for Rental:");
				int rentalDays = scn.nextInt();
				scn.nextLine();
				
				Customer  newCustomer = new Customer("CUS"+(customers.size()+1),customerName);
				addCustomer(newCustomer);
				
				Car selectedCar = null;
				for(Car car : cars) {
					if(car.getCarId().equals(carId)&& car.isAvailable()) {
						selectedCar = car;
						break;
					}
				}
				
				if(selectedCar != null) {
					double totalPrice = selectedCar.calculatePrice(rentalDays);
					System.out.println("\n==Rental Information==\n");
					System.out.println("customer ID:" + newCustomer.getCustomerId());
					System.out.println("customer Name:"+ newCustomer.getName());
					System.out.println("Car:" +selectedCar.getBrand()+" "+selectedCar.getModel());
					System.out.println("Rental Days:"+rentalDays);
					System.out.printf("Total price: $%.2f%n",totalPrice);
					
					System.out.println("\nConfirm rental (Y/N):");
					String confirm = scn.nextLine();
					
					if(confirm.equalsIgnoreCase( "Y")) {
						rentCar(selectedCar,newCustomer,rentalDays);
						System.out.println("\nCar rental successfully");
					}else {
						System.out.println("\nRental canceled");
					}
					
				}else {
					System.out.println("\nInvalid car selection or car not available for rent.");
				}
			}else if(choice == 2) {
				System.out.println("\n== Return a Car==\n");
				System.out.println("Enter the car ID you want to return:");
				String cardId = scn.nextLine();
				
				Car carToReturn = null;
				for(Car car : cars) {
					if(car.getCarId().equals(cardId)&& !car.isAvailable()) {
						carToReturn = car;
						break;
					}
				}
				if(carToReturn != null) {
					Customer customer = null;
					for(Rental rental : rentals) {
						if(rental.getCar()== carToReturn) {
							customer = rental.getCustomer();
							break;
						}
					}
				if(customer != null) {
					returnCar(carToReturn);
					System.out.println("car returned successfully by" + customer.getName());;
				}else {
					System.out.println("car was not rented or rental information is missing.");
				}	
				
				}else {
					System.out.println("invalid car ID or car is not rented.");
				}
				
			}else if(choice == 3) {
				break;
			}else {
				System.out.println("invalid choice. please enter a valid option.");
			}
			
		}
		System.out.println("\nThank you for using the Car Rental System!");
	}
	
}

public class RentalSystem {
	public static void main(String[] args) {
		CarRentalSystem rentalSystem = new CarRentalSystem();
		
		Car car1 = new Car("C001", "TOYOTO","camry",2300);
		Car car2 = new Car("C002", "HONDA","city",2500);
		Car car3 = new Car("C003", "HYUNDAI","i20",1800);
		Car car4 = new Car("C004", "MARUTHI SUZUKI","swift",1500);
		Car car5 = new Car("C005", "TATA","nexon",2200);
		Car car6 = new Car("C006", "MAHINDRA","thar",3500);
		Car car7 = new Car("C007", "KIA","seltos",2800);
		Car car8 = new Car("C008", "MG","Hector",3200);
		Car car9 = new Car("C009", "SKODA","Slavia",2600);
		Car car10 = new Car("C010", "VOLKSWAGEN","virtus",2700);
		
		rentalSystem.addCar(car1);
		rentalSystem.addCar(car2);
		rentalSystem.addCar(car3);
		rentalSystem.addCar(car4);
		rentalSystem.addCar(car5);
		rentalSystem.addCar(car6);
		rentalSystem.addCar(car7);
		rentalSystem.addCar(car8);
		rentalSystem.addCar(car9);
		rentalSystem.addCar(car10);
		
		rentalSystem.menu();
	}
	
}
