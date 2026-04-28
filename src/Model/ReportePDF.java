package Model;

import java.util.List;

public class ReportePDF implements Reporte{
    @Override
    public void extraer(List<String> dato) {
        System.out.println("Reporte-PDF " + "Exportando daots: " +dato);
    }
}
