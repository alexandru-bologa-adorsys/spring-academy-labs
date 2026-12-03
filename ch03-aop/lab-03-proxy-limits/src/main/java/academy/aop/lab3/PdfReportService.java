package academy.aop.lab3;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.concurrent.atomic.AtomicInteger;

@Service
public class PdfReportService implements ReportService {

    private final AtomicInteger builds = new AtomicInteger();

    @Override
    @Cacheable("reports")
    public String monthly(String month) {
        builds.incrementAndGet();
        return "PDF report for " + month;
    }

    public int builds() {
        return builds.get();
    }
}
