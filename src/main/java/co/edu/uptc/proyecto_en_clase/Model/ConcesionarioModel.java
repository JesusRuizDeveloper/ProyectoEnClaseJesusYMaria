package co.edu.uptc.proyecto_en_clase.Model;

import java.util.ArrayList;
import java.util.List;

public class ConcesionarioModel {
	private int idConcesionario;
	private String nombreConcesionario;
	// ubicacion extraida de google maps
	private String ubicacionConcesionario;
	private List<CarroModel>carros;
	
	
	public ConcesionarioModel(int idConcesionario, String nombreConcesionario, String ubicacionConcesionario) {
		this.idConcesionario = idConcesionario;
		this.nombreConcesionario = nombreConcesionario;
		this.ubicacionConcesionario = ubicacionConcesionario;
		this.carros = new ArrayList<>();
	}


	public int getIdConcesionario() {
		return idConcesionario;
	}


	public void setIdConcesionario(int idConcesionario) {
		this.idConcesionario = idConcesionario;
	}


	public String getNombreConcesionario() {
		return nombreConcesionario;
	}


	public void setNombreConcesionario(String nombreConcesionario) {
		this.nombreConcesionario = nombreConcesionario;
	}


	public String getUbicacionConcesionario() {
		return ubicacionConcesionario;
	}


	public void setUbicacionConcesionario(String ubicacionConcesionario) {
		this.ubicacionConcesionario = ubicacionConcesionario;
	}


	public List<CarroModel> getCarros() {
		return carros;
	}


	public void setCarros(List<CarroModel> carros) {
		this.carros = carros;
	}


	@Override
	public String toString() {
		return "ConcesionarioModel [idConcesionario=" + idConcesionario + ", nombreConcesionario=" + nombreConcesionario
				+ ", ubicacionConcesionario=" + ubicacionConcesionario + ", carros=" + carros + "]";
	}
	
}
