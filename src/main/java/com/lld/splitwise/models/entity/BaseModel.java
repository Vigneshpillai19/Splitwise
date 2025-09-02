package com.lld.splitwise.models.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@MappedSuperclass
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class BaseModel {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column
    private UUID id;
    @CreationTimestamp
    @Column(name = "created_on")
    private Instant createdOn;
    @UpdateTimestamp
    @Column(name = "updated_on")
    private Instant updatedOn;
}
