package org.solorossi.stackspark.support;

import org.springframework.context.MessageSource;
import org.springframework.context.MessageSourceResolvable;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;

import java.util.List;
import java.util.stream.Collectors;

/**
 * This class is used to resolve Spring error and message codes into readable i18n messages.
 * Message keys and values are stored in the {@code messages.properties} file.
 */
@Component
public class ErrorMessageResolver {

    public static final String DEFAULT_MESSAGE = "The message code is not found: [%s]";

    private final MessageSource messageSource;

    public ErrorMessageResolver( MessageSource messageSource ) {

        this.messageSource = messageSource;
    }

    public List<String> getMessages( Errors errors ) {

        return errors.getAllErrors().stream()
                .map( error -> messageSource.getMessage( error, LocaleContextHolder.getLocale() ) )
                .collect( Collectors.toList() );
    }

    public String getMessage( String code, Object... arguments ) {

        String defaultMessage = String.format( DEFAULT_MESSAGE, code );
        return messageSource.getMessage( code, arguments, defaultMessage, LocaleContextHolder.getLocale() );
    }

    public String getMessage( MessageSourceResolvable error ) {

        return messageSource.getMessage( error, LocaleContextHolder.getLocale() );
    }
}
