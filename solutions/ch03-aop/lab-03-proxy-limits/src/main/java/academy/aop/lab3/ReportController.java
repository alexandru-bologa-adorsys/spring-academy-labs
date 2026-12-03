package academy.aop.lab3;

import org.springframework.stereotype.Component;

/**
 * Solution (TODO 3): depend on the interface. A JDK proxy implements ReportService but is not a PdfReportService,
 * so injecting the class fails with BeanNotOfRequiredTypeException.
 */
@Component
public class ReportController {

    private final ReportService reports;

    public ReportController(ReportService reports) {
        this.reports = reports;
    }

    public String download(String month) {
        return reports.monthly(month);
    }
}
