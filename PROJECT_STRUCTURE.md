# 🎨 Visual Project Structure

```
f:\oops_project\
│
├── 📄 pom.xml                          # Maven dependencies & build config
├── 📄 README.md                        # Complete documentation
├── 📄 QUICKSTART.md                    # Quick demo setup guide
├── 🚀 run.bat                          # Windows launcher script
│
├── src/
│   ├── main/
│   │   ├── java/com/ridesharing/
│   │   │   ├── 🎯 RideSharingApplication.java    # Main Spring Boot application
│   │   │   │
│   │   │   ├── 📦 model/                          # Domain entities
│   │   │   │   ├── Driver.java                   # Driver entity with earnings
│   │   │   │   ├── Rider.java                    # Rider entity with wallet
│   │   │   │   ├── Ride.java (abstract)          # Base ride class
│   │   │   │   ├── StandardRide.java             # ₹50 + ₹12/km
│   │   │   │   ├── PoolRide.java                 # ₹30 + ₹8/km
│   │   │   │   └── LuxuryRide.java               # ₹100 + ₹20/km
│   │   │   │
│   │   │   ├── 🏭 factory/                        # Factory Pattern
│   │   │   │   └── RideFactory.java              # Creates ride objects
│   │   │   │
│   │   │   ├── 🎯 strategy/                       # Strategy Pattern
│   │   │   │   ├── FareCalculationStrategy.java  # Interface
│   │   │   │   └── DistanceBasedFareStrategy.java # Implementation
│   │   │   │
│   │   │   ├── 🗄️ repository/                     # Data Access Layer
│   │   │   │   ├── DriverRepository.java         # Driver queries
│   │   │   │   ├── RiderRepository.java          # Rider queries
│   │   │   │   └── RideRepository.java           # Ride queries with Streams
│   │   │   │
│   │   │   ├── 💼 service/                        # Business Logic
│   │   │   │   ├── RideService.java              # Ride management (Async)
│   │   │   │   ├── DriverService.java            # Driver operations
│   │   │   │   └── RiderService.java             # Rider operations
│   │   │   │
│   │   │   ├── 🌐 controller/                     # API & Web Controllers
│   │   │   │   ├── RideController.java           # REST endpoints for rides
│   │   │   │   ├── DriverController.java         # REST endpoints for drivers
│   │   │   │   ├── RiderController.java          # REST endpoints for riders
│   │   │   │   └── WebController.java            # Web page routing
│   │   │   │
│   │   │   ├── 📋 dto/                            # Data Transfer Objects
│   │   │   │   └── RideRequestDto.java           # Ride booking request
│   │   │   │
│   │   │   ├── ⚠️ exception/                      # Error Handling
│   │   │   │   ├── NoDriverAvailableException.java
│   │   │   │   └── GlobalExceptionHandler.java
│   │   │   │
│   │   │   └── ⚙️ config/                         # Configuration
│   │   │       └── DataInitializer.java          # Sample data loader
│   │   │
│   │   └── resources/
│   │       ├── 📄 application.properties         # App configuration
│   │       │
│   │       ├── templates/                        # Thymeleaf HTML pages
│   │       │   ├── riders.html                   # Rider management UI
│   │       │   ├── drivers.html                  # Driver management UI
│   │       │   ├── book-ride.html                # Ride booking UI
│   │       │   ├── rides.html                    # Ride history UI
│   │       │   └── analytics.html                # Analytics dashboard
│   │       │
│   │       └── static/
│   │           └── css/
│   │               └── style.css                 # Modern responsive styling
│   │
│   └── test/
│       └── java/com/ridesharing/
│           ├── service/
│           │   └── RideServiceTest.java          # JUnit tests for service
│           └── factory/
│               └── RideFactoryTest.java          # JUnit tests for factory
│
└── logs/
    └── ridesharing.log                           # Application logs (auto-created)
```

## 🎯 Key Design Patterns

### 1️⃣ Factory Pattern
**Location**: `factory/RideFactory.java`
**Purpose**: Creates ride objects without exposing instantiation logic
```java
Ride ride = rideFactory.createRide("LUXURY"); // Returns LuxuryRide instance
```

### 2️⃣ Strategy Pattern
**Location**: `strategy/DistanceBasedFareStrategy.java`
**Purpose**: Encapsulates fare calculation algorithm
```java
Double fare = fareStrategy.calculateFare(ride, distance, surgeActive);
```

### 3️⃣ Repository Pattern
**Location**: `repository/*Repository.java`
**Purpose**: Abstracts data access with Spring Data JPA

### 4️⃣ Builder Pattern
**Location**: All entity classes (via Lombok)
**Purpose**: Fluent object construction
```java
Driver driver = Driver.builder()
    .name("John")
    .available(true)
    .build();
```

## 🔄 Data Flow

```
User Request (Web UI)
    ↓
Controller Layer (REST API)
    ↓
Service Layer (Business Logic + Async)
    ↓
Repository Layer (JPA)
    ↓
Database (H2)
```

## 🚀 Concurrent Processing

**RideService.requestRide()** uses:
- `@Async` - Spring's async processing
- `synchronized` - Thread-safe driver allocation
- `CompletableFuture` - Non-blocking responses

## 📊 Java Streams Usage

1. **Driver Earnings Calculation**
   ```java
   rides.stream()
       .collect(Collectors.groupingBy(
           ride -> ride.getDriver().getId(),
           Collectors.summingDouble(Ride::getFare)
       ));
   ```

2. **Ride Filtering**
   ```java
   rides.stream()
       .filter(ride -> ride.getFare() >= minFare)
       .collect(Collectors.toList());
   ```

3. **Grouping by Type**
   ```java
   rides.stream()
       .collect(Collectors.groupingBy(
           Ride::getRideTypeName,
           Collectors.counting()
       ));
   ```

## ✅ SOLID Principles Applied

- **S**ingle Responsibility: Each class has one purpose
- **O**pen/Closed: Ride types extend abstract Ride
- **L**iskov Substitution: All rides can be used interchangeably
- **I**nterface Segregation: FareCalculationStrategy interface
- **D**ependency Inversion: Services depend on abstractions

## 🧪 Testing Structure

- **Unit Tests**: Individual component testing
- **JUnit 5**: Modern testing framework
- **Mockito**: Mocking dependencies
- **Test Coverage**: Fare calculations, factory, service logic

---

**Total Files**: 30+ Java classes, 5 HTML pages, 1 CSS file
**Lines of Code**: ~2500+ LOC
**Test Coverage**: Core business logic tested
**Database**: H2 with auto-schema generation
