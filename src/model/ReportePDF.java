package model;

import java.util.List;

public class ReportePDF implements Reporte{
    @Override
    public void exportar(List<String> datos) {
        System.out.println("EXPORTANDO REPORTE EN PDF");
        System.out.println("Procesando los siguientes datos:");
        for (String dato : datos) {
            System.out.println("[PDF] " + dato);
        }
        System.out.println("Exportacion PDF finalizada\n");
    }
}
