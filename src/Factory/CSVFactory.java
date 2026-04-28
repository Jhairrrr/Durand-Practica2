package Factory;

import Model.Reporte;
import Model.ReporteCSV;

public class CSVFactory extends ReporteFactory{
    @Override
    public Reporte crearReporte() {
        return new ReporteCSV();
    }
}
