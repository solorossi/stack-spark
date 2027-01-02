package org.solorossi.stackspark.config;

import org.solorossi.stackspark.repository.BaseJpaRepositoryImpl;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.jpa.repository.config.JpaRepositoryConfigExtension;
import org.springframework.data.repository.config.RepositoryBeanDefinitionRegistrarSupport;
import org.springframework.data.repository.config.RepositoryConfigurationExtension;

import java.lang.annotation.Annotation;

/**
 * This class defines a repository registrar that overrides the configuration to use
 * our provided BaseJpaRespositoryImpl class, while inheriting the consumer's base packages.
 */
class SparkBaseJpaRepositoriesRegistrar extends RepositoryBeanDefinitionRegistrarSupport {

    @Override
    protected Class<? extends Annotation> getAnnotation() {

        return EnableJpaRepositories.class;
    }

    @Override
    protected RepositoryConfigurationExtension getExtension() {

        return new JpaRepositoryConfigExtension() {
            @Override
            public String getRepositoryBaseClassName() {

                return BaseJpaRepositoryImpl.class.getName();
            }
        };
    }
}
