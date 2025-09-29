import java.util.*;

public class VendingMachine{

	static ArrayList<Item> itemList = new ArrayList<Item>();
	static ManagePay payment = new ManagePay();
	static EnumMap<Coin, Integer> bankMap = new EnumMap<>(Coin.class); // used to hold bank inventory
	public static void main(String[] args){
		// CHANGED CODE 
		initItemList(); // Initialize the items for sale
		initBank(); // Initialize the amount of Coins that are in the bank
		Scanner sc = new Scanner(System.in);
		while (true) {
			mainMenu(); // show main menu
			String input = sc.nextLine();
			if ("3".equals(input)) break; // input of 3 ends the session
			if ("1".equals(input)) {
				clearScreen();
				System.out.println("Inserted total: " + fmt(payment.getTotalInserted()));
				for (int i = 0; i < itemList.size(); i++) { // display items in itemList
					Item it = itemList.get(i);
					System.out.println(i + ". " + it.getName() + ", Quantity: " + it.getQuantity() + ", Price: " + fmt(it.getPrice()));
				}
				System.out.println("Choose an item to purchase (type a number)");
				try{
					int purchaseIndex = Integer.parseInt(sc.nextLine()); // index for selected item
					if (purchaseIndex < 0 || purchaseIndex >= itemList.size()) { System.out.println("Invalid selection"); continue; }
					Item it = itemList.get(purchaseIndex); // selected item
					// check if in stock
					if (it.getQuantity() == 0) { System.out.println("Item Out of Stock"); sc.nextLine(); continue; }
					int price = it.getPrice();
					int inserted = payment.getTotalInserted();
					
					if(inserted > 0){// if inserted is greater than 0 the user is not using a credit card
						// check if user has sufficient funds
						if (inserted < price) { System.out.println("Insufficient funds"); sc.nextLine(); continue; }
						int change = inserted - price;
						String breakdown = coinChange(change);
						if (breakdown.startsWith("Exact change not available")) { System.out.println(breakdown); sc.nextLine(); continue; }
						it.purchaseItem();
						payment.resetTotal(); // reset after successful purchase
						System.out.println("Change: " + fmt(change));
						System.out.println(breakdown);
					}
					else{
						System.out.println("Would you like to pay with Credit Card? (Type yes or no)");

						if(sc.nextLine().equals("yes")){
							System.out.print("Please enter your Credit Card number: ");
							String creditCard = sc.nextLine();
							PaymentInterface payInterface = new ChaseBank();
							
							if (payInterface.validatePayment(creditCard, price)) {
								// Complete the purchase
								System.out.println("Credit Card Purchase Completed");
								it.purchaseItem();

							}
							else{System.out.println("Something went wrong Credit Card Purchase incomplete");}
						}
						else{continue;}
						// END OF CHANGED CODE
					}
					System.out.println("Press enter to return to the main menu.");
					sc.nextLine();
				} catch (Exception e) {
					System.out.println("Invalid selection");
				}
			} else if ("2".equals(input)) { // insert coins
				insertCoins(sc);
			} else if ("4".equals(input)) { // show bank inventory
				clearScreen();
				System.out.println("=== Bank Inventory ===");
				for (Coin c : Coin.values()) System.out.println(c.name() + ": " + bankMap.getOrDefault(c, 0));
				int total = 0; for (Coin c : Coin.values()) total += bankMap.getOrDefault(c,0) * c.getValue();
				System.out.println("Total in bank: " + fmt(total));
				System.out.println("Press enter to return to the main menu.");
				sc.nextLine();
			}
            else{System.out.println("Invalid Input");}
		}
	}

	public static void clearScreen() {
		for (int i = 0; i < 50; i++) System.out.println();
	}
	public static void insertCoins(Scanner s){ // insert coins into bank and user balance (payment)
		while (true) {
			clearScreen();
			System.out.println("=== Insert Coins ===");
			System.out.println("Current total: " + fmt(payment.getTotalInserted()));
			System.out.println("1. Insert Penny (1¢)");
			System.out.println("2. Insert Nickel (5¢)");
			System.out.println("3. Insert Dime (10¢)");
			System.out.println("4. Insert Quarter (25¢)");
			System.out.println("5. Return to main menu");
            System.out.println("6. Return coins");
			System.out.print("Select coin to insert (1-6): ");
			String coinChoice = s.nextLine();
			if ("5".equals(coinChoice)) return;
			switch(coinChoice){
				case "1": payment.insertCoin(1); bankMap.put(Coin.PENNY, bankMap.get(Coin.PENNY) + 1); break;
				case "2": payment.insertCoin(5); bankMap.put(Coin.NICKEL, bankMap.get(Coin.NICKEL) + 1); break;
				case "3": payment.insertCoin(10); bankMap.put(Coin.DIME, bankMap.get(Coin.DIME) + 1); break;
				case "4": payment.insertCoin(25); bankMap.put(Coin.QUARTER, bankMap.get(Coin.QUARTER) + 1); break;
                case "6": System.out.println(coinChange(payment.getTotalInserted())); payment.resetTotal(); break;
				default: System.out.println("Invalid choice. Please try again.");
			}
		}
	}

	public static void mainMenu(){ // main menu method
		clearScreen();
		System.out.println("Welcome to The Smart Vending Machine");
		System.out.print("1. Display Items\n2. Insert Coins\n3. End\n4. View Machine Inventory\nPlease enter a number: ");
	}
	
	private static String fmt(int cents) { // format cents as dollars
		return String.format("$%.2f", cents / 100.0);
	}

	private static void initBank(){
		for (Coin c : Coin.values()) bankMap.put(c, 0);
		bankMap.put(Coin.QUARTER, bankMap.get(Coin.QUARTER) + 40); // $10.00 in quarters
		bankMap.put(Coin.DIME, bankMap.get(Coin.DIME) + 50);      // $5.00 in dimes
		bankMap.put(Coin.NICKEL, bankMap.get(Coin.NICKEL) + 50);  // $2.50 in nickels
		bankMap.put(Coin.PENNY, bankMap.get(Coin.PENNY) + 100);   // $1.00 in pennies
	}

	private static void initItemList(){
		itemList.add(new Item("Coca Cola", 150, 10)); // items for sale inside the vending machine
		itemList.add(new Item("Pepsi", 150, 8));
		itemList.add(new Item("Water Bottle", 100, 15));
		itemList.add(new Item("Chips", 125, 12));
		itemList.add(new Item("Chocolate Bar", 200, 5));
	}

    public static String coinChange(int cents){
		// Use division in descending coin order
		EnumMap<Coin, Integer> use = new EnumMap<>(Coin.class);
		for (Coin c : Coin.values()) use.put(c, 0);
		int remaining = cents;
		for (Coin c : Coin.values()){
			int want = remaining / c.getValue(); // number of this coin desired
			if (want <= 0) continue;
			int available = bankMap.getOrDefault(c, 0); // coins available in bank
			int take = Math.min(want, available); // take the min of want and available
			if (take > 0){
				use.put(c, take); // put what we took in "use" to keep track of how much is leaving the bank
				remaining -= take * c.getValue();
			}
		}
		if (remaining != 0){
			return "Exact change not available. Please insert exact amount or different coins.";
		}
		for (Coin c : Coin.values()){
			bankMap.put(c, bankMap.get(c) - use.get(c)); // deduct dispensed coins from bank
		}
		StringBuilder sb = new StringBuilder(); // build change breakdown string
		for (Coin c : Coin.values()){
			int cnt = use.get(c);
			if (cnt > 0) sb.append(c.name()).append(": ").append(cnt).append("\n");
		}
		return sb.toString();
	}
}