package org.solorossi.stackspark.config;

import org.solorossi.stackspark.repository.BaseJpaRepositoryImpl;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * This class is used to register BaseJpaRepositoryImpl as the default repository base class
 * so Spring uses it for all repositories instead of SimpleJpaRepository.
 */
@Configuration
@EnableJpaRepositories( basePackages = "org.solorossi.stackspark.repository",
                        repositoryBaseClass = BaseJpaRepositoryImpl.class )
public class SparkJpaConfig {

}
