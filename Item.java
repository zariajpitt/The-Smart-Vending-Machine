
public class Item {
	private String name; // item name
	private int price; // price in cents
	private int quantity; // item quantity

	// Constructor
	public Item(String name, int price, int quantity){
		this.name = name;
		this.price = price;
		this.quantity = quantity;
	}

	// Getters and Setters
	public void setName(String name){
		this.name = name;
	}
	public String getName(){
		return name;
	}
	public void setPrice(int price){
		this.price = price;
	}
	public int getPrice() {
		return price;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public int getQuantity(){
		return quantity;
	}
	public void purchaseItem(){
		if(quantity > 0){
			quantity--;
		}
	}
}
