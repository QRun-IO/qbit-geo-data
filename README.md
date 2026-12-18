# QBit: Geo Data

**Local candidate** 0.3.0-RC.4 uses Java 21 and QQQ 4.3.0-RC.1 through `qbit-build-parent` 3.0.0-RC.1. The pinned Gitea workflow runs verification with publishing disabled.

[![Alpha](https://img.shields.io/badge/status-alpha-orange)]()
[![CircleCI](https://circleci.com/gh/QRun-IO/qbit-geo-data.svg?style=shield)](https://circleci.com/gh/QRun-IO/qbit-geo-data)

Geographic reference data QBit providing countries, states/provinces, and cities for QQQ applications.

## Quick Start

Install the parent and both modules from the repository root before using the local version. See [CHANGELOG.md](CHANGELOG.md).

Add the dependency to your `pom.xml`:

```xml
<dependency>
   <groupId>com.kingsrook.qbits</groupId>
   <artifactId>qbit-geo-data</artifactId>
   <version>0.3.0-RC.4</version>
</dependency>
```

Releases are published to the QRun-IO Gitea Maven registry, which requires
authentication for reads as well as writes. Add the repository and a matching
`<server>` entry (with your own Gitea username and token) in your private Maven
`settings.xml`:

```xml
<repository>
   <id>qrun-io</id>
   <url>https://git.kof22.com/api/packages/QRun-IO/maven</url>
   <releases><enabled>true</enabled></releases>
   <snapshots><enabled>false</enabled></snapshots>
</repository>
```

## What You Get

This QBit provides three entities with pre-populated reference data:

| Entity | Fields | Records |
|--------|--------|---------|
| **Country** | alpha2Code, alpha3Code, numericCode, name, officialName | 250 |
| **StateProvince** | countryId, code, name, subdivisionType | 5,296 |
| **City** | countryId, stateProvinceId, name, population, latitude, longitude | 32,000+ |

## Using this QBit

### Step 1: Register the QBit

In your application's metadata setup, register the QBit with a table prefix:

```java
import com.kingsrook.qbits.geodata.GeoDataQBitConfig;
import com.kingsrook.qbits.geodata.GeoDataQBitProducer;

new GeoDataQBitProducer()
   .withConfig(new GeoDataQBitConfig()
      .withBackendName("rdbms")
      .withTableNamePrefix("shipping"))
   .produce(qInstance, "shipping-geo");
```

This creates three tables in your database:
- `shipping_country`
- `shipping_stateProvince`
- `shipping_city`

### Step 2: Run the Sync Process

The QBit includes a sync process that populates tables from bundled JSON data. Run it once after creating your tables, or schedule it to pick up updates.

```java
import com.kingsrook.qqq.backend.core.actions.processes.RunProcessAction;
import com.kingsrook.qqq.backend.core.model.actions.processes.RunProcessInput;
import com.kingsrook.qbits.geodata.sync.GeoDataSyncProcessMetaDataProducer;
import com.kingsrook.qbits.geodata.sync.GeoDataSyncStep;

RunProcessInput input = new RunProcessInput();
input.setProcessName(GeoDataSyncProcessMetaDataProducer.NAME);
input.addValue(GeoDataSyncStep.FIELD_TABLE_NAME_PREFIX, "shipping");

new RunProcessAction().execute(input);
```

This syncs all three tables (countries, states, cities) in order.

### Step 3: Query the Data

Use standard QQQ actions with the **prefixed table names** and the entity classes:

```java
import com.kingsrook.qqq.backend.core.actions.tables.GetAction;
import com.kingsrook.qqq.backend.core.actions.tables.QueryAction;
import com.kingsrook.qqq.backend.core.model.actions.tables.get.GetInput;
import com.kingsrook.qqq.backend.core.model.actions.tables.query.QFilterCriteria;
import com.kingsrook.qqq.backend.core.model.actions.tables.query.QQueryFilter;
import com.kingsrook.qqq.backend.core.model.actions.tables.query.QueryInput;
import com.kingsrook.qbits.geodata.model.City;
import com.kingsrook.qbits.geodata.model.Country;
import com.kingsrook.qbits.geodata.model.StateProvince;

import static com.kingsrook.qqq.backend.core.model.actions.tables.query.QCriteriaOperator.*;

// Get a country by alpha-2 code
Country usa = new GetAction().executeForRecord(new GetInput("shipping_country")
   .withUniqueKey(Map.of("alpha2Code", "US")), Country.class);

// Query states for a country
List<StateProvince> states = new QueryAction().execute(new QueryInput("shipping_stateProvince")
   .withFilter(new QQueryFilter(new QFilterCriteria("countryId", EQUALS, usa.getId()))))
   .getRecordEntities(StateProvince.class);

// Query cities with population filter
List<City> cities = new QueryAction().execute(new QueryInput("shipping_city")
   .withFilter(new QQueryFilter()
      .withCriteria(new QFilterCriteria("stateProvinceId", EQUALS, state.getId()))
      .withCriteria(new QFilterCriteria("population", GREATER_THAN, 100000))))
   .getRecordEntities(City.class);
```

**Key concept:** The table name (e.g., `"shipping_country"`) includes your prefix. The entity class (`Country.class`) is always the same regardless of prefix.

### Step 4: Use in Dropdowns

Each entity is registered as a PossibleValueSource for use in form dropdowns:

```java
import com.kingsrook.qqq.backend.core.model.metadata.fields.QFieldMetaData;
import com.kingsrook.qqq.backend.core.model.metadata.fields.QFieldType;

new QFieldMetaData("countryId", QFieldType.INTEGER)
   .withPossibleValueSourceName("shipping_country")
```

## Multiple Instances

Need geo data for different contexts? Register the QBit multiple times with different prefixes:

```java
// For shipping addresses
new GeoDataQBitProducer()
   .withConfig(new GeoDataQBitConfig()
      .withBackendName("rdbms")
      .withTableNamePrefix("shipping"))
   .produce(qInstance, "shipping-geo");

// For billing addresses
new GeoDataQBitProducer()
   .withConfig(new GeoDataQBitConfig()
      .withBackendName("rdbms")
      .withTableNamePrefix("billing"))
   .produce(qInstance, "billing-geo");
```

This creates two independent sets of tables:
- `shipping_country`, `shipping_stateProvince`, `shipping_city`
- `billing_country`, `billing_stateProvince`, `billing_city`

Query each using its prefixed table name, same entity classes.

## Database Schema

Generate a Liquibase changelog for your database:

```java
import com.kingsrook.qbits.geodata.liquibase.GeoDataLiquibaseGenerator;

GeoDataQBitConfig config = new GeoDataQBitConfig()
   .withTableNamePrefix("shipping")
   .withEnableCountries(true)
   .withEnableStateProvinces(true)
   .withEnableCities(true);

GeoDataLiquibaseGenerator.generate(config, Path.of("db/changelog-geo-data.xml"));
```

The generator creates a changelog with your prefix substituted and only includes tables you've enabled.

## License

Both Maven child modules set `qbit.noticesDirectory` to their parent directory,
where this repository's `LICENSE` and `NOTICE` live. This supports the shared
notice packaging correction in `qbit-build-parent`; it takes effect after adopting
a parent version containing that correction. Existing public parent 2.0.0 is
unchanged. Verify each generated module archive against these root files when
integrating the new parent.

Apache-2.0 - See [LICENSE](LICENSE)

## Build, install and use the QQQ 4.3 candidate

Use Java 21. Make sure Maven can resolve QQQ 4.3.0-RC.1, qbit-build-parent 3.0.0-RC.1 and any required sibling QBits.
Run `mvn -B install` from the repository root to test and install the candidate locally.
Add `com.kingsrook.qbits:qbit-geo-data:0.3.0-RC.4` to a test application. The entry point is `com.kingsrook.qbits.geodata.GeoDataQBitProducer`.

The release target is the Product tier of KofTwentyTwo standards 1.2.1. Certification is pending.
See [contribution guidelines](CONTRIBUTING.md) and [security reporting and support](SECURITY.md).
