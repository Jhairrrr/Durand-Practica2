package Factory;

import Model.Reporte;
import Model.ReporteExcel;

public class ExcelFactory extends ReporteFactory{
    @Override
    public Reporte crearReporte() {
        return new ReporteExcel();
    }
}
