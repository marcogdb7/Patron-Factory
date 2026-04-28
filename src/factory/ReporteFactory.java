package factory;

import model.Reporte;

import java.util.List;

public abstract class ReporteFactory {

    public abstract Reporte crearReporte();

    public void procesarReporte(List<String> datos) {
        Reporte reporte = crearReporte();
        reporte.exportar(datos);
    }
}
