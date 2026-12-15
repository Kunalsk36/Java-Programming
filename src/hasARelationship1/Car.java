package hasARelationship1;

public class Car {
	private String modelName;
	private Engine engine;
	
	public String getModelName() {
		return modelName;
	}
	
	public void setModelName(String modelName) {
		this.modelName = modelName;
	}
	
	public Engine getEngine() {
		return engine;
	}
	
	public Car(String modelName, int cc) {
		this.modelName = modelName;
		engine = new Engine(cc);
	}
	
	@Override
	public String toString() {
		return "Car[modelName: "+modelName+", cc: "+engine.getCc()+"]";
	}
}