package hasARelationship2;

public class SimCard {
	private String simProvider;
	
	public String getSimProvider() {
		return simProvider;
	}
	
	public void setSimProvider(String simProvider) {
		this.simProvider = simProvider;
	}
	
	public SimCard(String simProvider) {
		this.simProvider = simProvider;
	}
	
	@Override
	public String toString() {
		return "SimCard[simProvider : "+simProvider+"]"; 
	}
}