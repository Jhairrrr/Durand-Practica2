package app;

import Factory.CSVFactory;
import Factory.ExcelFactory;
import Factory.PDFFactory;
import Factory.ReporteFactory;
import Model.Reporte;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class mainReporte {
    static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        List<String> datosEjem= Arrays.asList("Venta 01 - $300 , Venta 02 - $500 , Venta 03 - $150");

        System.out.println("Ingrese el formato : PDF , CSV , Excel");
        String formato = sc.nextLine().toLowerCase();
        ReporteFactory factory;

        switch (formato){
            case "pdf":
                factory = new PDFFactory();
                break;
            case "csv":
                factory= new CSVFactory();
                break;
            case "excel":
                factory= new ExcelFactory();
                break;
            default:
                System.out.println("Formato no encontrasdo");
                return;
        }
Reporte MiReporte = factory.crearReporte();
MiReporte.extraer(datosEjem);


    }
}
