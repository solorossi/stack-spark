package org.solorossi.stackspark.entity;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Version;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

/**
 * This class is the top of the tree of all entity model objects.
 * Subclasses must define their own id column, using a sequence per database table.
 * The Identifiable interface forces this.
 * It includes a version field for optimistic locking,
 * creation and update fields for simple history auditing,
 * and a UUID field for comparing objects, so subclasses do not have to implement
 * equals() and hashCode().
 * <p>
 * The SQL for creating new tables should include these common fields, for example:
 * <pre>
 * create table MY_TABLE {
 *   ID bigserial primary key,
 *   VERSION bigint not null default 0,
 *   EXTERNAL_ID uuid not null unique,
 *   CREATED_AT timestamptz not null default current_timestamp,
 *   UPDATED_AT timestamptz not null default current_timestamp,
 *   ...
 *   additional columns
 * }
 * </pre>
 */
@MappedSuperclass
public abstract class BaseEntity implements Serializable, Identifiable {

    @Version
    @Column( name = "VERSION", nullable = false )
    private Long version = 0L;

    @Column( name = "EXTERNAL_ID", nullable = false, updatable = false, unique = true )
    private UUID externalId = UUID.randomUUID();

    @Column( name = "CREATED_AT", nullable = false, updatable = false )
    private Instant createdAt;

    @Column( name = "UPDATED_AT", nullable = false )
    private Instant updatedAt;

    @PrePersist
    protected void onCreate() {

        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    protected void onUpdate() {

        this.updatedAt = Instant.now();
    }

    // Getters only for these fields.

    public Long getVersion() {

        return version;
    }

    public UUID getExternalId() {

        return externalId;
    }

    public Instant getCreatedAt() {

        return createdAt;
    }

    public Instant getUpdatedAt() {

        return updatedAt;
    }

    @Override
    public boolean equals( Object o ) {

        if ( this == o ) return true;
        if ( !( o instanceof BaseEntity that ) ) return false;
        return Objects.equals( externalId, that.externalId );
    }

    @Override
    public int hashCode() {

        return Objects.hashCode( externalId );
    }
}
