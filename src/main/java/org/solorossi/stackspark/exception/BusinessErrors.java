package org.solorossi.stackspark.exception;

import org.springframework.ui.Model;
import org.springframework.validation.MapBindingResult;

import java.util.HashMap;

/**
 * An error collector for the business (application service) layer that is similar to the
 * Spring MVC binding results error collector for web page validation.
 * <p>
 * Web controller classes should use the constructor that takes a Model object and
 * pass it down to the application service layer for error collection.
 * <p>
 * ReST controller classes and unit tests can use the no argument constructor.
 */
public class BusinessErrors extends MapBindingResult {

    public BusinessErrors() {

        super( new HashMap<String, Object>(), "orchestration" );
    }

    public BusinessErrors( Model model ) {

        super( new HashMap<String, Object>(), "orchestration" );
        model.addAttribute( "businessErrors", this );
    }
}
