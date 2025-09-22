package Classes;

public class PinturaOleo extends Pintura{
	private String tipotela;

	public PinturaOleo(String tecnica, String tipotela) {
		super(tecnica);
		this.tipotela = tipotela;
	}

	public String getTipotela() {
		return tipotela;
	}

	@Override
	public String toString() {
		return "PinturaOleo [tipotela=" + tipotela + "]";
	}
	
	
}
