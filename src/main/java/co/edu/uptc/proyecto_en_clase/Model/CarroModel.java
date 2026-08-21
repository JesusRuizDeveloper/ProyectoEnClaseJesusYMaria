package co.edu.uptc.proyecto_en_clase.Model;

public class CarroModel {
	 private int id;
	    private String marca;
	    private String color;
	    private int modelo;

	    public CarroModel(int id, String color, String marca, int modelo) {
	        this.id = id;
	        this.color = color;
	        this.marca = marca;
	        this.modelo = modelo;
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

	    @Override
	    public String toString() {
	        return "CarroModel{" +
	                "color='" + color + '\'' +
	                ", id=" + id +
	                ", marca='" + marca + '\'' +
	                ", modelo=" + modelo +
	                '}';
	    }
}
