package org.solorossi.stackspark.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaDelete;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.solorossi.stackspark.entity.BaseEntity;
import org.springframework.data.jpa.repository.support.JpaEntityInformation;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

/**
 * This class extends SimpleJpaRepository to inherit all standard Spring Data JPA methods while additionally
 * implementing the custom UUID external key methods using the Criteria API.
 */
@Transactional( readOnly = true )
public class BaseJpaRepositoryImpl<T extends BaseEntity, ID> extends SimpleJpaRepository<T, ID>
        implements BaseJpaRepository<T, ID> {

    private final EntityManager entityManager;

    public BaseJpaRepositoryImpl( JpaEntityInformation<T, ?> entityInformation,
                                  EntityManager entityManager ) {

        super( entityInformation, entityManager );
        this.entityManager = entityManager;
    }

    @Override
    public Optional<T> findByExternalId( UUID externalId ) {

        if ( externalId == null ) {
            return Optional.empty();
        }

        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<T> query = cb.createQuery( getDomainClass() );
        Root<T> root = query.from( getDomainClass() );
        query.select( root ).where( cb.equal( root.get( "externalId" ), externalId ) );

        try {
            return Optional.of( entityManager.createQuery( query ).getSingleResult() );
        }
        catch ( NoResultException e ) {
            return Optional.empty();
        }
    }

    @Override
    public boolean existsByExternalId( UUID externalId ) {

        if ( externalId == null ) {
            return false;
        }

        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Long> query = cb.createQuery( Long.class );
        Root<T> root = query.from( getDomainClass() );
        query.select( cb.count( root ) ).where( cb.equal( root.get( "externalId" ), externalId ) );

        Long count = entityManager.createQuery( query ).getSingleResult();
        return count != null && count > 0;
    }

    @Override
    @Transactional
    public int deleteByExternalId( UUID externalId ) {

        if ( externalId == null ) {
            return 0;
        }

        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaDelete<T> delete = cb.createCriteriaDelete( getDomainClass() );
        Root<T> root = delete.from( getDomainClass() );
        delete.where( cb.equal( root.get( "externalId" ), externalId ) );

        return entityManager.createQuery( delete ).executeUpdate();
    }
}
