package co.edu.uptc.proyecto_en_clase.Util;

import java.util.List;

import co.edu.uptc.proyecto_en_clase.Model.*;

public class CarroUtil {
	
	//constructor vacio
	public CarroUtil () {}
	
	public List<CarroModel> CarrosMenoresA(List<CarroModel> carros, int modelo) {
		return carros.stream().filter(c -> c.getModelo()<modelo).toList();
	}

		public List<CarroModel> CarrosMayoresA(List<CarroModel> carros, int modelo) {
		return carros.stream().filter(c -> c.getModelo()>modelo).toList();
	}
	
	public CarroModel findById(List<CarroModel> carros, int id) {
		return carros.stream().filter(c-> c.getId() == id).findFirst().orElse(null);
	}
	
	
	
}