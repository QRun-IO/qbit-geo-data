# Liquibase Generation

Data QBits ship a template changelog that host apps use to generate final changelogs with their configured prefix.

## Template Structure

The template uses `${prefix}` tokens and section markers:

```xml
<!-- SECTION: country -->
<changeSet id="${prefix}-create-country-v1" author="geo-data-qbit">
   <createTable tableName="${prefix}_country">
      <column name="id" type="INT" autoIncrement="true">
         <constraints primaryKey="true"/>
      </column>
      <column name="alpha2_code" type="VARCHAR(2)">
         <constraints nullable="false"/>
      </column>
      ...
   </createTable>
</changeSet>
<!-- END SECTION: country -->
```

## Generator Usage

```java
GeoDataLiquibaseGenerator.generate(
   new GeoDataQBitConfig()
      .withTableNamePrefix("shipping")
      .withEnableCity(true),
   Path.of("src/main/resources/db/generated/shipping-geo-changelog.xml"));
```

## Generated Output

With prefix "shipping":

```xml
<changeSet id="shipping-create-country-v1" author="geo-data-qbit">
   <createTable tableName="shipping_country">
      ...
   </createTable>
</changeSet>
```

## Host App Integration

```xml
<!-- Host app's master-changelog.xml -->
<databaseChangeLog>
   <include file="db/app-changelog.xml"/>
   <include file="db/generated/shipping-geo-changelog.xml"/>
   <include file="db/generated/billing-geo-changelog.xml"/>
</databaseChangeLog>
```

## Section Removal

Disabled tables are removed by their section markers. With `enableCity=false`, the `<!-- SECTION: city -->` block is excluded from output.

## Changeset ID Convention

```
${prefix}-create-{table}-v{version}
```

Examples: `shipping-create-country-v1`, `billing-create-state-province-v1`
