package model;

import java.util.List;

public class ReportePDF implements Reporte{
    @Override
    public void exportar(List<String> datos) {

        System.out.println("PDF - Exportando datos : " + datos);
    }
}
