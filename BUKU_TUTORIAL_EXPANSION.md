# KONTEN TAMBAHAN UNTUK BUKU TUTORIAL

---

# BAB XI
# TESTING DAN QUALITY ASSURANCE

## 11.1 Pendahuluan Testing

Testing adalah bagian penting dari software development lifecycle. Tujuan testing adalah memastikan aplikasi berfungsi dengan benar, memenuhi requirements, dan bebas dari bugs kritis.

### Jenis-jenis Testing

**1. Unit Testing**
- Test individual methods/functions secara isolated
- Fast execution
- Easy to pinpoint bugs
- Tool: JUnit 5

**2. Integration Testing**
- Test interaksi antar komponen
- Test database operations
- Test service layer dengan DAO layer

**3. Manual Testing**
- Test UI/UX
- Test user workflows end-to-end
- Exploratory testing

### Testing Strategy untuk Smart Expense Tracker

```
┌─────────────────────────────────┐
│   Manual UI Testing (E2E)      │  ← User workflows
└─────────────────────────────────┘
              ↓
┌─────────────────────────────────┐
│   Integration Testing           │  ← Service + DAO
└─────────────────────────────────┘
              ↓
┌─────────────────────────────────┐
│   Unit Testing                  │  ← Individual methods
└─────────────────────────────────┘
```

\newpage

## 11.2 Unit Testing dengan JUnit

### Setup JUnit 5

Dependency sudah ada di `pom.xml`:

```xml
<dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter</artifactId>
    <version>5.10.0</version>
    <scope>test</scope>
</dependency>
```

### Contoh Unit Test: ValidationUtil

**File**: `src/test/java/com/expensetracker/util/ValidationUtilTest.java`

```java
package com.expensetracker.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ValidationUtilTest {

    
    @Test
    void testValidateUsername_Valid() {
        // Arrange
        String username = "johndoe";
        
        // Act
        boolean result = ValidationUtil.isValidUsername(username);
        
        // Assert
        assertTrue(result, "Valid username should pass");
    }
    
    @Test
    void testValidateUsername_TooShort() {
        String username = "ab";
        assertFalse(ValidationUtil.isValidUsername(username));
    }
    
    @Test
    void testValidateUsername_TooLong() {
        String username = "a".repeat(51);
        assertFalse(ValidationUtil.isValidUsername(username));
    }
    
    @Test
    void testValidateAmount_Valid() {
        assertTrue(ValidationUtil.isValidAmount(100.50));
        assertTrue(ValidationUtil.isValidAmount(0.01));
        assertTrue(ValidationUtil.isValidAmount(999999.99));
    }
    
    @Test
    void testValidateAmount_Invalid() {
        assertFalse(ValidationUtil.isValidAmount(0));
        assertFalse(ValidationUtil.isValidAmount(-100));
        assertFalse(ValidationUtil.isValidAmount(1000000000));
    }
}
```

### Running Tests

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=ValidationUtilTest

# Run specific test method
mvn test -Dtest=ValidationUtilTest#testValidateUsername_Valid
```

### Test Coverage Goals

- **Model classes**: 80%+ coverage
- **Utility classes**: 90%+ coverage
- **DAO classes**: 70%+ coverage (integration tests)
- **Service classes**: 75%+ coverage

\newpage

## 11.3 Integration Testing

### Testing DAO Layer dengan In-Memory Database

Untuk test DAO, kita gunakan in-memory SQLite database:

```java
package com.expensetracker.dao;

import com.expensetracker.model.User;
import com.expensetracker.util.DatabaseManager;
import org.junit.jupiter.api.*;

import java.sql.Connection;
import java.sql.Statement;

import static org.junit.jupiter.api.Assertions.*;

class UserDAOTest {
    
    private UserDAO userDAO;
    private static Connection testConnection;
    
    @BeforeAll
    static void setupDatabase() throws Exception {
        // Use in-memory database for testing
