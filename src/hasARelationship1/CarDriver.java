package hasARelationship1;

public class CarDriver {

	public static void main(String[] args) {
		Car c = new Car("Honda SUV", 300);
		System.out.println(c);
		System.out.println(c.getModelName());
		System.out.println(c.getEngine().getCc());

	}

}
