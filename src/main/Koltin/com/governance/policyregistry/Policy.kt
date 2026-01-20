policy-registry/src/main/kotlin/com/governance/policyregistry/Policy.kt

```kotlin
package com.governance.policyregistry

import jakarta.persistence.*
import java.time.LocalDateTime
import java.util.*

@Entity
@Table(name = "policies")
data class Policy(
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    val id: UUID? = null,
    
    @Column(nullable = false)
    val name: String,
    
    @Column(nullable = false)
    val version: String,
    
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    val status: PolicyStatus = PolicyStatus.DRAFT,
    
    @Column(columnDefinition = "TEXT")
    val description: String? = null,
    
    @Column(nullable = false)
    val targetType: String,
    
    @Column(columnDefinition = "TEXT", nullable = false)
    val content: String,
    
    @Column(nullable = false)
    val schemaVersion: String = "1.0.0",
    
    @ElementCollection
    @CollectionTable(name = "policy_tags", joinColumns = [JoinColumn(name = "policy_id")])
    @Column(name = "tag")
    val tags: Set<String> = emptySet(),
    
    @Column(nullable = false)
    val createdBy: String,
    
    @Column(nullable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),
    
    @Column(nullable = false)
    var updatedAt: LocalDateTime = LocalDateTime.now(),
    
    @Column
    var validatedAt: LocalDateTime? = null,
    
    @Column
    var validationErrors: String? = null
)

enum class PolicyStatus {
    DRAFT, ACTIVE, DEPRECATED, ARCHIVED
}

@Entity
@Table(name = "policy_versions")
data class PolicyVersion(
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    val id: UUID? = null,
    
    @Column(nullable = false)
    val policyId: UUID,
    
    @Column(nullable = false)
    val version: String,
    
    @Column(columnDefinition = "TEXT", nullable = false)
    val content: String,
    
    @Column(nullable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),
    
    @Column(nullable = false)
    val createdBy: String,
    
    @Column
    val changeDescription: String? = null
)

@Entity
@Table(name = "policy_audit_logs")
data class PolicyAuditLog(
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    val id: UUID? = null,
    
    @Column(nullable = false)
    val policyId: UUID,
    
    @Column(nullable = false)
    val action: AuditAction,
    
    @Column(nullable = false)
    val performedBy: String,
    
    @Column(nullable = false)
    val performedAt: LocalDateTime = LocalDateTime.now(),
    
    @Column(columnDefinition = "TEXT")
    val details: String? = null,
    
    @Column
    val previousVersion: String? = null,
    
    @Column
    val newVersion: String? = null
)

enum class AuditAction {
    CREATE, UPDATE, DELETE, VALIDATE, ACTIVATE, DEACTIVATE
}
