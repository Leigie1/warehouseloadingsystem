package lab;

import java.util.ArrayDeque;
import java.util.Scanner;

// Item class
class Item {
	String code;
	String name;
	int quantity;

// Constructor
	public Item(String code, String name, int quantity) {
		this.code = code;
		this.name = name;
		this.quantity = quantity;
	}

	public String toString() {
		return code + " | " + name + " | " + "qty=" + quantity;
	}
// toString() -> return formatted string
}

// Truck class
class Truck {
	String plate;
	String driver;

// Constructor
	Truck(String plate, String driver) {
		this.plate = plate;
		this.driver = driver;
	}

	public String toString() {
		return plate + " | " + driver;
	}
// toString() -> return formatted string
}

class LabExamEspina {
	static Scanner scan = new Scanner(System.in);
// Data structures
	ArrayDeque<Item> warehouseStack = new ArrayDeque<>();
	ArrayDeque<Truck> truckQueue = new ArrayDeque<>();

// Store item
	void storeItem() {
		System.out.println("Enter Item Code");
		String code = scan.next();
		System.out.println("Enter Item Name");
		String name = scan.next();
		System.out.println("Enter Item quantity");
		int quantity = scan.nextInt();

		Item item = new Item(code, name, quantity);

		warehouseStack.push(item);
// ask user for code, name, quantity
// create Item object
// warehouseStack.push(item);
	}

// View stack
	void viewWarehouseStack() {
		System.out.println("TOP →");
		warehouseStack.forEach(System.out::println);
		System.out.println("← BOTTOM");
// print "TOP →"
// loop through warehouseStack
// print each item
// print "← BOTTOM"
	}

// Register truck
	void registerTruck() {
		System.out.println("Enter Truck plate");
		String plate = scan.next();
		System.out.println("Enter Truck driver");
		String driver = scan.next();

		Truck truck = new Truck(plate, driver);

		truckQueue.offer(truck);
// ask user for plate, driver
// create Truck object
// truckQueue.offer(truck);
	}

// View trucks
	void viewWaitingTrucks() {
		System.out.println("Front →");
		truckQueue.forEach(System.out::println);
		System.out.println("← Rear");
// print "FRONT →"
// loop through truckQueue
// print each truck
// print "← REAR"
	}

// Load truck
	void loadNextTruck() {
		if (!warehouseStack.isEmpty() && !truckQueue.isEmpty()) {
			System.out.println("Loaded: " + warehouseStack.pop() + " → " + truckQueue.poll());
		} else
			System.out.println("No items or trucks available");
// pop item from warehouseStack
// poll truck from truckQueue
// if both not null → print "Loaded: [item] → [truck]"
// else → print "No items or trucks available"
	}

// Main menu
	void run() {
		while (true) {
			System.out.println("=== Warehouse Loading System ===" + "\n[1] Store item (push)"
					+ "\n[2] View warehouse stack" + "\n[3] Register arriving truck (enqueue)"
					+ "\n[4] View waiting trucks" + "\n[5] Load next truck (pop item + poll truck)" + "\n[0] Exit)");
			int choice = scan.nextInt();
// display menu
// read choice
			switch (choice) {
			case 1:
				storeItem();
				break;
			case 2:
				viewWarehouseStack();
				break;
			case 3:
				registerTruck();
				break;
			case 4:
				viewWaitingTrucks();
				break;
			case 5:
				loadNextTruck();
				break;
			case 0:
				System.out.println("Exiting...");
				System.exit(0);
			default:
				System.out.println("Exiting...");
				break;

			}
		}
	}

	public static void main(String[] args) {
		new LabExamEspina().run();
	}
}
