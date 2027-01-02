package org.solorossi.stackspark.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.solorossi.stackspark.entity.BaseEntity;
import org.solorossi.stackspark.repository.BaseJpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * This class tests that the base service functionality calls the repository layer.
 */
public class BaseServiceTest {

    private ConcreteRepository repository;
    private ConcreteService service;

    @BeforeEach
    void setUp() {

        repository = Mockito.mock( ConcreteRepository.class );
        service = new ConcreteService( repository );
    }

    @Test
    void findAll_returnsAllEntities() {

        when( repository.findAll() ).thenReturn( List.of( new ConcreteEntity() ) );

        assertEquals( 1, service.findAll().size() );
    }

    @Test
    void findById_returnsEntityWhenFound() {

        ConcreteEntity entity = new ConcreteEntity();
        entity.setId( 1L );
        when( repository.findById( 1L ) ).thenReturn( Optional.of( entity ) );

        Optional<ConcreteEntity> result = service.findById( 1L );
        assertTrue( result.isPresent() );
        assertEquals( 1L, result.get().getId() );
        assertNotNull( result.get().getExternalId() );
    }

    @Test
    void save_persistsAndReturnsEntity() {

        ConcreteEntity entity = new ConcreteEntity();
        when( repository.save( entity ) ).thenReturn( entity );

        assertNotNull( service.save( entity ) );
    }

    @Test
    void deleteById_deletesEntity() {

        service.deleteById( 1L );

        verify( repository ).deleteById( 1L );
    }

    @Test
    void findByExternalId_returnsEntityWhenFound() {

        ConcreteEntity expected = new ConcreteEntity();
        expected.setId( 1L );
        UUID targetExternalId = expected.getExternalId();
        when( repository.findByExternalId( targetExternalId ) ).thenReturn( Optional.of( expected ) );

        Optional<ConcreteEntity> result = service.findByExternalId( targetExternalId );
        assertTrue( result.isPresent() );
        assertEquals( targetExternalId, result.get().getExternalId() );
    }

    @Test
    void existsByExternalId_returnsCorrectValue() {

        UUID validExternalId = UUID.randomUUID();
        UUID invalidExternalId = UUID.randomUUID();
        when( repository.existsByExternalId( validExternalId ) ).thenReturn( true );

        assertThat( service.existsByExternalId( validExternalId ) ).isTrue();
        assertThat( service.existsByExternalId( invalidExternalId ) ).isFalse();
    }

    @Test
    void deleteByExternalId_deletesEntity() {

        UUID targetExternalId = UUID.randomUUID();
        when( repository.deleteByExternalId( targetExternalId ) ).thenReturn( 1 );

        int deletedCount = service.deleteByExternalId( targetExternalId );

        assertThat( deletedCount ).isEqualTo( 1 );
        verify( repository ).deleteByExternalId( targetExternalId );
    }

    static class ConcreteEntity extends BaseEntity {

        private Long id;

        @Override
        public Long getId() {

            return id;
        }

        public void setId( Long id ) {

            this.id = id;
        }
    }

    interface ConcreteRepository extends BaseJpaRepository<ConcreteEntity, Long> {

    }

    static class ConcreteService extends BaseService<ConcreteEntity, Long, ConcreteRepository> {

        ConcreteService( ConcreteRepository repo ) {

            super( repo );
        }
    }
}
