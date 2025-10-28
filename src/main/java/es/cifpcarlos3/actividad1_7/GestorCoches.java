package es.cifpcarlos3.actividad1_7;

import es.cifpcarlos3.actividad1_7.vo.Coches;
import tools.jackson.dataformat.xml.XmlMapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class GestorCoches {
    public static void main(String[] args) {
        Path dir_base = Path.of("src", "main", "java", "es", "cifpcarlos3", "actividad1_7");
        Path txt = dir_base.resolve("coches.txt");
        Path xml = dir_base.resolve("coches.xml");

        List<Coches> coches = new ArrayList<>();

        int lineasLeidas = 0;
        int lineasValidas = 0;
        int lineasIgnoradas = 0;

        try (var br = Files.newBufferedReader(txt, StandardCharsets.UTF_8)) {
            String linea;
            while ((linea = br.readLine()) != null) {
                lineasLeidas++;
                String[] datos = linea.split(",", -1);

                if (datos.length != 4) {
                    System.out.println("Línea " + lineasLeidas + " ignorada: número de campos incorrecto");
                    lineasIgnoradas++;
                    continue;
                }

                try {
                    String marca = datos[0].trim();
                    String modelo = datos[1].trim();
                    String color = datos[2].trim();
                    int anyo = Integer.parseInt(datos[3].trim());
                    Coches coche = new Coches(marca, modelo, color, anyo);
                    coches.add(coche);
                    lineasValidas++;
                }catch (NumberFormatException e) {
                    System.out.println("Línea " + lineasLeidas + " ignorada: año no numérico");
                    lineasIgnoradas++;
                }
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try (var br = Files.newBufferedWriter(xml, StandardCharsets.UTF_8)) {
            var mapper = new XmlMapper();

            var writer = mapper.writerWithDefaultPrettyPrinter();
            writer.writeValue(xml.toFile(), coches);
        }catch (IOException e){
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Leídas: " + lineasLeidas + " | Válidas: " + lineasValidas + " | Ignoradas: " + lineasIgnoradas);
        System.out.println("JSON generado en: " + xml.toAbsolutePath());
    }
}