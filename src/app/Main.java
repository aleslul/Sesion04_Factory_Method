package app;

import factory.CSVFactory;
import factory.ExcelCreator;
import factory.PDFFactory;
import factory.ReporteFactory;
import model.Reporte;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;


/*
    Integrantes:
        - Becerra Montejo Enzo Giovanny
        - Becerra Montenegro Alessandro
*/

public class Main {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        List<String> datosVentas = new ArrayList<>(); //Datos completamente inventados
        datosVentas.add("Venta 001: S/.10.00");
        datosVentas.add("Venta 002: S/.344.00");
        datosVentas.add("Venta 003: S/.4567.00");
        datosVentas.add("Venta 004: S/.9.99");

        System.out.println( "--- BIENVENIDO ---");
        System.out.println("Elja el formato del reporte a crear (excel | pdf | csv): ");
        String formatoSeleccionado = sc.next();
        ReporteFactory rc = obtenerCreator(formatoSeleccionado);

        if (rc != null) {
            Reporte reporte = rc.crearReporte();
            reporte.exportar(datosVentas);
        } else {
            System.out.println("No se han encontrado generador de reporte");
        }
    }

    private static ReporteFactory obtenerCreator(String formato) {
        switch (formato.toLowerCase()) {
            case "pdf":
                return new PDFFactory();
            case "excel":
                return new ExcelCreator();
            case "csv":
                return new CSVFactory();
            default:
                System.out.println("Esa no es una opcion valida\n");
                return null;
        }
    }
}
