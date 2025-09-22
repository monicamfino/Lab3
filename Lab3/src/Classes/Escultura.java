package Classes;

public class Escultura extends Obra{
	private String material;

	public Escultura(String material) {
		super();
		this.material = material;
	}

	public String getMaterial() {
		return material;
	}

	@Override
	public String toString() {
		return "Escultura [material=" + material + "]";
	}
	
	
}
