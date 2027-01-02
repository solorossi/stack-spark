package org.solorossi.stackspark.config;

import org.solorossi.stackspark.support.ErrorMessageResolver;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.AutoConfigureAfter;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.context.MessageSourceAutoConfiguration;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;

/**
 * This class is used to get access to a consuming application's message source bean.
 */
@AutoConfiguration
@AutoConfigureAfter( MessageSourceAutoConfiguration.class )
public class SparkMessageSourceConfig {

    @Bean
    @ConditionalOnBean( MessageSource.class )
    @ConditionalOnMissingBean
    public ErrorMessageResolver errorMessageResolver( MessageSource messageSource ) {

        return new ErrorMessageResolver( messageSource );
    }
}
