package academy.aop.lab3;

import org.springframework.stereotype.Component;

/**
 * TODO 3: This works today, because Boot creates CGLIB class proxies. Some teams (and some libraries) switch to
 *         JDK interface proxies with spring.aop.proxy-target-class=false. Then the application no longer starts.
 *         Make this class work with both kinds of proxy.
 */
@Component
public class ReportController {

    private final PdfReportService reports;

    public ReportController(PdfReportService reports) {
        this.reports = reports;
    }

    public String download(String month) {
        return reports.monthly(month);
    }
}
