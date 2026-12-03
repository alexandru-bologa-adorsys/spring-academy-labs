package academy.aop.lab1;

import org.springframework.stereotype.Service;

@Timed
@Service
public class ReportService {

    public String daily() {
        return "daily report";
    }
}
