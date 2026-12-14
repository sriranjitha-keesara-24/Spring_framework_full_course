# Java & Spring Framework — Learning Roadmap

A hands-on, progressive collection of **25 Maven projects** covering the **Spring Framework** from foundational JavaBeans and XML Dependency Injection to Database Integration (JDBC, JPA/Hibernate, Native SQL), Spring Web MVC REST APIs, and JWT Security.

---

## 🗺️ Learning Roadmap Overview

```mermaid
flowchart LR
    P1["Phase 1: Spring Core & XML DI"] --> P2["Phase 2: Annotations & Java Config"]
    P2 --> P3["Phase 3: Database Modules (JDBC & JPA)"]
    P3 --> P4["Phase 4: Spring Web MVC & REST APIs"]
    P4 --> P5["Phase 5: Security & JWT Filters"]
```

---

## 📚 Phase-by-Phase Curriculum

### Phase 1: Spring Core, JavaBeans & XML Dependency Injection
Master the Inversion of Control (IoC) container, bean lifecycle, and wiring dependencies using XML configuration.

| Step | Module | Key Concepts Covered | Key Files |
| :--- | :--- | :--- | :--- |
| 1 | [MySpring_project1/firstproject](./MySpring_project1/firstproject) | Maven project structure, basic POJOs (`Employee`, `Address`) | `App.java`, `Employee.java`, `Address.java` |
| 2 | [JavaBeans/beansclass](./JavaBeans/beansclass) | JavaBeans & first Spring XML bean definition | `bean.xml`, `ProductDetails.java`, `App.java` |
| 3 | [SetterInjection/setter](./SetterInjection/setter) | Setter Injection with primitives, `Set`, and `Map` collections | `beans.xml`, `OrderDetails.java`, `OrderDetailsMapCollection.java`, `OrderDetailsSetCollection.java` |
| 4 | [SetterInjectionExample2/injectttttwoclasses](./SetterInjectionExample2/injectttttwoclasses) | Setter Injection with dependent object references | `beans.xml`, `Student.java`, `Address.java` |
| 5 | [constructor_injection/constructor_inject](./constructor_injection/constructor_inject) | Constructor-based Dependency Injection | `constructorbean.xml`, `Product.java`, `App.java` |
| 6 | [myDependencyInjection/demo](./myDependencyInjection/demo) | Dependency Injection between domain objects | `beans.xml`, `Student.java`, `Colleges.java` |
| 7 | [BeanWiring/beanswirings](./BeanWiring/beanswirings) | Multi-class bean wiring (`Product` → `Order` → `OrderManagement`) | `beans.xml`, `OrderManagement.java`, `Order.java`, `Product.java` |
| 8 | [autowiring/springauto](./autowiring/springauto) | XML-based bean autowiring | `beans.xml`, `Order.java`, `Product.java` |

---

### Phase 2: Java-Based & Annotation Configuration
Move away from verbose XML toward modern `@Configuration`, `@Bean`, `@Component`, and `@Autowired` annotations.

| Step | Module | Key Concepts Covered | Key Files |
| :--- | :--- | :--- | :--- |
| 9 | [Annotations/annotationconfig](./Annotations/annotationconfig) | Java-based configuration (`@Configuration`, `@Bean`) | `beansConfiguration.java`, `springConfiguration.java`, `Product.java`, `Student.java` |
| 10 | [Annotations/component_Annotation/componentannotation](./Annotations/component_Annotation/componentannotation) | Stereotype annotations (`@Component`), component scanning, `@Autowired` | `beanConfiguration.java`, `AddressDetailsUsingAutowiredAnnotations.java`, `Employee.java`, `Student.java` |

---

### Phase 3: Spring Database Modules (JDBC, JPA/Hibernate & Native SQL)
Connect Spring applications to relational databases using Spring JDBC, Hibernate ORM / Jakarta Persistence (JPA), and Native SQL.

| Step | Module | Key Concepts Covered | Key Files |
| :--- | :--- | :--- | :--- |
| 11 | [Spring_DataBase_modules/Jdbc_Module/jdbcmodule](./Spring_DataBase_modules/Jdbc_Module/jdbcmodule) | Spring JDBC setup & database connectivity | `DBConfiguration.java`, `Student.java`, `SudentDbConnection.java` |
| 12 | [Spring_DataBase_modules/JdbcModuleUsingEmployee/jdbcemployeemodule](./Spring_DataBase_modules/JdbcModuleUsingEmployee/jdbcemployeemodule) | Employee CRUD operations with Spring JDBC | `DBConfiguration.java`, `Employee.java`, `EmployeeDbOperation.java` |
| 13 | [Spring_DataBase_modules/Entity_module/entityrelation](./Spring_DataBase_modules/Entity_module/entityrelation) | JPA Entities & Repository pattern (`FlipkartOrder`) | `FlipkartConfiguration.java`, `FlipkartOrder.java`, `FlipkartOrderRepository.java`, `OrderDbOperation.java` |
| 14 | [Spring_DataBase_modules/JpaPatientModule/patientdetials](./Spring_DataBase_modules/JpaPatientModule/patientdetials) | Spring ORM 6 + Hibernate 6 + Jakarta Persistence | `PatientConfiguration.java`, `Patient.java`, `PatientRepository.java`, `PatientOperations.java` |
| 15 | [Spring_DataBase_modules/NativeSqlPatientModule/patientmodule](./Spring_DataBase_modules/NativeSqlPatientModule/patientmodule) | Executing Native SQL queries through JPA | `PatientNativeConfiguration.java`, `PatientNativeRepositoty.java`, `PatientNativeDbOperations.java` |

---

### Phase 4: Spring Web MVC & RESTful Web Services
Build web applications and REST APIs using Spring Web MVC (without Spring Boot), progressing from basic controllers to full 3-tier database-backed services.

| Step | Module | Key Concepts Covered | Key Files |
| :--- | :--- | :--- | :--- |
| 16 | [Spring_Web_Project/SpringWebApplication/springwebapplication](./Spring_Web_Project/SpringWebApplication/springwebapplication) | DispatcherServlet initialization & basic `UserController` | `SpringWebIntiliation.java`, `MvcConfiguration.java`, `UserController.java` |
| 17 | [Spring_Web_Project/Springwebappusingfrontend/webapplication](./Spring_Web_Project/Springwebappusingfrontend/webapplication) | Handling frontend login payloads | `Login.java`, `UserController.java`, `MvcConfiguration.java` |
| 18 | [Spring_Web_Project/SpringWebUsingHttpRequest/httprequest](./Spring_Web_Project/SpringWebUsingHttpRequest/httprequest) | Request body binding (`UserRegisterRequest`) | `UserController.java`, `UserRegisterRequest.java` |
| 19 | [Spring_Web_Project/SpringWebWithServicePage/creationofservice](./Spring_Web_Project/SpringWebWithServicePage/creationofservice) | Separating business logic into a `@Service` layer | `UserController.java`, `UserService.java`, `UserRegisterRequest.java` |
| 20 | [Spring_Web_Project/SpringWebController_Service_repository_Database/backendweb](./Spring_Web_Project/SpringWebController_Service_repository_Database/backendweb) | Full 3-tier architecture: Controller → Service → Repository → JPA DB | `UserController.java`, `UserService.java`, `UserRepository.java`, `SpringJpaConfiguration.java` |
| 21 | [Spring_Web_Project/pathVariables/pathrequest](./Spring_Web_Project/pathVariables/pathrequest) | `@PathVariable`, Request/Response DTOs (Swiggy Orders example) | `SwiggyOrderController.java`, `SwiggyOrderService.java`, `OrderSwiggyRepository.java`, `UserOrderRequest.java`, `UserOrderResponse.java` |
| 22 | [Spring_Web_Project/Http_Headers/headercreation](./Spring_Web_Project/Http_Headers/headercreation) | Reading & returning custom HTTP Headers | `OrderController.java`, `OrderService.java`, `HeaderRepository.java`, `Orders.java` |
| 23 | [SpringGoogleUrlChecking/googleflipkart](./SpringGoogleUrlChecking/googleflipkart) | Multi-domain APIs (`flipkart`, `google` countries) & XML data payloads | `FlipkartController.java`, `CountryController.java`, `UserController.java` |

---

### Phase 5: Security & JWT Authentication
Implement stateless authentication using JSON Web Tokens (JWT) and custom request filters in Spring Web MVC.

| Step | Module | Key Concepts Covered | Key Files |
| :--- | :--- | :--- | :--- |
| 24 | [Spring_security/Jwt_security_application/jwttokensecurity](./Spring_security/Jwt_security_application/jwttokensecurity) | User registration, login, and JWT token generation | `JwtSecurityUtil.java`, `UserController.java`, `UserService.java`, `UserRepository.java`, `UserLogin.java` |
| 25 | [Spring_security/Security_filter/security](./Spring_security/Security_filter/security) | Custom `JwtTokenAuthenticationFilter` for request interception & validation | `JwtTokenAuthenticationFilter.java`, `JwtSecurity_util.java`, `UserController.java`, `UserSerice.java` |

---

## 🛠️ Tech Stack & Prerequisites

- **Java:** JDK 17 (used in Database, Web MVC, and Security modules; early Core modules target Java 1.7+)
- **Build Tool:** Apache Maven (`pom.xml` per module)
- **Frameworks & Libraries:**
  - Spring Framework `6.2.0` (`spring-context`, `spring-orm`, `spring-webmvc`, `spring-jdbc`)
  - Hibernate ORM `6.6.3.Final` & Jakarta Persistence API `3.1.0`
- **Web Server (for Phase 4 & 5 `.war` modules):** Apache Tomcat (Jakarta Servlet compatible, e.g., Tomcat 10+)

---

## 🚀 How to Run

### Console Modules (Phases 1 – 3)
1. Navigate to the module directory containing `pom.xml`:
   ```bash
   cd Annotations/annotationconfig
   ```
2. Compile and run `App.java` from your IDE (IntelliJ IDEA / Eclipse / VS Code), or via Maven:
   ```bash
   mvn compile
   ```
   *(For Database modules in Phase 3, ensure your local database is running and credentials in `*Configuration.java` match your environment.)*

### Web Modules (Phases 4 – 5)
1. Navigate to the web module directory and build the `.war` package:
   ```bash
   cd Spring_security/Security_filter/security
   mvn clean package
   ```
2. Deploy the generated `.war` file from `target/` to **Apache Tomcat** and test endpoints using Postman or `curl`.
