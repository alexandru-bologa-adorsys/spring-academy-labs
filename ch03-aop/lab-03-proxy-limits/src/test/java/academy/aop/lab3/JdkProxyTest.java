package academy.aop.lab3;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.aop.support.AopUtils;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.autoconfigure.aop.AopAutoConfiguration;
import org.springframework.boot.autoconfigure.cache.CacheAutoConfiguration;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import static org.assertj.core.api.Assertions.assertThat;

/** Starts the same beans with JDK (interface) proxies instead of CGLIB class proxies. */
class JdkProxyTest {

    private final ApplicationContextRunner runner = new ApplicationContextRunner()
            .withConfiguration(AutoConfigurations.of(AopAutoConfiguration.class, CacheAutoConfiguration.class))
            .withUserConfiguration(AppBeans.class)
            .withPropertyValues("spring.aop.proxy-target-class=false");

    @Test
    @DisplayName("TODO 3: the app starts with JDK proxies, and reports still work")
    void worksWithInterfaceProxies() {
        runner.run(ctx -> {
            assertThat(ctx).hasNotFailed();
            assertThat(AopUtils.isJdkDynamicProxy(ctx.getBean(ReportService.class))).isTrue();
            ReportController controller = ctx.getBean(ReportController.class);
            controller.download("2026-11");
            controller.download("2026-11");
            assertThat(controller.download("2026-11")).isEqualTo("PDF report for 2026-11");
        });
    }

    @Configuration(proxyBeanMethods = false)
    @EnableCaching
    @ComponentScan(basePackageClasses = ReportService.class)
    static class AppBeans {
    }
}
