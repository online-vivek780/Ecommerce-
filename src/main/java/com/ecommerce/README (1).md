# E-Commerce Website - Sprint-2 Testing Project

Sprint-2 project on an E-commerce website with five modules: **Registration, Login, Products, Payment and Logout**.

## Technologies
- Java
- TestNG (automation testing)
- Maven
- Eclipse IDE
- Manual testing (Payment module)

## Project Structure
```
ECommerceTesting
 ├── src/main/java/com/ecommerce
 │     ├── Customer.java      (POJO)
 │     ├── Product.java       (POJO)
 │     ├── Registration.java
 │     ├── Login.java
 │     ├── Products.java
 │     ├── Payment.java
 │     └── Logout.java
 ├── src/test/java/com/ecommerce/tests
 │     ├── RegistrationTest.java
 │     ├── LoginTest.java
 │     ├── ProductsTest.java
 │     └── LogoutTest.java
 └── pom.xml
```

## Test Cases
| Class | Tests |
|---|---|
| RegistrationTest | 5 |
| LoginTest | 4 |
| ProductsTest | 4 |
| LogoutTest | 2 |
| **Total** | **15** |

Payment is tested manually.

## POJO Classes
- `Customer` (username, email, password) - used by Registration and Login
- `Product` (id, name, price) - used by Products

## How to Run
1. Import the project in Eclipse: File > Import > Maven > Existing Maven Projects
2. Right-click the project > Run As > Maven test
3. Expected result: `Tests run: 15, Failures: 0, Errors: 0` and `BUILD SUCCESS`
