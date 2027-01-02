package org.solorossi.stackspark.config;

import jakarta.persistence.EntityManager;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.data.jpa.autoconfigure.DataJpaRepositoriesAutoConfiguration;
import org.springframework.boot.hibernate.autoconfigure.HibernateJpaAutoConfiguration;
import org.springframework.context.annotation.Import;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.JpaRepositoryConfigExtension;
import org.springframework.data.jpa.repository.support.JpaRepositoryFactoryBean;

import javax.sql.DataSource;

/**
 * This class is used to register BaseJpaRepositoryImpl as the default repository base class
 * so Spring uses it for all repositories instead of SimpleJpaRepository.
 */
@AutoConfiguration( before = DataJpaRepositoriesAutoConfiguration.class,
                    after = HibernateJpaAutoConfiguration.class )
@ConditionalOnBean( { DataSource.class, EntityManager.class } )
@ConditionalOnClass( JpaRepository.class )
@ConditionalOnMissingBean( { JpaRepositoryFactoryBean.class, JpaRepositoryConfigExtension.class } )
@ConditionalOnProperty( prefix = "spring.data.jpa.repositories",
                        name = "enabled",
                        havingValue = "true",
                        matchIfMissing = true )
@Import( SparkBaseJpaRepositoriesRegistrar.class )
public class SparkJpaConfig {

}
