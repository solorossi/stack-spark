package org.solorossi.stackspark.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaDelete;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Expression;
import jakarta.persistence.criteria.Root;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.solorossi.stackspark.entity.BaseEntity;
import org.springframework.data.jpa.repository.support.JpaEntityInformation;

import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * This class tests the additional repository query methods based on an entity's externalId
 * without using a Spring context.  The Criteria API is stubbed, wiring the pieces together.
 */
@ExtendWith( MockitoExtension.class )
public class BaseJpaRepositoryImplTest {

    @Mock private EntityManager entityManager;
    @Mock private EntityManagerFactory entityManagerFactory;
    @Mock private JpaEntityInformation<ConcreteEntity, Long> entityInformation;
    @Mock private CriteriaBuilder criteriaBuilder;

    @Mock private CriteriaQuery<ConcreteEntity> entityCriteriaQuery;
    @Mock private Root<ConcreteEntity> root;
    @Mock private TypedQuery<ConcreteEntity> entityTypedQuery;

    @Mock private CriteriaQuery<Long> countCriteriaQuery;
    @Mock private TypedQuery<Long> countTypedQuery;
    @Mock private Expression<Long> countExpression;

    @Mock private CriteriaDelete<ConcreteEntity> criteriaDelete;
    @Mock private Query deleteQuery;

    private BaseJpaRepository<ConcreteEntity, Long> repository;

    @BeforeEach
    void setUp() {

        when( entityInformation.getJavaType() ).thenReturn( ConcreteEntity.class );
        when( entityManager.getEntityManagerFactory() ).thenReturn( entityManagerFactory );
        repository = new BaseJpaRepositoryImpl<>( entityInformation, entityManager );
    }

    @Test
    void findByExternalId_returnsEntityWhenFound() {

        ConcreteEntity expected = new ConcreteEntity();
        expected.setId( 1L );
        UUID targetExternalId = expected.getExternalId();
        assertThat( targetExternalId ).isNotNull();

        // First test that null is handled.
        Optional<ConcreteEntity> result;
        result = repository.findByExternalId( null );
        assertThat( result ).isEmpty();

        // Stub the Criteria API chain.
        when( entityManager.getCriteriaBuilder() ).thenReturn( criteriaBuilder );
        when( criteriaBuilder.createQuery( ConcreteEntity.class ) ).thenReturn( entityCriteriaQuery );
        when( entityCriteriaQuery.from( ConcreteEntity.class ) ).thenReturn( root );
        when( entityCriteriaQuery.select( root ) ).thenReturn( entityCriteriaQuery );
        when( entityManager.createQuery( entityCriteriaQuery ) ).thenReturn( entityTypedQuery );
        when( entityTypedQuery.getSingleResult() ).thenReturn( expected );

        // Execute the repository method.
        result = repository.findByExternalId( targetExternalId );

        assertThat( result ).contains( expected );
        verify( root ).get( "externalId" );
    }

    @Test
    void existsByExternalId_returnsTrueWhenCountIsGreaterThanZero() {

        UUID targetExternalId = UUID.randomUUID();

        // First test that null is handled.
        boolean exists = repository.existsByExternalId( null );
        assertThat( exists ).isFalse();

        // Stub the Criteria COUNT chain.
        when( entityManager.getCriteriaBuilder() ).thenReturn( criteriaBuilder );
        when( criteriaBuilder.createQuery( Long.class ) ).thenReturn( countCriteriaQuery );
        when( countCriteriaQuery.from( ConcreteEntity.class ) ).thenReturn( root );
        when( criteriaBuilder.count( root ) ).thenReturn( countExpression );
        when( countCriteriaQuery.select( countExpression ) ).thenReturn( countCriteriaQuery );
        when( entityManager.createQuery( countCriteriaQuery ) ).thenReturn( countTypedQuery );
        when( countTypedQuery.getSingleResult() ).thenReturn( 1L );

        // Execute the repository method.
        exists = repository.existsByExternalId( targetExternalId );

        assertThat( exists ).isTrue();
        verify( root ).get( "externalId" );
    }

    @Test
    void existsByExternalId_returnsFalseWhenCountIsZero() {

        UUID targetExternalId = UUID.randomUUID();

        // Stub the Criteria COUNT chain.
        when( entityManager.getCriteriaBuilder() ).thenReturn( criteriaBuilder );
        when( criteriaBuilder.createQuery( Long.class ) ).thenReturn( countCriteriaQuery );
        when( countCriteriaQuery.from( ConcreteEntity.class ) ).thenReturn( root );
        when( criteriaBuilder.count( root ) ).thenReturn( countExpression );
        when( countCriteriaQuery.select( countExpression ) ).thenReturn( countCriteriaQuery );
        when( entityManager.createQuery( countCriteriaQuery ) ).thenReturn( countTypedQuery );
        when( countTypedQuery.getSingleResult() ).thenReturn( 0L );

        // Execute the repository method.
        boolean exists = repository.existsByExternalId( targetExternalId );

        assertThat( exists ).isFalse();
    }

    @Test
    void deleteByExternalId_executesCriteriaDeleteAndReturnsCount() {

        UUID targetExternalId = UUID.randomUUID();

        // First test that null is handled.
        int deletedCount = repository.deleteByExternalId( null );
        assertThat( deletedCount ).isEqualTo( 0 );

        // Stub the CriteriaDelete chain..
        when( entityManager.getCriteriaBuilder() ).thenReturn( criteriaBuilder );
        when( criteriaBuilder.createCriteriaDelete( ConcreteEntity.class ) ).thenReturn( criteriaDelete );
        when( criteriaDelete.from( ConcreteEntity.class ) ).thenReturn( root );
        when( entityManager.createQuery( criteriaDelete ) ).thenReturn( deleteQuery );
        when( deleteQuery.executeUpdate() ).thenReturn( 1 );

        // Execute the repository method.
        deletedCount = repository.deleteByExternalId( targetExternalId );

        assertThat( deletedCount ).isEqualTo( 1 );
        verify( root ).get( "externalId" );
        verify( deleteQuery ).executeUpdate();
    }

    static class ConcreteEntity extends BaseEntity {

        private Long id;

        public Long getId() {

            return id;
        }

        public void setId( Long id ) {

            this.id = id;
        }
    }
}
