package Model;

import java.util.List;

public class ReporteCSV implements Reporte{

    @Override
    public void extraer(List<String> dato) {
        System.out.println("Reporte-CSV " + "Exportando daots: " +dato);
    }
}
