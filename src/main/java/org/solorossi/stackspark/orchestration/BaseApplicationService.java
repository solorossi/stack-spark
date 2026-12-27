package org.solorossi.stackspark.orchestration;

import org.solorossi.stackspark.support.ErrorMessageResolver;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * This class is an abstract base application service class that provides a number of pre-wired support beans.
 * Subclasses should extend this class with concrete {@code @ApplicationService} implementations.
 */
public abstract class BaseApplicationService {

    protected ErrorMessageResolver errorMessageResolver;

    // Spring will automatically invoke this method on the subclass instance
    // right after the subclass constructor finishes.
    @Autowired
    public final void setBaseDependencies( ErrorMessageResolver errorMessageResolver ) {

        this.errorMessageResolver = errorMessageResolver;
    }
}
