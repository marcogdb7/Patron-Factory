package app;

import factory.CsvFactory;
import factory.ExcelFactory;
import factory.PDFFactory;
import factory.ReporteFactory;

import java.util.Arrays;
import java.util.List;

public class appMain {
    static void main(String[] args) {
        List<String> datos = Arrays.asList("Entrada Sala 1" , "Combo Gigante" , "Entrada Sala 3");

        ReporteFactory fabrica;

        fabrica = new PDFFactory();
        fabrica.procesarReporte(datos);

        fabrica = new ExcelFactory();
        fabrica.procesarReporte(datos);

        fabrica = new CsvFactory();
        fabrica.procesarReporte(datos);
    }
}
