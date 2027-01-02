# Stack Spark

Ignite the Spark to bootstrap a new Spring Boot application with a set of full stack base classes.
This library can be used as a starter to bypass the drudgery of creating boilerplate code for
each layer of an application.

Assuming a relational database is the bottom of the stack and web or ReST controllers are at the
top of the stack, this project provides for many of the layers of a Domain-Driven Design (DDD).
The design concentrates more on the Spring service layer rather than silos of individual
business rules.

The service layer is split into two parts; a traditional @Service component layer that mainly
handles entity and repository processing, and an application service component layer that
functions as the business layer handling, validation, DTO mapping, use-case processing,
transactions, and multiple service interactions. 

A new annotation, @ApplicationService, serves as a specialization of the @Service annotation,
indicating the bean serves as this business orchestration or facade layer. This project also
introduces a BusinessErrors object. This is an error collector for the (application service)
layer that is similar to the Spring MVC binding results error collector for web page validation.
Instead of just a controller form POST having access to a BindingResults object, any web
request that uses the application service layer can create and pass a BusinessErrors object.

This provides a number of benefits.
The web or ReST layer can concentrate only on presentation. Web methods become lean, basically
create the errors object, call the application service to get a DTO, and render the next page.
For a POST of data, the BindingResults from Spring MVC
can also be passed to the application service layer to capture more business errors than
just empty DTO attributes, present the errors if needed or complete the save and go to the
next page.

This project also introduces a validation aspect and annotation that can be applied to
application service methods to perform bean validation via the @Valid annotation.
The aspect appends validation errors in the DTO (like @NotNull, etc.) to the business errors
object also passed into the business method.

Another benefit is better testing. The unit tests can easily call the same end-to-end
application service that a controller calls to test the whole use-case. Errors can be
collected and verified, including validation errors from the aspect above.

## Deeper Dive into each layer

### Entity

### Repository

### Service

### Application Service

### Web / ReST Controller

## Additional Support Classes

### Error Message Resolver

## Auto Configuration Support
