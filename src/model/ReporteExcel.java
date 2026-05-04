package model;

import java.util.List;

public class ReporteExcel implements Reporte{
    @Override
    public void exportar(List<String> datos) {
        System.out.println("EXPORTANDO REPORTE EN EXCEL");
        System.out.println("Procesando los siguientes datos:");
        for (String dato : datos) {
            System.out.println("[EXCEL] " + dato);
        }
        System.out.println("Exportacion Excel finalizada\n");
    }
}
