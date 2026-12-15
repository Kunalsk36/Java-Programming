package hasARelationship2;

public class PhoneDriver {

	public static void main(String[] args) {
		Phone p = new Phone("Redmi", 20000);
		System.out.println(p);
		System.out.println(p.getBrandName());
		System.out.println(p.getPrice());
		p.setSimCard(new SimCard("Airtel"));
		System.out.println(p.getSimCard());
		System.out.println(p.getSimCard().getSimProvider());
	}

}
