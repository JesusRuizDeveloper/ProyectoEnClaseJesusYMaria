package co.edu.uptc.proyecto_en_clase.DTO;

public class RespuestasDTO {
	private String placa;
	private String valor;
	private boolean cumpleConRequisitos;
	
	public RespuestasDTO(String placa, String valor, boolean cumpleConRequisitos) {
		this.placa = placa;
		this.valor = valor;
		this.cumpleConRequisitos = cumpleConRequisitos;
	}

	public String getPlaca() {
		return placa;
	}

	public void setPlaca(String placa) {
		this.placa = placa;
	}

	public String getValor() {
		return valor;
	}

	public void setValor(String valor) {
		this.valor = valor;
	}

	public boolean isCumpleConRequisitos() {
		return cumpleConRequisitos;
	}

	public void setCumpleConRequisitos(boolean cumpleConRequisitos) {
		this.cumpleConRequisitos = cumpleConRequisitos;
	}
	
	
	
	
}