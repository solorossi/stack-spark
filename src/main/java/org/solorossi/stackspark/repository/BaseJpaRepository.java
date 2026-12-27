package org.solorossi.stackspark.repository;

import org.solorossi.stackspark.entity.BaseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.Optional;
import java.util.UUID;

/**
 * This interface defines a reusable base repository in Spring Data JPA that finds entities by a secondary
 * external UUID business key.  Since all entities share this external ID, it only needs to be defined
 * once rather that in every subclassing repository.
 * The interface is parameterized by the entity type ( T ) and the primary ID type ( ID )
 * <p>
 * For most entities, extend BaseJpaRepository and declare any needed JPA-derived query methods.
 * No custom implementation is needed. Spring Data JPA will generate a concrete implementation at runtime
 * using dynamic proxies.
 * <p>
 * If a particular entity requires complex custom logic over and above normal CRUD,
 * define a fragment interface and impl. Spring Data will stitch them together.
 * See <a href="https://docs.spring.io/spring-data/jpa/reference/repositories/custom-implementations.html">Custom Repository Implementations</a>
 */
@NoRepositoryBean
public interface BaseJpaRepository<T extends BaseEntity, ID> extends JpaRepository<T, ID> {

    Optional<T> findByExternalId( UUID externalId );

    boolean existsByExternalId( UUID externalId );

    void deleteByExternalId( UUID externalId );
}
