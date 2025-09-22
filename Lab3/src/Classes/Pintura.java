package Classes;

public class Pintura extends Obra {
	private String tecnica;

	public Pintura(String tecnica) {
		super();
		this.tecnica = tecnica;
	}

	public String getTecnica() {
		return tecnica;
	}

	@Override
	public String toString() {
		return "Pintura [tecnica=" + tecnica + "]";
	}
	
	
}
