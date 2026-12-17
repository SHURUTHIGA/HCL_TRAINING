package com.society.common;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import java.time.LocalDateTime;

// CONCEPT: Shared persistence base - centralizes generated identity and audit timestamps for entities.
@MappedSuperclass
public abstract class BaseEntity {

	// CONCEPT: Entity identity - provides a database-generated primary key to subclasses.
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	// CONCEPT: Creation timestamp - records when the entity first enters persistence.
	@Column(nullable = false, updatable = false)
	private LocalDateTime createdAt;

	// CONCEPT: Update timestamp - records the most recent persistence change.
	@Column(nullable = false)
	private LocalDateTime updatedAt;

	// CONCEPT: Persistence insert lifecycle - initializes both audit timestamps before insertion.
	@PrePersist
	protected void onCreate() {
		LocalDateTime now = LocalDateTime.now();
		createdAt = now;
		updatedAt = now;
	}

	// CONCEPT: Persistence update lifecycle - refreshes the audit timestamp before updates.
	@PreUpdate
	protected void onUpdate() {
		updatedAt = LocalDateTime.now();
	}

	// CONCEPT: Identity accessor - exposes the generated primary key.
	public Long getId() {
		return id;
	}

	// CONCEPT: Identity mutator - supports persistence and controlled entity construction.
	public void setId(Long id) {
		this.id = id;
	}

	// CONCEPT: Creation timestamp accessor - exposes the entity creation time.
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	// CONCEPT: Creation timestamp mutator - supports persistence and controlled entity construction.
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	// CONCEPT: Update timestamp accessor - exposes the latest entity update time.
	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	// CONCEPT: Update timestamp mutator - supports persistence and controlled entity construction.
	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
}
