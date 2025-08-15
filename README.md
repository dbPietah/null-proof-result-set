# null-proof-result-set
Work with java ResultSets without the weird null behavior.

## Brief
Provides null-safe alternatives for each `getXxx` method in `java.sql.ResultSet`. For example:

```java

void readResultSet(ResultSet rs) {
    // Vanilla resultset:
    rs.getBoolean("COLUMN_WITH_NULL_VALUE"); //results in false instead of null
    
    // null-proof-result-set with static accessors:
    getBoolean("COLUMN_WITH_NULL_VALUE"); //results in null
    requireBoolean("COLUMN_WITH_NULL_VALUE"); //throws an exception
}

```

## Technical details
### Templating
Due to a lot of repetition, code will be generated.
First test will be by using https://www.telosys.org

### Java 11
This library is built with Java 11 as a target version:
- to make sure it's compatible with most of the Java applications
- because it's tiny enough not to really require java 11+ features
- because - at the time of writing - Java 11 is the oldest LTS version still being actively supported
