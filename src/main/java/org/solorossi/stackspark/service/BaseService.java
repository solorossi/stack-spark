package org.solorossi.stackspark.service;

import org.solorossi.stackspark.entity.BaseEntity;
import org.solorossi.stackspark.repository.BaseJpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * This class is an abstract base service class using Java generics that provides standard transactional
 * CRUD operations plus lookup based on an external UUID (from the BaseEntity).
 * Subclasses should extend this class with concrete {@code @Service} implementations.
 * The class is parameterized by the entity type ( T ), the primary ID type ( ID ), and the default
 * repository type ( R ).
 * <p>
 * If a service needs to coordinate multiple aggregates or look up related data, inject the primary
 * repository (passed to {@code super(...)} alongside any secondary repositories as {@code private final} fields.
 * <p>
 * Using {@code protected final R repository} gives subclasses direct access to their primary repository
 * by name without needing to cast or call a getter.
 */
@Transactional( readOnly = true )
public abstract class BaseService<T extends BaseEntity, ID, R extends BaseJpaRepository<T, ID>> {

    protected final R repository;

    protected BaseService( R repository ) {

        this.repository = repository;
    }

    public List<T> findAll() {

        return repository.findAll();
    }

    public Optional<T> findById( ID id ) {

        return repository.findById( id );
    }

    @Transactional
    public T save( T entity ) {

        return repository.save( entity );
    }

    @Transactional
    public void deleteById( ID id ) {

        repository.deleteById( id );
    }

    public Optional<T> findByExternalId( UUID externalId ) {

        return repository.findByExternalId( externalId );
    }

    public boolean existsByExternalId( UUID externalId ) {

        return repository.existsByExternalId( externalId );
    }

    @Transactional
    public int deleteByExternalId( UUID externalId ) {

        return repository.deleteByExternalId( externalId );
    }
}
