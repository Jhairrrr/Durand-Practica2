package Factory;

import Model.Reporte;
import Model.ReportePDF;

public class PDFFactory extends ReporteFactory{
    @Override
    public Reporte crearReporte() {
        return new ReportePDF();
    }
}
