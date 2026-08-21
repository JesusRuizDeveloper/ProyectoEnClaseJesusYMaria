package co.edu.uptc.proyecto_en_clase.Management;

import java.util.ArrayList;
import java.util.List;

import co.edu.uptc.proyecto_en_clase.Model.*;
import co.edu.uptc.proyecto_en_clase.DAO.*;

public class ConcesionarioManagement {
	List<ConcesionarioModel> concesionarios = new ArrayList<>();
	ConcesionarioDAO cd = new ConcesionarioDAO();
	
	public ConcesionarioManagement() {}
	
	public List<ConcesionarioModel> listarDatos(){
        return cd.leerArhivo();
    }

    public void cargarLista(){
        cd.escribirArchivo(concesionarios);

    }

    public void agregarConcesionario(ConcesionarioModel c){
        concesionarios.add(c);
    }
    
    public void agregarCarro(CarroModel carro){

    }
    
    //metodos que dejo el profe aqui
	
}
