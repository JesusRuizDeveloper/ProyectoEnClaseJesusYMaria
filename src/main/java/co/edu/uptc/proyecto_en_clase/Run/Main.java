package co.edu.uptc.proyecto_en_clase.Run;

import java.util.List;

import co.edu.uptc.proyecto_en_clase.Model.*;
import co.edu.uptc.proyecto_en_clase.Management.*;
import co.edu.uptc.proyecto_en_clase.Util.*;

public class Main {
	public static void main(String[] args) {
		
        ConcesionarioManagement cm = new ConcesionarioManagement();
        CarroModel carro1 = new CarroModel(1,"Rojo", "Toyota", 2020);
        CarroModel carro2 = new CarroModel(2,"Azul", "Honda", 2021);
    

        cm.agregarCarro(carro1);
        cm.agregarCarro(carro2);

        cm.cargarLista();
        cm.listarDatos().forEach(System.out::println);

        
    }
}