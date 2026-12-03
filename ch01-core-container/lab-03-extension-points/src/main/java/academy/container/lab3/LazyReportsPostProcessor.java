package academy.container.lab3;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanFactoryPostProcessor;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.stereotype.Component;

/**
 * TODO 2: Every bean in the package academy.container.lab3.reports
 *  must be created lazily (on first use), without touching the report classes.
 *  Implement this BeanFactoryPostProcessor: walk the bean definitions and mark the right ones lazy.
 *  Hints: beanFactory.getBeanDefinitionNames(), getBeanDefinition(name), getBeanClassName(), setLazyInit(true).
 *  Questions:
 *  - Why must this be a BeanFactoryPostProcessor and not a BeanPostProcessor?
 *  - If you declared this as a @Bean method in a @Configuration class, why should that method be static?
 */
@Component
public class LazyReportsPostProcessor implements BeanFactoryPostProcessor {

    @Override
    public void postProcessBeanFactory(ConfigurableListableBeanFactory beanFactory) throws BeansException {
    }
}
