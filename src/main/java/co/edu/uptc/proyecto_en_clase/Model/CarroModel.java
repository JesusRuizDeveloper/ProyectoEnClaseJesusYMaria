package co.edu.uptc.proyecto_en_clase.Model;

public class CarroModel {
	private int id;
	private String marca;
	private String color;
	private int modelo;
	private double precio;
	private String placa;

	public CarroModel(int id, String color, String marca, int modelo, double precio, String placa) {
		this.id = id;
		this.color = color;
		this.marca = marca;
		this.modelo = modelo;
		this.precio = precio;
		this.placa = placa;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public int getModelo() {
		return modelo;
	}

	public void setModelo(int modelo) {
		this.modelo = modelo;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public String getPlaca() {
		return placa;
	}

	public void setPlaca(String placa) {
		this.placa = placa;
	}

	@Override
	public String toString() {
		return "CarroModel [id=" + id + 
		", marca=" + marca + 
		", color=" + color + 
		", modelo=" + modelo + 
		", precio=" + precio + 
		", placa=" + placa + "]";
	}

	

}
