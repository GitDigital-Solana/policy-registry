policy-registry/src/main/kotlin/com/governance/policyregistry/PolicyController.kt

```kotlin
package com.governance.policyregistry

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.util.*

@RestController
@RequestMapping("/api/v1/policies")
class PolicyController(
    private val policyService: PolicyService,
    private val validationService: ValidationService
) {
    
    @GetMapping
    fun listPolicies(
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "20") size: Int,
        @RequestParam(required = false) status: PolicyStatus?,
        @RequestParam(required = false) targetType: String?
    ): ResponseEntity<PageResponse<Policy>> {
        val policies = policyService.findPolicies(page, size, status, targetType)
        return ResponseEntity.ok(policies)
    }
    
    @GetMapping("/{id}")
    fun getPolicy(@PathVariable id: UUID): ResponseEntity<Policy> {
        return policyService.findById(id)
            ?.let { ResponseEntity.ok(it) }
            ?: ResponseEntity.notFound().build()
    }
    
    @PostMapping
    fun createPolicy(@RequestBody request: CreatePolicyRequest): ResponseEntity<Policy> {
        val policy = policyService.createPolicy(request)
        return ResponseEntity.status(HttpStatus.CREATED).body(policy)
    }
    
    @PutMapping("/{id}")
    fun updatePolicy(
        @PathVariable id: UUID,
        @RequestBody request: UpdatePolicyRequest
    ): ResponseEntity<Policy> {
        return policyService.updatePolicy(id, request)
            ?.let { ResponseEntity.ok(it) }
            ?: ResponseEntity.notFound().build()
    }
    
    @DeleteMapping("/{id}")
    fun deletePolicy(@PathVariable id: UUID): ResponseEntity<Void> {
        policyService.deletePolicy(id)
        return ResponseEntity.noContent().build()
    }
    
    @PostMapping("/{id}/validate")
    fun validatePolicy(@PathVariable id: UUID): ResponseEntity<ValidationResult> {
        val result = validationService.validatePolicy(id)
        return ResponseEntity.ok(result)
    }
    
    @GetMapping("/{id}/versions")
    fun getPolicyVersions(@PathVariable id: UUID): ResponseEntity<List<PolicyVersion>> {
        val versions = policyService.getPolicyVersions(id)
        return ResponseEntity.ok(versions)
    }
    
    @GetMapping("/search")
    fun searchPolicies(
        @RequestParam query: String,
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "20") size: Int
    ): ResponseEntity<PageResponse<Policy>> {
        val results = policyService.searchPolicies(query, page, size)
        return ResponseEntity.ok(results)
    }
}

data class CreatePolicyRequest(
    val name: String,
    val description: String?,
    val targetType: String,
    val content: String,
    val tags: Set<String> = emptySet(),
    val schemaVersion: String = "1.0.0"
)

data class UpdatePolicyRequest(
    val content: String?,
    val status: PolicyStatus?,
    val tags: Set<String>?,
    val changeDescription: String?
)

data class ValidationResult(
    val isValid: Boolean,
    val errors: List<ValidationError> = emptyList(),
    val warnings: List<ValidationWarning> = emptyList()
)

data class ValidationError(
    val field: String,
    val message: String,
    val code: String
)

data class ValidationWarning(
    val field: String,
    val message: String,
    val code: String
)

data class PageResponse<T>(
    val content: List<T>,
    val page: Int,
    val size: Int,
    val totalElements: Long,
    val totalPages: Int
)
