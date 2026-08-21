package co.edu.uptc.proyecto_en_clase.DAO;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

import co.edu.uptc.proyecto_en_clase.Model.*;

/*public class CarroDAO {
	private final String archivo = "src/main/resources/archivos/carros.json";
    private Gson gson = new Gson();

    //Constructor vacio para implementar despues
    public CarroDAO() {

    }
    
    //Metodo LEER ARCHIVO (cambiar tres (Carro Model)) | desde Json
    public List<CarroModel> leerArhivo() {
        try (Reader reader = new FileReader(archivo)) {
            Type tipoLista = new TypeToken<List<CarroModel>>() {}.getType();
            List<CarroModel> lista = gson.fromJson(reader, tipoLista);
            return lista != null ? lista : new ArrayList<>();
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }

    //Metodo ESCRIBIR ARCHIVO | a Json
    public void escribirArchivo(List<CarroModel> carros) {
        try (Writer writer = new FileWriter(archivo)) {
            gson.toJson(carros, writer);
        }  catch (IOException e) {
            e.printStackTrace();
        }
    }

    
}*/