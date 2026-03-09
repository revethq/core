## ADDED Requirements

### Requirement: Urn Data Class
The system SHALL provide a `Urn` data class representing a Uniform Resource Name with components: `namespace`, `service`, `tenant`, `resourceType`, and `resourceId`. Format: `urn:{namespace}:{service}:{tenant}:{resourceType}/{resourceId}`.

#### Scenario: Parse a valid URN with tenant
- **WHEN** `Urn.parse("urn:revet:iam:acme-corp:user/alice")` is called
- **THEN** a Urn is returned with namespace `"revet"`, service `"iam"`, tenant `"acme-corp"`, resourceType `"user"`, resourceId `"alice"`

#### Scenario: Parse a valid URN without tenant
- **WHEN** `Urn.parse("urn:revet:iam::user/alice")` is called
- **THEN** a Urn is returned with an empty string tenant

#### Scenario: Parse a URN with hierarchical resource ID
- **WHEN** `Urn.parse("urn:revet:storage:acme-corp:bucket/reports/2024/q1")` is called
- **THEN** a Urn is returned with resourceId `"reports/2024/q1"`

#### Scenario: Reject invalid URN format
- **WHEN** `Urn.parse("invalid-string")` is called
- **THEN** null is returned

#### Scenario: Parse or throw on invalid URN
- **WHEN** `Urn.parseOrThrow("invalid-string")` is called
- **THEN** an IllegalArgumentException is thrown

#### Scenario: toString produces valid URN string
- **WHEN** `toString()` is called on a Urn
- **THEN** the string `"urn:{namespace}:{service}:{tenant}:{resourceType}/{resourceId}"` is returned

### Requirement: Urn Wildcard Matching
The system SHALL support wildcard pattern matching on Urn instances. `*` matches a single path segment, `**` matches zero or more segments. Wildcards are supported in all components.

#### Scenario: Single-segment wildcard matches one segment
- **WHEN** `urn:revet:iam:acme-corp:user/alice` is matched against pattern `urn:revet:iam:acme-corp:user/*`
- **THEN** the match succeeds

#### Scenario: Single-segment wildcard does not match nested paths
- **WHEN** `urn:revet:storage:acme-corp:bucket/reports/2024` is matched against pattern `urn:revet:storage:acme-corp:bucket/*`
- **THEN** the match fails

#### Scenario: Multi-segment wildcard matches nested paths
- **WHEN** `urn:revet:storage:acme-corp:bucket/reports/2024/q1` is matched against pattern `urn:revet:storage:acme-corp:bucket/**`
- **THEN** the match succeeds

#### Scenario: Wildcard in component fields
- **WHEN** `urn:revet:iam:acme-corp:user/alice` is matched against pattern `urn:revet:iam:*:user/alice`
- **THEN** the match succeeds (wildcard in tenant)
