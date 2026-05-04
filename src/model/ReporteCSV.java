package model;

import java.util.List;

public class ReporteCSV implements Reporte{
    @Override
    public void exportar(List<String> datos) {
        System.out.println("EXPORTANDO REPORTE EN CSV");
        System.out.println("Se estan procesando los siguientes datos:");
        for (String dato : datos) {
            System.out.println("[CSV] " + dato);
        }
        System.out.println("Exportacion CSV finalizada\n");
    }
}
