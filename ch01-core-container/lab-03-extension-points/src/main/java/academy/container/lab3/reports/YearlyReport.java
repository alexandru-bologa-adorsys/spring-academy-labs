package academy.container.lab3.reports;

import org.springframework.stereotype.Component;

/** Takes ages to build. Nobody should pay for it at startup unless they actually use it. */
@Component
public class YearlyReport {

    public String title() {
        return "Yearly report";
    }
}
