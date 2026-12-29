package org.solorossi.stackspark.support;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.solorossi.stackspark.exception.BusinessErrors;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.context.support.StaticMessageSource;

import java.util.List;
import java.util.Locale;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * This class tests the {@code ErrorMessageResolver} methods that wrap the Spring
 * {@code MessageSource}.
 */
public class ErrorMessageResolverTest {

    private ErrorMessageResolver messageResolver;

    @BeforeEach
    void setUp() {

        StaticMessageSource messageSource = new StaticMessageSource();
        messageSource.addMessage( "user.welcome", Locale.US, "Welcome, {0}!" );

        messageResolver = new ErrorMessageResolver( messageSource );
    }

    @Test
    void getMessagesForErrors() {

        BusinessErrors errors = new BusinessErrors();
        errors.reject( "user.welcome", new Object[] { "Alex" }, null );
        List<String> messages = messageResolver.getMessages( errors );
        assertThat( messages ).contains( "Welcome, Alex!" );
    }

    @Test
    void getMessageForCodeAndArguments() {

        String message = messageResolver.getMessage( "user.welcome", "Alex" );
        assertThat( message ).isEqualTo( "Welcome, Alex!" );
    }

    @Test
    void getMessageForMessageSourceResolvable() {

        DefaultMessageSourceResolvable resolvable =
                new DefaultMessageSourceResolvable( new String[] { "user.welcome" }, new Object[] { "Alex" } );
        String message = messageResolver.getMessage( resolvable );
        assertThat( message ).isEqualTo( "Welcome, Alex!" );
    }
}
