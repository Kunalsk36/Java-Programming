package hasARelationship2;

public class Phone {
	private String brandName;
	private double price;
	private SimCard simcard;
	
	public Phone(String brandName, double price) {
		this.brandName = brandName;
		this.price = price;
	}
	
	public String getBrandName() {
		return brandName;
	}
	
	public double getPrice() {
		return price;
	}
	
	public void setBrandName(String brandName) {
		this.brandName = brandName;
	}
	
	public void setPrice(double price) {
		this.price = price;
	}
	
	public SimCard getSimCard() {
		return simcard;
	}
	
	public void setSimCard(SimCard simcard) {
		this.simcard = simcard;
	}
	
	@Override
	public String toString() {
		return "Phone[brandName : "+brandName+", price : "+price+"]";
	}
}
