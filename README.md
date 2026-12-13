# EVChargeEnties

Standalone Java 17 Maven library for all 39 entities in the EV Charging Platform
Hub Service data dictionary, v1.0 (25-Nov-2026). Package: `org.code.evcharge`.
The project name intentionally retains the requested spelling.

## Build and consume

```powershell
mvn -B clean verify
mvn -B install
```

On the current machine Maven is available at
`D:\apache-maven-4.0.0-alpha-4\bin\mvn.cmd`; invoke it with PowerShell's `&`
operator if `mvn` is not on PATH.

Output: `target\EVChargeEnties-1.0.0.jar`. This is a normal library JAR, not a
Spring Boot executable. No application, controllers, repositories, connection
pools, tenant routing, Kafka producer or schema migration is included.

Each consuming module adds:

```xml
<dependency>
    <groupId>org.code.evcharge</groupId>
    <artifactId>EVChargeEnties</artifactId>
    <version>1.0.0</version>
</dependency>
```

Register `org.code.evcharge.entites.hub` with the service's entity scanning or register
the classes returned by `EvChargeModel.entities()` with its persistence unit.
Consumers using earlier package names must update their entity imports; shared base
classes are in `org.code.evcharge.entites`.
Use compatible Jakarta Persistence 3.2 / Hibernate 7.4 dependencies; this library
is not compatible with `javax.persistence` or the MySQL-specific CODE base classes.

### Required CODE documentation JARs

The two system-scoped dependencies requested by the client are in the POM:

- `code:CODE-APIDocFramework:1.0.0`
- `code:CODE-APIDoc:1.0.0`

Their default directory is `D:\Sprints\4.23\lib`; override using
`-Dcode.apidoc.lib.path=D:\another\lib`.
System dependencies are **not transitively provisioned** and are not embedded in
the output JAR. Every consuming service must explicitly provide the same two
dependencies/runtime JARs. Production services using CODE-APIDoc must also provide
that framework's Spring/web/template dependencies, as NUCLEUS does.
Prefer publishing the approved CODE artifacts to an internal Maven repository
later; system scope is retained here only because it was explicitly requested.

## Entity model documentation

Entities and fields use `code.document.annotation.Doc`, matching NUCLEUS.
Register the shared entities/enums with a service's existing document resource
**before its single CODE DocumentBuilder.build call**:

```java
CodeModelDocumentation.configure(documentResource);
DocumentBuilder.getInstance().build(documentResource);
```

`configure` preserves existing service entity packages and enum registrations and
does not duplicate entries. CODE's builder requires an initialized Spring context;
the library does not launch one or modify the builder singleton.

Tests generate `target\model-dictionary.json` from the same `@Doc` and JPA
annotations, including inherited audit fields, flattened composite keys, column
types, nullability and enum values. This is a standalone offline dictionary, not a
replacement for CODE's HTML/PDF API renderer. It contains metadata, never entity
instances or credential values. To regenerate outside tests, run
`org.code.evcharge.model.ModelDictionary` with one output-file argument on a
classpath containing the library and its dependencies.

## Persistence contract

- PostgreSQL, PostGIS and TimescaleDB are supplied by consuming services.
- Tables have **no `tenant_id` and no hard-coded schema**. Services select an
  approved `t_<org>_charger` schema from validated tenant context. Fail closed for
  missing/invalid tenant context; never trust an arbitrary header or schema name.
  Database connections, search paths and pooled context must be isolated/reset
  by the service. This library cannot enforce tenant authorization.
- Same-schema relationships are lazy, with no cascade operations. Logical
  cross-service/master references are scalar IDs, without database FKs.
  Denormalized session/hardware relationships must be checked for consistent
  hierarchy by the service.
- UUID v7 primary keys are generated in `@PrePersist`; supplied IDs must also be
  RFC UUID v7. Randomness comes from `SecureRandom`, with no global tenant state.
  IDs are time-ordered but not guaranteed monotonic within a millisecond or
  through a clock rollback.
- `Instant` timestamps map to UTC/timestamptz. Creation callbacks populate
  `created_at`, with a DB `now()` default for externally inserted rows.
  Updates set `updated_at`; services supply actor IDs. JPA manages `row_version`.
  Bulk SQL bypasses these callbacks and optimistic-lock checks.
- Master entities carry `deleted_at` and default Hibernate read restrictions.
  To soft-delete, update that timestamp in a managed transaction.
  `EntityManager.remove` is **not** converted to a soft delete. Native SQL is
  not filtered. Append-only history is marked immutable where applicable;
  database privileges/retention policies must enforce deletion restrictions.
- Money/energy use `BigDecimal`, Wh meter registers use `Long`.
  JSON uses `JsonNode`/jsonb, restriction days use `Short[]`/smallint[],
  IPs use `InetAddress`/inet, and geo points use JTS `Point`/PostGIS geography.
  Set point SRID to 4326; longitude is X, latitude is Y. The service must keep
  `geo_point` consistent with latitude/longitude.
- `HubFacilityId` and `SessionMeterValueId` implement composite keys.
  Meter sample timestamps must be normalized to PostgreSQL timestamp precision
  before using them as key values (Java nanoseconds exceed microsecond precision).
- Network enum Java names map explicitly to database values `2G`, `4G`, `5G`,
  `NB_IOT`, `LTE_M`; other enums persist their exact dictionary names.
- `hub.parking_type_id` stores a nullable `ParkingType` code, not an external
  master UUID. Existing databases and consumers require a coordinated migration
  that maps their UUIDs to the corresponding codes before this version is used.
  The enum is available to consumers for dropdowns; this library has no UI.
- The library owns no external calls, pools, executors or queues. Expected load,
  p95/p99 latency, dependency timeouts, duplicate/out-of-order event handling,
  backpressure, audit logs and monitoring are consuming-service responsibilities.
  A dependency failure must propagate to that service, not report a successful
  business operation.

## Dictionary decisions still required

The approved scope excludes SQL migrations. **Do not use automatic schema updates
as a production onboarding/migration mechanism.**

1. `qr_code.target_type` allows `EVSE`, but the dictionary has no `evse_id`.
   The entity deliberately preserves the original fields; EVSE-target QR
   creation must wait for a clarified target reference.
2. Monthly partitioning of `charging_session` on nullable `started_at` conflicts
   with UUID-only primary/unique keys and sessions not yet started. PostgreSQL
   partitioned unique constraints must contain the partition key. Session/status
   partition design, associated FKs and not-yet-started rows need a migration
   design before deployment. No partitioning is implemented here.
3. TimescaleDB hypertable creation, compression/retention, PostGIS extension/GiST
   index, charger/status partitioning and the one-current-SIM partial unique
   index require externally owned migrations. A plain JPA unique constraint
   cannot represent `WHERE is_current = true`; it was not approximated.
4. Counts, tariff/coupon scope matching, tariff version-code uniqueness,
   operating-hour overlap and business transitions require service validation.
   OCPP security profiles, contact fields and tokens must not appear in API
   responses/logs without explicitly approved projections. Do not serialize
   persistent entity graphs directly.

## Dependencies and release checks

| Dependency | Version | Reason | License |
| --- | --- | --- | --- |
| Jakarta Persistence API | 3.2.0 | JPA contracts | EPL-2.0 / GPL-2.0 with Classpath Exception |
| Hibernate core/spatial | 7.4.1.Final | PostgreSQL JSON/array/inet/geography mappings | LGPL-2.1-or-later |
| Jackson databind | 2.21.8 | Exact JSON tree storage and offline dictionary | Apache-2.0 |
| Lombok | 1.18.46 | Build-time accessors without graph `toString`/equality | MIT |
| JUnit Jupiter | 5.12.2 | Tests only | EPL-2.0 |
| CODE documentation artifacts | 1.0.0 | Requested existing annotation/renderer integration | Internal license: verify with owner |

Known-CVE and maintenance status of the exact dependency set, including
transitives and internal JARs, has **not been independently verified**. Complete
an approved local SCA/license check before release; do not interpret build success
as a security assessment. JTS is provided transitively by Hibernate Spatial.

Tests cover all 39 table/field counts, composite keys, Hibernate PostgreSQL/spatial
metadata and SessionFactory bootstrap without a database, UUID v7 concurrency,
audit callbacks, model dictionary output and CODE registration. They do not
prove PostgreSQL/PostGIS/TimescaleDB persistence round trips, schema isolation,
concurrent DB version conflicts, service authorization, OCPP flows or CODE's
Spring HTML/PDF rendering.

### Validation evidence

Executed in the current environment:

```powershell
& 'D:\apache-maven-4.0.0-alpha-4\bin\mvn.cmd' -B -f 'D:\Deepak\root\4.x\projects\nucleus\branches\R.4.5.1\EVChargeEnties\pom.xml' verify
```

Result: `BUILD SUCCESS`; 7 tests, 0 failures, 0 errors, 0 skipped.
The output JAR contains all 39 entity classes. Maven reports the expected
system-scope deprecation warnings for the two requested CODE dependencies.
NUCLEUS SVN status remains unchanged, including its pre-existing conflicts.

Rollback is a consuming-service deployment of its previous compatible library
version. No production resources or existing NUCLEUS files are changed.
