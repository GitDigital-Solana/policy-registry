# policy-registry

policy-registry/README.md

```markdown
# Policy Registry

Central registry for storing, versioning, and managing governance policies.

## Features
- Policy CRUD operations
- Version control with semantic versioning
- Policy validation against schemas
- Search and filtering
- Audit logging

## API Endpoints

```

GET    /api/v1/policies          # List policies
POST   /api/v1/policies          # Create policy
GET    /api/v1/policies/{id}     # Get policy
PUT    /api/v1/policies/{id}     # Update policy
DELETE /api/v1/policies/{id}     # Delete policy
POST   /api/v1/policies/{id}/validate  # Validate policy

```

## Database Schema

```sql
CREATE TABLE policies (
    id UUID PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    content JSONB NOT NULL,
    version VARCHAR(50) NOT NULL,
    status VARCHAR(50) NOT NULL,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);
```

# policy-registry
For are Governance and Compliance Teams Core Repository Policy Registey 
