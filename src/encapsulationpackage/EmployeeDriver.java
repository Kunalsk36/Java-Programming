package encapsulationpackage;

public class EmployeeDriver {

	public static void main(String[] args) {
		Employee e = new Employee(1, "Kunal", "Software Developer", 25000);
		System.out.println(e);
		System.out.println(e.getEmployeeId());
		System.out.println(e.getSalary());
		e.working();
		e.setSalary(30000);
		System.out.println(e.getSalary());
	}

}
