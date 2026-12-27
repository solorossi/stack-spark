package org.solorossi.stackspark.stereotype;

import org.springframework.core.annotation.AliasFor;
import org.springframework.stereotype.Service;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * This annotation serves as a specialization of {@link Service @Service}, indicating that a class
 * is a "Business Service Facade" (in the Core J2EE patterns sense), or something similar.
 * Other architectural names would include Workflow, Use-Case processing, Orchestration, and Facade.
 * <p>
 * Generally, classes marked with this annotation would live in the layer between a web or ReST
 * controller layer and the domain service layer. An Application Service class would be used for
 * transaction coordination, DTO mapping, validation, and delegation to the Service layer for
 * utility or repository use.
 * <p>
 * An Application Service class would probably reference a number of Service classes to
 * perform the use case orchestration.
 */
@Target( ElementType.TYPE )
@Retention( RetentionPolicy.RUNTIME )
@Documented
@Service
public @interface ApplicationService {

    /**
     * The value may indicate a suggestion for a logical component name,
     * to be turned into a Spring bean in case of an autodetected component.
     */
    @AliasFor( annotation = Service.class )
    String value() default "";
}