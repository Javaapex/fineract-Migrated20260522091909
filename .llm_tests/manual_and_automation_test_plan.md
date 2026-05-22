**Test Plan for Migrated Java Project**
=====================================

### Unit Test Inventory

| Class/Function | Description | Assertions |
| --- | --- | --- |
| `AcmeExternalEventSourceProviderConfig#acmeEventSourceProvider()` | Returns an instance of `ExternalEventSourceProvider` | `instance != null`, `instance instanceof SimpleExternalEventSourceProvider` |
| `AcmeLoanExternalEvent` | Represents a loan business event | `getType() == "AcmeLoanExternalEvent"` |
| `AcmeEventAutoConfiguration` | Auto-configuration for event starter | `@ComponentScan` annotation is present |

### Automated Test Plan

#### Integration/API Checks

| Test Case | Description |
| --- | --- |
| `ExternalEventSourceProviderIntegrationTest` | Verifies the `ExternalEventSourceProvider` instance is created correctly |
| `AcmeLoanExternalEventIntegrationTest` | Verifies the `AcmeLoanExternalEvent` instance is created correctly |

#### Regression Suite

| Test Case | Description |
| --- | --- |
| `ExternalEventSourceProviderRegressionTest` | Verifies the `ExternalEventSourceProvider` instance is not affected by changes in dependencies |
| `AcmeLoanExternalEventRegressionTest` | Verifies the `AcmeLoanExternalEvent` instance is not affected by changes in dependencies |

### Manual Test Cases

| Test Case | Steps | Expected Results |
| --- | --- | --- |
| `Create Loan External Event` | 1. Create a new loan 2. Trigger the `AcmeLoanExternalEvent` | The event is created successfully and the loan is updated correctly |
| `Verify External Event Source Provider` | 1. Verify the `ExternalEventSourceProvider` instance is created correctly | The instance is created successfully and the event source data is correct |

### Version-Migration Focus

| Test Case | Description |
| --- | --- |
| `Dependency Version Change Test` | Verifies the project builds and runs correctly with updated dependencies |
| `Runtime Version Change Test` | Verifies the project builds and runs correctly with updated runtime versions |
| `AcmeEventAutoConfiguration Test` | Verifies the auto-configuration is not affected by changes in dependencies or runtime versions |