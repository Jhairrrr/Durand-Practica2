package Model;

import java.util.List;

public class ReporteExcel implements Reporte{

    @Override
    public void extraer(List<String> dato) {
        System.out.println("Reporte-Excel " + "Exportando daots: " +dato);
    }
}
