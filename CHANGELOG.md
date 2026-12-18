# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Fixed
- **The 0.3 line carries the 0.2 fixes.** `0.3.0-RC.1` was cut from a branch that did not have them: on QQQ 4.1 its producer
  returned without adding a table (`instance.getTable("<prefix>_country")` was null), exactly as 0.1.0 did, and its sync wrote
  countries only. Everything listed under 0.2.0 below (the entities ask for their tables, the sync resolves country and state
  keys and fails on a rejected row) is now on this line too. An application on `0.2.0-RC.2` changes nothing but the version.
  `0.3.0-RC.1` should not be used.

### Changed
- Build 0.3.0-RC.4 locally with QQQ 4.3.0-RC.1 and `qbit-build-parent` 3.0.0-RC.1. Keep Gitea publishing disabled.
- Use the parent build configuration across both modules. Keep command help on standard output and send acquisition progress to the logger.
- `GeoDataQBitProducer.VERSION` is `0.3.0`.
- Built against `qqq-bom-pom` 4.1.0-RC.26 with `qbit-build-parent` 2.2.1 (as 0.3.0-RC.1 was); the 0.2 line was built against
  4.1.0-RC.21.

## [0.2.0] - 2026-11-06

Published as `com.kingsrook.qbits:qbit-geo-data:0.2.0` on the QRun-IO Gitea Maven
registry. Requires Java 21 and QQQ 4.1 (built against `qqq-bom-pom` 4.1.0-RC.21).
This is the first release that works on QQQ 4.1; 0.1.0 was built against QQQ 0.35.0.

### Changed
- Build against the published QQQ 4.1 core (`qqq-bom-pom` 4.1.0-RC.21) instead of 0.35.0.
- `GeoDataQBitProducer.VERSION` is `0.2.0`.
- Import the project's `junit-bom` 5.10.0 ahead of the QQQ BOM so every JUnit artifact
  converges on 5.10.0 and Surefire discovers the tests.
- CI runs on Gitea through the shared `KofTwentyTwo/ci-workflows` Maven workflow
  (`main` verifies; a `vX.Y.Z` tag publishes to the Gitea registry).

### Fixed
- `Country`, `StateProvince` and `City` ask for their tables (`produceTableMetaData`)
  and expose the setters `QRecordEntity` needs to discover fields, so the producer
  creates `<prefix>_country`, `<prefix>_stateProvince` and `<prefix>_city` on core 4.1
  instead of zero tables. The producer tolerates a table without fields.
- `GeoDataSyncStep` resolves the bundled `countryAlpha2` / `stateCode` source codes to
  the persisted `countryId` / `stateProvinceId` before matching, so states and cities
  are persisted (0.1.0 reported success after writing 250 countries and zero states or
  cities because those source columns do not exist in the schema).
- Cities match on `stateProvinceId`, `name`, `latitude` and `longitude` at the schema's
  seven-decimal precision; city names are not unique within a subdivision.
- Numeric comparisons use `BigDecimal` value equality, so a second run reports zero
  inserts, updates or deactivations.
- An inactive existing row whose source entry returns is reactivated.
- Insert and update results are checked; a row rejected by the backend fails the sync
  with a `QException` instead of reporting success.

## [0.1.0] - 2025-12-28

### Added
- Multi-module structure (qbit-geo-data-core + tools)
- Country, StateProvince, City entities with sync process
- Data acquisition tools for dr5hn repository
- Gzip decompression for cities data
- Population and country filtering options
- Liquibase changelog generator with prefix substitution
- Unit tests for config, producer, generator, and sync components
- CircleCI CI/CD pipeline configuration

### Changed
- Upgraded to QQQ 0.35.0 with Java 21 support
- Re-pinned to qbit-build-parent 2.0.0 (QQQ 4.0.0); opt-in `qqq-snapshot` Maven profile builds against QQQ 4.1.0-SNAPSHOT

### Fixed
- Published module poms name their parent by its real version instead of `${revision}` (flatten-maven-plugin)

## [0.1.0-alpha] - 2024-12-28

### Added
- Initial project structure
- Geographic data entities
- Data sync process
