package academy.container.lab3;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.config.BeanFactoryPostProcessor;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.stereotype.Component;

/**
 * SOLUTION 2: a BeanFactoryPostProcessor runs after all bean DEFINITIONS are registered but before
 * any regular bean is INSTANTIATED, so it can still change how beans will be created (lazy, scope,
 * class, property values). A BeanPostProcessor only sees instances, which is too late here.
 * As a @Bean method, a BFPP should be static: otherwise its @Configuration class must be
 * instantiated early to call the method, and that class then misses @Value/@Autowired processing.
 */
@Component
public class LazyReportsPostProcessor implements BeanFactoryPostProcessor {

    private static final String REPORTS_PACKAGE = "academy.container.lab3.reports.";

    @Override
    public void postProcessBeanFactory(ConfigurableListableBeanFactory beanFactory) throws BeansException {
        for (String name : beanFactory.getBeanDefinitionNames()) {
            BeanDefinition definition = beanFactory.getBeanDefinition(name);
            String className = definition.getBeanClassName();
            if (className != null && className.startsWith(REPORTS_PACKAGE)) {
                definition.setLazyInit(true);
            }
        }
    }
}
