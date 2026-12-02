package controlador;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GestorArchivos {

    private final String carpetaDatos;

    public GestorArchivos(String carpetaDatos) {
        this.carpetaDatos = carpetaDatos;
        File directorio = new File(carpetaDatos);
        if (!directorio.exists()) {
            directorio.mkdirs();
        }
    }

    public String getCarpetaDatos() {
        return carpetaDatos;
    }

    public void guardarLineas(String nombreArchivo, List<String> lineas) throws IOException {
        File archivo = new File(carpetaDatos, nombreArchivo);
        try (BufferedWriter escritor = new BufferedWriter(new FileWriter(archivo))) {
            for (String linea : lineas) {
                escritor.write(linea);
                escritor.newLine();
            }
        }
    }

    public List<String> leerLineas(String nombreArchivo) throws IOException {
        List<String> lineas = new ArrayList<>();
        File archivo = new File(carpetaDatos, nombreArchivo);
        if (!archivo.exists()) {
            return lineas;
        }
        try (BufferedReader lector = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    lineas.add(linea);
                }
            }
        }
        return lineas;
    }
}