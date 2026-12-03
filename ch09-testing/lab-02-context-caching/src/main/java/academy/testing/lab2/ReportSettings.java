package academy.testing.lab2;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ReportSettings {

    private final int pageSize;

    public ReportSettings(@Value("${reports.page-size:20}") int pageSize) {
        this.pageSize = pageSize;
    }

    public int pageSize() {
        return pageSize;
    }
}
