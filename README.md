# Java Web Programming with Spring

This repository contains the hands-on exercises for the **Java Web Programming** labs, built with Java, Maven and the Spring Framework.

Each lab lives in its own folder and is an independent Maven project with its own dependencies and exercises.

## Repository structure

```text
programare-web-java-spring/
├── lab2/
│   ├── pom.xml
│   └── src/
│       └── main/java/ro/example/lab2/
│           ├── exercise1/
│           ├── exercise2/
│           ├── exercise3/
│           ├── exercise4/
│           ├── exercise5/
│           └── demo/
├── lab3/
│   ├── pom.xml
│   └── src/main/
│       ├── java/ro/example/lab3/
│       │   ├── controller/
│       │   ├── model/
│       │   ├── scope/
│       │   └── service/
│       └── resources/templates/
├── lab4/
│   ├── pom.xml
│   ├── requests.http
│   └── src/main/java/ro/example/lab4/
│       ├── controller/
│       ├── model/
│       └── service/
├── lab5/
│   ├── pom.xml
│   ├── requests.http
│   └── src/main/java/ro/example/lab5/
│       ├── controller/
│       ├── model/
│       └── service/
├── lab6/
│   ├── pom.xml
│   ├── requests.http
│   └── src/main/java/ro/example/lab6/
│       ├── controller/
│       ├── exception/
│       ├── model/
│       └── service/
├── lab7/
│   ├── pom.xml
│   ├── requests.http
│   ├── database/          (schema.sql, data.sql)
│   └── src/main/java/ro/example/lab7/
│       ├── controller/
│       ├── exception/
│       ├── model/
│       ├── repository/
│       └── service/
├── lab8/  lab9/  lab10/   (same structure, plus config/DataLoader.java)
├── lab11/                 (the Lab 10 application + src/test/java with unit tests)
├── lab12/                 (the Lab 10 application + src/test/java with integration tests)
├── lab11-12/              (Labs 11 and 12 in one 70-minute session: unit + integration tests)
├── README.md
└── .gitignore
```

**Labs:**

- **Lab 2:** Spring Core: Bean Scopes, Lazy Initialization and AOP
- **Lab 3:** Spring Boot and Spring MVC
- **Lab 4:** REST Web Services
- **Lab 5:** REST: Request Params, Request Body, Response and Headers
- **Lab 6:** REST: Input Validation, Exception Handling and Error Responses
- **Lab 7:** JDBC and JdbcTemplate with PostgreSQL
- **Lab 8:** JPA and Hibernate: entities and relationships
- **Lab 9:** Spring Data JPA: queries and transactions
- **Lab 10:** JPA and Spring Data JPA together: bookings
- **Lab 11:** Unit testing with JUnit 5 and Mockito
- **Lab 12:** Integration testing with Spring Boot
- **Lab 11–12 (one session):** Unit and integration testing together

## Requirements

- Java JDK 21
- IntelliJ IDEA
- Maven (bundled with IntelliJ IDEA)
- Git (optional, to clone the repository)

Spring dependencies are managed automatically by Maven through each lab's `pom.xml`.

## Getting started

1. Clone the repository:

   ```bash
   git clone https://github.com/alexandra10zam/programare-web-java-spring.git
   ```

   Alternatively, download it from GitHub with **Code → Download ZIP**.

2. Open IntelliJ IDEA.
3. Select **File → Open** and choose the folder of the lab you want, for example `lab9` or `lab10`.
4. Make sure the project uses **JDK 21**.
5. Wait for the Maven import to finish and for the dependencies in the lab's `pom.xml` to download.
6. Pick an exercise from the run configurations next to the **Run** button (top right), from `Ex1 - Singleton vs Prototype` to `Ex5 - Tipurile de advice`, then press **Run**.
   Alternatively, open the exercise's `Main.java` class and click the green triangle next to the `main()` method.

**Important:** every exercise has its own `Main.java` class and can be run on its own.

---

# Lab 2: Spring Core (Bean Scopes, Lazy Initialization and AOP)

**Duration:** 70 minutes.

In this lab we work on **Cinema FMI**, a movie ticket booking application. The exercises build on each other: each one starts from where the previous exercise ended and fixes the problem discovered there. Every `exerciseN` package already contains the code from the end of the previous exercise, so it can be run independently.

The `[Spring] ... created` messages printed by the constructors show **when** Spring creates each object. Watch them on every run.

## Learning objectives

By the end of the lab, students should be able to:

- Explain the difference between **singleton** and **prototype** beans.
- Obtain prototype beans from a singleton using `ObjectProvider`.
- Explain the difference between **eager** and **lazy** (`@Lazy`) initialization, and what **fail-fast** means.
- Explain the core AOP concepts: **target object, aspect, advice, pointcut, weaving (proxy)**.
- Write an aspect with `@Aspect`, `@EnableAspectJAutoProxy` and `@Around`.
- Use the five advice types: `@Before`, `@AfterReturning`, `@AfterThrowing`, `@After`, `@Around`.

## Exercise 1: Schedule and bookings (9 min)

**Goal:** observe the difference between a singleton bean and a prototype bean.

**Tasks:**

1. Run `Main`. Is there one `MovieCatalog` or two? Which tickets does each customer have?
2. Annotate the `Reservation` class with `@Scope(BeanDefinition.SCOPE_PROTOTYPE)`.
3. Run it again and count the `[Spring] Reservation created` messages.

**Concepts:** Singleton, Prototype, `@Scope`.

## Exercise 2: Customer bookings (9 min)

**Goal:** understand that a prototype bean injected into a singleton is created only once.

**Tasks:**

1. Run `Main`. Does each customer get their own reservation? Look at the reservation numbers and the amounts paid.
2. In `BookingService`, replace the `Reservation` field with `ObjectProvider<Reservation>` and request a new reservation inside `book()` with `getObject()`.
3. Run it again and check that each customer now has their own reservation.

**Concepts:** prototype injected into a singleton, `ObjectProvider`.

## Exercise 3: The ticket printer (11 min)

**Goal:** observe when Spring creates beans.

**Tasks:**

1. Run `Main`. Is `TicketPrinter` created before or after `2. Context created`? How long does startup take?
2. Annotate `TicketPrinter` with `@Lazy` and run again. Is it still created at startup? Why?
3. In `BookingService`, use `ObjectProvider<TicketPrinter>`, as in exercise 2. Run and compare.
4. Uncomment the `throw` line in the `TicketPrinter` constructor. Run with `@Lazy`, then without it. When does the error appear? Comment the line back out when you are done.

**Concepts:** eager vs. lazy initialization, `@Lazy`, fail-fast.

## Exercise 4: Booking audit (12 min)

**Goal:** add auditing to every method of `BookingService` without modifying the class.

**Tasks:**

1. Run `Main` before making any change and note the bean's class name (`Bean class: ...`).
2. Annotate the `AuditAspect` class with `@Aspect` and `@Component`.
3. Annotate the `audit` method with `@Around` and the pointcut given in the comment.
4. Replace `Object result = null;` with `Object result = joinPoint.proceed();`.
5. Enable aspects with `@EnableAspectJAutoProxy` in `AppConfig`, run, and compare the bean's class name.

**Concepts:** Aspect, Advice, Pointcut, Proxy, `@Around`, `proceed()`.

## Exercise 5: Payment checks (11 min)

**Goal:** observe when each type of advice runs.

**Tasks:**

1. Read `Main` and write down the order in which you expect the messages to appear, before writing any code.
2. Annotate the `PaymentAspect` class with `@Aspect` and `@Component`.
3. Add `@Before(PAY)` to the `beforePayment` method.
4. Add `@AfterReturning` to the `afterSuccessfulPayment` method.
5. Add `@AfterThrowing` to the `afterFailedPayment` method.
6. Add `@After` to the `afterPayment` method and run.
7. **Bonus:** annotate `limitPayment` with `@Around` and reject bookings above 200 RON without calling `proceed()`.

**Concepts:** `@Before`, `@AfterReturning`, `@AfterThrowing`, `@After`, `@Around`.

## Notes

- The exercises contain `TODO` comments to complete during the lab.
- No database or web server is needed.
- Every exercise has its own `Main.java` class.
- The `demo` package contains the short examples shown at the start of each part (`DemoScopes`, `DemoLazy`, `DemoAop`).

---

# Lab 3: Spring Boot and Spring MVC

**Duration:** 70 minutes.

We continue the **Cinema FMI** application, this time as a web application: a page with the movie schedule, a booking form and a personal watch list. The exercises build on each other inside the same Spring Boot application.

## Running the application

1. Open the `lab3` folder in IntelliJ IDEA (**File → Open → lab3**) and wait for the Maven import.
2. Run the `Lab3 - Cinema FMI` configuration (or the `Lab3Application` class).
3. The console should show `Tomcat started on port 8080`.
4. Open [http://localhost:8080](http://localhost:8080) in the browser.

**Important:** after every code change, stop the application and start it again.

## Learning objectives

By the end of the lab, students should be able to:

- Explain what Spring Boot provides: **starters**, **auto-configuration** and **convention over configuration**.
- Explain the role of the `@SpringBootApplication` annotation.
- Describe the path of an HTTP request through Spring MVC: **DispatcherServlet → Controller → Model → View**.
- Write a `@Controller` with `@GetMapping` and `@PostMapping`.
- Pass data to a Thymeleaf template through the `Model` and receive form data with `@ModelAttribute`.
- Explain the web scopes: **request**, **session** and **application**.

## Exercise 1: The movie schedule (20 min)

**Goal:** display movies on a web page using a controller, the model and a Thymeleaf template.

**Tasks:**

1. Start the application and open [http://localhost:8080/movies](http://localhost:8080/movies). What is displayed?
2. In `MovieController`, get the list of movies from `MovieService` (TODO 1.1).
3. Add the list to the `Model` under the name `movies` (TODO 1.2).
4. In `templates/movies.html`, use `th:each` to iterate over the list (TODO 1.3).
5. Use `th:text` to display the id, title, genre and price (TODO 1.4). Restart the application and check the page.

**Concepts:** `@SpringBootApplication`, starters, auto-configuration, `@Controller`, `@GetMapping`, `Model`, Thymeleaf.

## Exercise 2: Booking tickets (20 min)

**Goal:** receive data from an HTML form.

**Tasks:**

1. Open [http://localhost:8080/bookings/new](http://localhost:8080/bookings/new), fill in the form and press **Book**. What error appears?
2. In `BookingController`, add `@PostMapping("/bookings")` to the `createBooking` method (TODO 2.1).
3. Annotate the `booking` parameter with `@ModelAttribute("booking")` (TODO 2.2).
4. Save the booking with `bookingService.book(booking)` (TODO 2.3).
5. Add the saved booking to the `Model` under the name `booking` (TODO 2.4). Restart the application and make a booking.

**Concepts:** `@PostMapping`, `@ModelAttribute`, `th:object`, `th:field`.

## Exercise 3: My watch list (20 min)

**Goal:** observe the web scopes: request, session and application.

**Tasks:**

1. Open [http://localhost:8080/watchlist](http://localhost:8080/watchlist) and add two movies to the list. Reload the page a few times: does the Request ID change?
2. Open the same page in an **Incognito** window (a different user). Which list do you see?
3. Annotate `RequestInfo` with `@RequestScope` (TODO 3.1).
4. Annotate `WatchList` with `@SessionScope` (TODO 3.2).
5. Annotate `VisitCounter` with `@ApplicationScope` (TODO 3.3).
6. Restart the application and repeat steps 1 and 2. What changed?

**Concepts:** `@RequestScope`, `@SessionScope`, `@ApplicationScope`, scoped proxy.

## Notes

- The code to complete is marked with `TODO x.y` (exercise `x`, step `y`), in both the Java classes and the HTML templates.
- The Thymeleaf templates are in `src/main/resources/templates`.
- No database is needed: data is kept in memory, in the classes of the `service` package.

---

# Lab 4: REST Web Services

**Duration:** 70 minutes.

We build the **REST API** of the **Cinema FMI** application: instead of HTML pages, the server sends and receives **JSON**. We work on a single resource, movies, at the URI `/api/movies`. The exercises build on each other: in exercise 1 we read movies, in exercise 2 we create, update and delete them, and in exercise 3 we fix the status codes discovered in the first two.

All the code to complete is in `controller/MovieRestController.java`. The `MovieService` class is already written.

## Running the application

1. Open the `lab4` folder in IntelliJ IDEA (**File → Open → lab4**) and wait for the Maven import.
2. Run the `Lab4 - Cinema FMI API` configuration (or the `Lab4Application` class).
3. The console should show `Tomcat started on port 8080`.
4. **GET** requests can be opened directly in the browser, starting from [http://localhost:8080](http://localhost:8080).
5. For **POST**, **PUT** and **DELETE**, open the `requests.http` file and click the green arrow to the left of each request. The response (status, headers, body) appears in the bottom panel.

**Important:** after every code change, stop the application and start it again. Data is kept in memory, so a restart brings back the 4 initial movies.

## Learning objectives

By the end of the lab, students should be able to:

- Explain the concepts of **resource**, **URI** and **representation** (JSON).
- Write a `@RestController` and explain how it differs from `@Controller`.
- Design URIs following REST best practices: `/api/...`, plural nouns, the identifier in the path.
- Use `@PathVariable`, `@RequestParam` and `@RequestBody`.
- Map **CRUD** operations to HTTP methods: `GET`, `POST`, `PUT`, `DELETE`.
- Explain what **safe** and **idempotent** methods are.
- Return the right status codes with `ResponseEntity`: `200`, `201`, `204`, `400`, `404`.

## Exercise 1: The movie schedule (20 min)

**Goal:** expose movies as a REST resource and read them with `GET`.

**Tasks:**

1. Start the application and open [http://localhost:8080/api/movies](http://localhost:8080/api/movies). What status do you get?
2. Annotate the `MovieRestController` class with `@RestController` and `@RequestMapping("/api/movies")` (TODO 1.1).
3. Annotate `getMovies` with `@GetMapping` and return all movies (TODO 1.2). Restart and reload the page.
4. Annotate `getMovie` with `@GetMapping("/{id}")` and its parameter with `@PathVariable` (TODO 1.3). Test `/api/movies/1`.
5. Add filtering by genre with `@RequestParam(required = false)` (TODO 1.4). Test `/api/movies?genre=Sci-Fi`.
6. Open `/api/movies/99`. What status do you get? Is it correct?

**Concepts:** resource, URI, representation, JSON, `@RestController`, `@RequestMapping`, `@GetMapping`, `@PathVariable`, `@RequestParam`.

## Exercise 2: Managing movies (25 min)

**Goal:** implement CRUD operations with the right HTTP methods.

**Tasks:**

1. Annotate `createMovie` with `@PostMapping` and its parameter with `@RequestBody` (TODO 2.1).
2. Annotate `updateMovie` with `@PutMapping("/{id}")`, `@PathVariable` and `@RequestBody` (TODO 2.2).
3. Annotate `deleteMovie` with `@DeleteMapping("/{id}")` and `@PathVariable` (TODO 2.3).
4. Restart the application and run the exercise 2 requests from `requests.http`. After each request, check the list with `GET /api/movies`.
5. Run the **POST** request twice. Then run the **PUT** request twice. Which one changes the result on the second run?
6. Look at the status returned after POST and after DELETE. Does it tell you anything about what happened?

**Concepts:** CRUD, `POST`, `PUT`, `DELETE`, `@RequestBody`, safe, idempotent.

## Exercise 3: Status codes (20 min)

**Goal:** return the right status code for each situation using `ResponseEntity`.

**Tasks:**

1. `getMovie`: return `404 Not Found` if the movie does not exist, and `200 OK` otherwise (TODO 3.1).
2. `createMovie`: return `400 Bad Request` for a movie without a title or with a price `<= 0`, otherwise `201 Created` with a `Location` header (TODO 3.2).
3. `updateMovie`: return `404 Not Found` if the movie does not exist (TODO 3.3).
4. `deleteMovie`: return `204 No Content` after deletion and `404 Not Found` if the movie does not exist (TODO 3.4).
5. Restart the application and run the exercise 3 requests from `requests.http`. Check the status of each response.
6. **Bonus:** run the `OPTIONS` and `HEAD` requests. What does the `Allow` header contain? Does the `HEAD` response have a body?

**Concepts:** `ResponseEntity`, `200 OK`, `201 Created`, `204 No Content`, `400 Bad Request`, `404 Not Found`, the `Location` header.

## Notes

- The code to complete is marked with `TODO x.y` (exercise `x`, step `y`). Exercise 3 changes the methods written in exercises 1 and 2.
- The `requests.http` file contains all of the lab's requests, in exercise order.
- If port 8080 is taken, uncomment `server.port=8081` in `application.properties` and change `@baseUrl` in `requests.http`.
- No database is needed: movies are kept in memory, in `MovieService`.

---

# Lab 5: REST (Request Params, Request Body, Response and Headers)

**Duration:** 70 minutes.

We continue the **Cinema FMI REST API** from Lab 4. The `lab5` project starts where `lab4` ended: GET, POST, PUT and DELETE on `/api/movies` already work, with the correct status codes. Today we add:

- each movie's **screenings**, as a subresource: `/api/movies/{movieId}/screenings`;
- **pagination** for the movie list;
- partial updates with **PATCH** and a complex **search** with a request body;
- request and response **headers**: `X-Total-Count`, `X-Api-Key`, `ETag`, `If-Match`.

The code to complete is in `controller/MovieRestController.java`, `controller/ScreeningRestController.java` and one method in `service/MovieService.java`.

## Running the application

1. Open the `lab5` folder in IntelliJ IDEA (**File → Open → lab5**) and wait for the Maven import.
2. Run the `Lab5 - Cinema FMI API` configuration (or the `Lab5Application` class).
3. The console should show `Tomcat started on port 8080`. If the port is taken, stop the application from the previous lab.
4. **GET** requests can be opened in the browser, starting from [http://localhost:8080](http://localhost:8080). Response headers are visible under **F12 → Network**.
5. For the other requests, open `requests.http` and click the green arrow to the left of each request.

**Important:** after every code change, restart the application. A restart resets the data to its initial state.

## Learning objectives

By the end of the lab, students should be able to:

- Design URIs for **subresources** with multiple `@PathVariable` parameters.
- Choose between a **path param** (required, identifies the resource) and a **query param** (optional: filtering, pagination).
- Use `@RequestParam` with `defaultValue` for pagination.
- Explain the difference between **PUT** (full replacement) and **PATCH** (partial update).
- Use `@RequestBody` for a complex search (`POST /search`).
- Read request headers with `@RequestHeader` and send response headers with `ResponseEntity`.
- Explain the standard headers `Content-Type`, `Accept`, `Location`, `ETag`, `If-Match`, and what custom headers are.

## Exercise 1: Screenings and pagination (20 min)

**Goal:** work with path parameters (subresources) and query parameters (pagination).

**Tasks:**

1. Start the application and run the first exercise 1 request from `requests.http`. What status do you get?
2. Annotate `ScreeningRestController` with `@RestController` and `@RequestMapping("/api/movies/{movieId}/screenings")` (TODO 1.1).
3. Implement `getScreenings`: 404 if the movie does not exist, otherwise the list of screenings (TODO 1.2).
4. Implement `getScreening`, with two `@PathVariable` parameters (TODO 1.3).
5. Run the requests for `/api/movies/1/screenings/3` and `/api/movies/99/screenings`. What status do you get, and why?
6. In `MovieRestController.getMovies`, add pagination with `page` and `size` (TODO 1.4). Test `?page=0&size=2` and `?page=1&size=2`.

**Concepts:** path param, `@PathVariable`, subresource, query param, `@RequestParam(defaultValue = ...)`, pagination.

## Exercise 2: Partial updates and search (20 min)

**Goal:** send data in the request body: PUT vs. PATCH, and a complex search.

**Tasks:**

1. Run the **PUT** request with a single field (`price`) on movie 1, then `GET /api/movies/1`. What happened to the title and genre?
2. Run the **PATCH** request. What status do you get?
3. Annotate `patchMovie` with `@PatchMapping("/{id}")`, `@PathVariable` and `@RequestBody` (TODO 2.1).
4. In `MovieService.patch`, update only the fields that are not `null` (TODO 2.2). Why is the price in `MoviePatch` a `Double` and not a `double`?
5. Annotate `searchMovies` with `@PostMapping("/search")` and `@RequestBody` (TODO 2.3). Run the search request.

**Concepts:** `@RequestBody`, `PUT` vs. `PATCH`, `@PatchMapping`, complex search with `POST /search`.

## Exercise 3: Headers (25 min)

**Goal:** read request headers and send response headers.

**Tasks:**

1. `getMovies`: return `ResponseEntity<List<Movie>>` with an `X-Total-Count` header (TODO 3.1). Check the header in `requests.http` or in the browser under **F12 → Network**.
2. `deleteMovie`: read the `X-Api-Key` header with `@RequestHeader` and return `403 Forbidden` if it is not `cinema-admin` (TODO 3.2). Run the three DELETE requests.
3. `getMovie`: send the movie's version in the `ETag` header (TODO 3.3).
4. `patchMovie`: read the `If-Match` header and return `412 Precondition Failed` if the version is no longer current (TODO 3.4).
5. Run, in order, the requests for movie 4: GET, the first PATCH, the second PATCH. What does the second administrator get, and why?
6. **Bonus:** run the bonus requests. What statuses do you get for `Accept: application/xml`, for `Content-Type: text/plain` and for `If-None-Match`?

**Concepts:** `@RequestHeader`, `ResponseEntity` with headers, custom headers (`X-...`), `ETag`, `If-Match`, `Accept`, `Content-Type`, `403`, `412`.

## Notes

- The code to complete is marked with `TODO x.y` (exercise `x`, step `y`). Exercise 3 changes methods written in exercises 1 and 2.
- The methods in the section marked "Din Laboratorul 4" (from Lab 4) are complete and do not need to be changed.
- The `requests.http` file contains all of the lab's requests, in exercise order.
- If port 8080 is taken, uncomment `server.port=8081` in `application.properties` and change `@baseUrl` in `requests.http`.

---

# Lab 6: REST (Input Validation, Exception Handling and Error Responses)

**Duration:** 70 minutes.

We continue the **Cinema FMI REST API** from Lab 5. Everything from Lab 5 already works. Today we make the API handle **bad input** and **errors** properly:

- **input validation** with Bean Validation (JSR 303/380): `@NotBlank`, `@Size`, `@Min`, `@Max`, `@Pattern`, `@Future`, `@Valid`;
- a new endpoint for **bookings**: `POST /api/movies/{movieId}/screenings/{screeningId}/bookings`;
- **exception handling** in one place for the whole application, with `@RestControllerAdvice` and `@ExceptionHandler`;
- clear **error responses**: the correct status code and a body with `timestamp`, `status`, `error`, `message` and `path`.

The code to complete is in `model/Movie.java`, `model/BookingRequest.java`, `controller/MovieRestController.java`, `controller/BookingRestController.java` and `exception/GlobalExceptionHandler.java`.

## Running the application

1. Open the `lab6` folder in IntelliJ IDEA (**File → Open → lab6**) and wait for the Maven import. The `pom.xml` now also contains `spring-boot-starter-validation`.
2. Run the `Lab6 - Cinema FMI API` configuration (or the `Lab6Application` class).
3. The console should show `Tomcat started on port 8080`. If the port is taken, stop the application from the previous lab.
4. Open `requests.http` and click the green arrow to the left of each request.

**Important:** after every code change, restart the application. A restart resets the data to its initial state.

## Learning objectives

By the end of the lab, students should be able to:

- Validate request bodies with Bean Validation annotations and `@Valid`, instead of hand-written `if` checks.
- Choose the right constraint: `@NotNull`, `@NotBlank`, `@Size`, `@Min`, `@Max`, `@Pattern`, `@Future`, `@Positive`.
- Explain the difference between **validation** (the shape of the data) and **business rules** (rules that depend on the application's state).
- Throw custom exceptions from the service layer instead of returning `null`.
- Handle exceptions for the whole application with `@RestControllerAdvice` and `@ExceptionHandler`.
- Return the correct status code for each error: `400`, `404`, `409`, and explain why a client error must not be a `500`.
- Build a consistent error response body with `timestamp`, `status`, `error`, `message` and `path`.

## Exercise 1: Validating movies (15 min)

**Goal:** replace hand-written checks with Bean Validation.

**Tasks:**

1. Run the exercise 1 requests from `requests.http`. Which ones are accepted even though the data is wrong?
2. In `Movie`, add the validation constraints on `title`, `genre` and `price` (TODO 1.1). Restart and run the requests again. Did anything change?
3. In `MovieRestController`, add `@Valid` to `createMovie` and `updateMovie` and delete the hand-written `if` (TODO 1.2).
4. Restart and run the requests again. What status do you get now? Does the response body tell the client which field is wrong?

**Concepts:** Bean Validation, `@NotBlank`, `@Size`, `@Positive`, `@Valid`, `400 Bad Request`.

## Exercise 2: Bookings (15 min)

**Goal:** validate a new request body and see what happens when a business rule fails.

**Tasks:**

1. In `BookingRequest`, add the validation constraints described in TODO 2.1.
2. In `BookingRestController`, map the class and the `book` method, with two `@PathVariable` parameters and `@Valid @RequestBody` (TODO 2.2).
3. Restart and run the exercise 2 requests. Which constraints fail for the invalid booking?
4. Run the booking without a phone number. Why does `@Pattern` alone not catch it?
5. Run the booking for screening 3 (no seats left) and for screening 99. What status do you get? Whose mistake is it: the client's or the server's?

**Concepts:** `@Min`, `@Max`, `@Pattern`, `@NotNull`, `@Future`, validation vs. business rules, `500 Internal Server Error`.

## Exercise 3: Exception handling (20 min)

**Goal:** turn exceptions into the correct status codes, in one place for the whole application.

**Tasks:**

1. Annotate `GlobalExceptionHandler` with `@RestControllerAdvice` (TODO 3.1).
2. Handle `ResourceNotFoundException` with `@ExceptionHandler` and return `404 Not Found` with the exception's message (TODO 3.2).
3. Handle `NotEnoughSeatsException` and return `409 Conflict` (TODO 3.3).
4. In `MovieRestController.getMovie`, replace `findById` and the `if` with `movieService.getById(id)` (TODO 3.4).
5. Restart and run the exercise 2 and exercise 3 requests again. Compare the statuses with the ones from exercise 2.

**Concepts:** custom exceptions, `@RestControllerAdvice`, `@ExceptionHandler`, `404 Not Found`, `409 Conflict`, cross-cutting concern.

## Exercise 4: Error responses (15 min)

**Goal:** return the same, helpful error body for every error.

**Tasks:**

1. Change the two handlers from exercise 3 to return `ResponseEntity<ErrorResponse>`, using the request's path (TODO 4.1).
2. Handle `MethodArgumentNotValidException` and return `400 Bad Request` with the message of every invalid field (TODO 4.2).
3. Restart and run the invalid requests from exercises 1 and 2. Does the client now know what to fix?
4. **Bonus:** handle `HttpMessageNotReadableException` (TODO 4.3) and run the bonus request with invalid JSON.

**Concepts:** error response body, `MethodArgumentNotValidException`, `HttpServletRequest`, consistent error format.

## Notes

- The code to complete is marked with `TODO x.y` (exercise `x`, step `y`). Exercises 3 and 4 change the same handler methods.
- The methods in the section marked "Din Laboratorul 5" (from Lab 5) are complete and do not need to be changed.
- The `requests.http` file contains all of the lab's requests, in exercise order.
- Spring Boot's default error body hides the exception's message. To see it, uncomment `server.error.include-message=always` in `application.properties` (for demonstration only).
- If port 8080 is taken, uncomment `server.port=8081` in `application.properties` and change `@baseUrl` in `requests.http`.

---

# Lab 7: JDBC and JdbcTemplate with PostgreSQL

**Duration:** 70 minutes.

Until now, the **Cinema FMI** movies lived in an `ArrayList` and disappeared at every restart. Today we move them into a **PostgreSQL** database. The REST API (controllers, services, validation, error handling) is already complete; we write the layer that talks to the database:

- plain **JDBC**: `DataSource`, `Connection`, `PreparedStatement`, `ResultSet`, try-with-resources;
- why **SQL injection** happens and how `PreparedStatement` prevents it;
- **`JdbcTemplate`** and **`RowMapper`**: the same queries with much less code;
- `INSERT ... RETURNING id`, `UPDATE`, `DELETE`, a **JOIN** and a **foreign key**.

The code to complete is in `JdbcDemoRunner.java`, `repository/MovieRepository.java`, `repository/ScreeningRepository.java` and one method in `exception/GlobalExceptionHandler.java`.

## Prerequisites: PostgreSQL

Install **PostgreSQL** and **pgAdmin 4** before the lab:

- **Windows:** the installer from https://www.postgresql.org/download/windows/ (select PostgreSQL Server, pgAdmin 4 and Command Line Tools; keep port `5432`).
- **macOS:** the installer from https://www.postgresql.org/download/macosx/ or [Postgres.app](https://postgresapp.com/), plus [pgAdmin](https://www.pgadmin.org/download/).

Remember the password you set for the `postgres` user. The pgAdmin master password, if asked, is a different password.

## Database setup (5 min)

1. Open pgAdmin and connect to your local server (**Servers → PostgreSQL**).
2. Right-click **Databases → Create → Database**, name it `cinemadb`, keep `postgres` as the owner, and click **Save**.
3. Select `cinemadb`, open **Tools → Query Tool**, paste the contents of `lab7/database/schema.sql` and run it (**F5**).
4. In the same Query Tool, paste and run `lab7/database/data.sql`. You should see the 6 movies.

You can run both scripts again at any time to reset the data.

## Running the application

1. Open the `lab7` folder in IntelliJ IDEA (**File → Open → lab7**) and wait for the Maven import.
2. Open **Run → Edit Configurations**. In **both** `Lab7 - Cinema FMI API` and `Lab7 - JDBC demo`, set the environment variable `DB_PASSWORD` to your PostgreSQL password (replace `parola_voastra`). If your user is not `postgres`, also add `DB_USERNAME`.
3. `Lab7 - JDBC demo` runs exercise 1 (the `jdbc-demo` profile). `Lab7 - Cinema FMI API` runs the REST API, used in exercises 2–4. Run only one of them at a time: both use port 8080.

**Important:** never write your password in `application.properties` and never commit it.

## Learning objectives

By the end of the lab, students should be able to:

- Explain the JDBC architecture: the JDBC API (`java.sql`) and the database-specific driver.
- Configure a `DataSource` in `application.properties` and explain why it is better than `DriverManager` (connection pooling).
- Run a query with `Connection`, `PreparedStatement` and `ResultSet`, and close the resources with try-with-resources.
- Explain SQL injection and why `PreparedStatement` with parameters prevents it.
- Use `JdbcTemplate` with a `RowMapper` for `SELECT`, and `update()` for `INSERT`, `UPDATE` and `DELETE`.
- Get a generated id with `INSERT ... RETURNING id`, and use the number of affected rows.
- Write a `JOIN` and handle a foreign key violation (`DataIntegrityViolationException`).

## Exercise 1: Plain JDBC (15 min)

**Goal:** run a query with the JDBC interfaces and see SQL injection in action.

**Tasks:**

1. Run `Lab7 - JDBC demo` before changing anything. Read part 2 in the console: what query was sent, and why does it return every movie?
2. In `JdbcDemoRunner`, open a `Connection` from the `DataSource` with try-with-resources and print its class (TODO 1.1).
3. Create a `PreparedStatement` with a `?` parameter, bind the genre and execute the query (TODO 1.2, 1.3).
4. Iterate through the `ResultSet` and print every movie (TODO 1.4).
5. Pass `attack` instead of `genre` to `setString` and run again (TODO 1.5). How many movies do you get now?

**Concepts:** `DataSource`, `Connection`, `PreparedStatement`, `ResultSet`, try-with-resources, SQL injection.

## Exercise 2: JdbcTemplate and RowMapper (15 min)

**Goal:** read data with much less code.

**Tasks:**

1. Run `Lab7 - Cinema FMI API` and send `GET /api/movies`. What status do you get?
2. In `MovieRepository`, complete the `RowMapper` (TODO 2.1).
3. Implement `findAll`, `findByGenre` and `findById` with `jdbcTemplate.query()` (TODO 2.2–2.4).
4. Restart and run the exercise 2 requests. Then change a price directly in pgAdmin and call `GET /api/movies` again.
5. Run the SQL injection request. What do you get, and why?

**Concepts:** `JdbcTemplate`, `RowMapper`, `query()`, `Optional`.

## Exercise 3: Insert, update, delete (20 min)

**Goal:** change the data in the database from the REST API.

**Tasks:**

1. Implement `save` with `INSERT ... RETURNING id` and `queryForObject()` (TODO 3.1).
2. Implement `update` and `deleteById` with `jdbcTemplate.update()` (TODO 3.2, 3.3).
3. Restart and run the exercise 3 requests. Check the results in pgAdmin with `SELECT * FROM movies ORDER BY id;`.
4. Restart the application and call `GET /api/movies`. Are the changes still there?
5. Why does `PUT /api/movies/99` return 404? Look at `MovieService.update`.

**Concepts:** `INSERT ... RETURNING`, `queryForObject()`, `update()`, affected rows, persistence.

## Exercise 4: JOIN and foreign keys (15 min)

**Goal:** query two related tables and handle a database constraint.

**Tasks:**

1. In `ScreeningRepository`, write the `JOIN` query between `screenings` and `movies` and complete the `RowMapper` (TODO 4.1, 4.2).
2. Restart and run the exercise 4 `GET` requests. Where does `movieTitle` come from?
3. Run `DELETE /api/movies/1`. What status do you get, and what does the console say?
4. Handle `DataIntegrityViolationException` in `GlobalExceptionHandler` and return `409 Conflict` (TODO 4.3). Restart and run the request again.

**Concepts:** `JOIN`, foreign key, `DataIntegrityViolationException`, `409 Conflict`.

## Troubleshooting

- **`Connection refused`:** PostgreSQL is not running, or it does not use port `5432`.
- **`password authentication failed`:** `DB_PASSWORD` is wrong or still `parola_voastra` in the run configuration.
- **`database "cinemadb" does not exist`:** create the database in pgAdmin (setup step 2).
- **`relation "movies" does not exist`:** run `schema.sql` on `cinemadb`, not on the `postgres` database.
- **`UnsupportedOperationException: TODO ...`:** that repository method is not implemented yet.
- **`Port 8080 was already in use`:** stop the other configuration (`JDBC demo` or `Cinema FMI API`) or the application from the previous lab.

---

# Labs 8–10: common setup (PostgreSQL + JPA)

Labs 8, 9 and 10 use **Spring Data JPA** with **Hibernate** and **PostgreSQL** (see the Lab 7 prerequisites for installing PostgreSQL and pgAdmin).

1. In pgAdmin, create one empty database per lab: `cinema_lab8`, `cinema_lab9`, `cinema_lab10` (**Databases → Create → Database**). You do **not** run any SQL script: Hibernate creates the tables from the entities.
2. Open the lab folder in IntelliJ IDEA and wait for the Maven import.
3. In **Run → Edit Configurations → LabN - Cinema FMI**, set `DB_PASSWORD` to your PostgreSQL password (replace `parola_voastra`). If your user is not `postgres`, also add `DB_USERNAME`.
4. Run the configuration. The console shows the SQL generated by Hibernate (`spring.jpa.show-sql=true`) and the `DataLoader` line with the initial data.

**Important:** `spring.jpa.hibernate.ddl-auto=create` drops and recreates the tables at **every start**, and `DataLoader` inserts the initial data again. Every restart resets the data.

---

# Lab 8: JPA and Hibernate (Entities and Relationships)

**Duration:** 70 minutes.

The **Cinema FMI** API now uses **JPA**: instead of writing SQL by hand, as in Lab 7, we describe the tables with annotations on Java classes, and **Hibernate** (the JPA implementation) generates the SQL. We map:

- an **entity**: `@Entity`, `@Table`, `@Id`, `@GeneratedValue`, `@Column`, `@Enumerated`;
- **Many-to-One / One-to-Many**: a movie has many screenings;
- **One-to-One**: a movie has its details, with `cascade`;
- **Many-to-Many**: movies and actors, through a join table.

The code to complete is in the `model` package (`Movie`, `Screening`, `Actor`). Everything else (repositories, `DataLoader`, service, controllers) is complete. Database: `cinema_lab8`. The file `database/queries.sql` contains useful queries for pgAdmin.

## Learning objectives

- Explain what JPA, Hibernate and ORM are: class → table, field → column, object → row.
- Map an entity with `@Entity`, `@Table`, `@Id`, `@GeneratedValue`, `@Column` and `@Enumerated`.
- Map `@ManyToOne` / `@OneToMany` and explain the **owning side** (`@JoinColumn`) and the **inverse side** (`mappedBy`).
- Map `@OneToOne` and explain `cascade`.
- Map `@ManyToMany` with `@JoinTable` and find the join table in the database.
- Read the SQL generated by Hibernate in the console.

## Exercise 1: The Movie entity (15 min)

1. Run the application before changing anything. Read the error in the console.
2. Map `Movie` as an entity on the `movies` table (TODO 1.1) with an id generated by PostgreSQL (TODO 1.2).
3. Map `title` on a mandatory column of at most 40 characters (TODO 1.3).
4. Restart and find `create table movies` in the console. Look at the `genre` column in pgAdmin. What values does it hold?
5. Store the enum as text with `@Enumerated(EnumType.STRING)` (TODO 1.4), restart and compare.

**Concepts:** ORM, `@Entity`, `@Table`, `@Id`, `@GeneratedValue`, `@Column`, `@Enumerated`.

## Exercise 2: Movies and screenings (20 min)

1. In `Screening`, map the `movie` field as `@ManyToOne` with the `movie_id` foreign key (TODO 2.1). Restart: which new column appears in `create table screenings`?
2. Call `GET /api/movies/1/screenings`. Why is the list still empty?
3. In `Movie`, map the inverse side with `@OneToMany(mappedBy = "movie")` (TODO 2.2). Restart and call the request again.
4. In pgAdmin, does the `movies` table have a column for screenings? Why not?

**Concepts:** `@ManyToOne`, `@JoinColumn`, `@OneToMany`, `mappedBy`, owning side, lazy loading.

## Exercise 3: Movie details (15 min)

1. In `Movie`, map `details` as `@OneToOne` with the `details_id` column, **without** cascade (TODO 3.1). Restart and read the error.
2. Add `cascade = CascadeType.ALL` and restart.
3. Call `GET /api/movies/1`, then the `POST` request with details. Check both tables in pgAdmin.

**Concepts:** `@OneToOne`, `cascade`, transient entity.

## Exercise 4: Actors (15 min)

1. In `Movie`, map `actors` as `@ManyToMany` with the `movie_actors` join table (TODO 4.1).
2. Restart and call `GET /api/movies`. Find the `movie_actors` table in pgAdmin and run the `JOIN` query from `database/queries.sql`.
3. **Bonus:** make the relationship bidirectional in `Actor` with `mappedBy` (TODO 4.2) and call `GET /api/actors/1/movies`.

**Concepts:** `@ManyToMany`, `@JoinTable`, join table, unidirectional vs. bidirectional.

---

# Lab 9: Spring Data JPA (Queries and Transactions)

**Duration:** 70 minutes.

The entities from Lab 8 are complete. Today we work in the **repositories** and **services**:

- **derived query methods**: Spring Data writes the query from the method name;
- **`@Query`** with **JPQL** (entities and fields) and with **native SQL** (tables and columns);
- **`@Modifying`** for `UPDATE` queries and **`@Transactional`**;
- **transactions and rollback**: two updates that must succeed together; `REQUIRES_NEW` as a bonus.

The code to complete is in `repository/MovieRepository.java`, `repository/ScreeningRepository.java`, `service/MovieService.java`, `service/ScreeningService.java` and `service/AuditService.java`. Database: `cinema_lab9`.

## Learning objectives

- Explain what Spring Data JPA adds on top of JPA/Hibernate (it is not a JPA provider).
- Write derived query methods: `findBy...`, `LessThanEqual`, `Containing`, `IgnoreCase`, `OrderBy`.
- Write `@Query` with JPQL and with `nativeQuery = true`, and explain the difference.
- Explain why an `UPDATE` query needs `@Modifying` and a transaction.
- Explain the ACID properties and use `@Transactional` on a service method to get a rollback.
- Explain the default propagation (`REQUIRED`) and `REQUIRES_NEW`.

## Exercise 1: Derived query methods (15 min)

1. Run the first requests from `requests.http`. What status do you get?
2. Declare `findByGenre` and `findByPriceLessThanEqualOrderByPriceAsc` in `MovieRepository` (TODO 1.1, 1.2) and call them from `MovieService`.
3. Write the method name for the title search yourself, using `Containing` and `IgnoreCase` (TODO 1.3).
4. Restart and run the requests. Look at the SQL generated for each method in the console.

**Concepts:** derived queries, query keywords, nested properties (`findByMovieId...`).

## Exercise 2: JPQL and native SQL (15 min)

1. Write the JPQL query for the average price of a genre (TODO 2.1).
2. Write the native SQL query for the most expensive movies (TODO 2.2).
3. Restart and run both requests. Compare the JPQL you wrote with the SQL in the console.

**Concepts:** `@Query`, JPQL, `nativeQuery = true`, `@Param`.

## Exercise 3: `@Modifying` and `@Transactional` (15 min)

1. Run `POST /api/screenings/1/reserve?seats=2`. Read the error in the console.
2. Add `@Modifying` to `reserveSeats` and `releaseSeats` (TODO 3.1). Restart and run again. Read the new error.
3. Add `@Transactional` to both methods (TODO 3.2). Restart and run again.
4. Reserve a seat at screening 3. Why do you get 409? What does `reserveSeats` return?

**Concepts:** `@Modifying`, `TransactionRequiredException`, number of updated rows.

## Exercise 4: Transactions and rollback (20 min)

1. Restart. Move 5 seats from screening 1 to screening 3 (which has no free seats). Then check screening 1. How many seats does it have?
2. Add `@Transactional` to `ScreeningService.moveSeats` (TODO 4.1). Restart and repeat.
3. **Bonus:** call `GET /api/audit` after the failed move. Change the propagation of `AuditService.log` to `REQUIRES_NEW` (TODO 4.2), restart and repeat.

**Concepts:** ACID, `@Transactional`, rollback on `RuntimeException`, propagation `REQUIRED` / `REQUIRES_NEW`.

---

# Lab 10: JPA and Spring Data JPA Together (Bookings)

**Duration:** 70 minutes.

A review lab that combines Labs 8 and 9 in one feature, close to what the project asks for: **customers book seats at screenings**. Students map the new entities, write queries over relationships, make the booking transactional and see **dirty checking** in action.

The code to complete is in `model/Booking.java`, `model/Customer.java`, `repository/BookingRepository.java` and `service/BookingService.java`. Database: `cinema_lab10`. The `DataLoader` creates 4 movies, 4 screenings and the customer Ana, who already has a booking of 2 seats at screening 1.

## Learning objectives

- Map an entity with two `@ManyToOne` relationships and an enum.
- Write derived queries that navigate relationships (`findByCustomerEmail...`).
- Write JPQL aggregate queries over several entities (`sum`, implicit joins).
- Combine several repository calls in one `@Transactional` service method and explain the rollback.
- Explain **dirty checking**: changes to a managed entity are saved at commit, without `save()`.
- Return a DTO (`BookingView`) instead of the entity.

## Exercise 1: The Booking entity (15 min)

1. In `Booking`, map `customer` and `screening` as `@ManyToOne` with the `customer_id` and `screening_id` columns (TODO 1.1, 1.2).
2. Store the status as text (TODO 1.3).
3. In `Customer`, map the inverse side `bookings` with `mappedBy` (TODO 1.4).
4. Restart and find `create table bookings` in the console. In pgAdmin, open **Tools → ERD For Database** to see the relationships.

**Concepts:** `@ManyToOne`, `@OneToMany(mappedBy)`, `@Enumerated`, `unique = true`.

## Exercise 2: Queries over relationships (15 min)

1. Declare `findByCustomerEmailOrderByCreatedAtDesc` (TODO 2.1) and call it from `BookingService`.
2. Declare the `countSeats` JPQL query (TODO 2.2).
3. Write the `revenueForMovie` JPQL query yourself (TODO 2.3) and call it from `BookingService`.
4. Restart and run the exercise 2 requests. Look at the joins Hibernate generated in the console.

**Concepts:** property traversal in derived queries, JPQL `sum` / `coalesce`, implicit joins.

## Exercise 3: A transactional booking (20 min)

1. Implement `BookingService.book` following the steps in TODO 3.1, **without** `@Transactional`.
2. Restart and run Ion's booking (3 seats), then Maria's booking (7 seats, above the limit of 6). Then check `GET /api/customers` and `GET /api/screenings`. What is wrong?
3. Add `@Transactional` to `book` (TODO 3.2). Restart and repeat.

**Concepts:** `@Transactional`, atomicity, rollback, business rules in the service.

## Exercise 4: Cancelling a booking and dirty checking (15 min)

1. In `cancel`, set the status to `CANCELLED` **without** calling `save()` (TODO 4.1). Restart and cancel booking 1.
2. Read booking 1 again with `GET /api/bookings/1`. What status does the database have? Cancel it again: what happens to the seats?
3. Add `@Transactional` to `cancel` (TODO 4.2). Restart and repeat. Look at the `update bookings` statement in the console.

**Concepts:** managed vs. detached entities, persistence context, dirty checking.

## Troubleshooting (Labs 8–10)

- **`Not a managed type`:** the class is missing `@Entity` (Lab 8, exercise 1).
- **`password authentication failed`:** `DB_PASSWORD` is wrong or still `parola_voastra`.
- **`database "cinema_labN" does not exist`:** create the empty database in pgAdmin.
- **`UnsupportedOperationException: TODO ...`:** that method is not implemented yet.
- **`Port 8080 was already in use`:** stop the application from the previous lab.

---

# Lab 11: Unit Testing with JUnit 5 and Mockito

**Duration:** 70 minutes.

The application is the **Cinema FMI bookings** API from Lab 10, complete, plus a small `PriceCalculator` class. Today we write **unit tests**, in `src/test/java/ro/example/lab11`:

- the structure of a unit test: **arrange, act, assert** (and teardown);
- JUnit 5: `@Test`, `assertEquals`, `assertThrows`, `@BeforeEach`, `@DisplayName`, `@ParameterizedTest`;
- **Mockito**: `@Mock`, `@InjectMocks`, stubbing with `when(...).thenReturn(...)`, verifying interactions with `verify(...)`, `ArgumentCaptor`.

Unit tests do not start Spring and do not use a database: **you do not need PostgreSQL for this lab**.

## Running the tests

- Click the green arrow next to a test class or a test method, or run the `Lab11 - All tests` configuration.
- From a terminal, in the `lab11` folder: `./mvnw test` (Windows: `mvnw.cmd test`).
- The tests marked `fail("TODO ...")` fail until you write them.

## Learning objectives

- Explain the types of tests (unit, integration, end-to-end) and the benefits of unit tests.
- Write a unit test with the arrange / act / assert structure and use a fixture with `@BeforeEach`.
- Use `assertEquals` (with a tolerance for `double`), `assertThrows` and parameterized tests.
- Replace dependencies with Mockito mocks, stub their return values and verify the interactions.
- Explain what a unit test cannot catch (for example, a missing `@Transactional`) and why integration tests are also needed (Lab 12).

## Exercise 1: The first unit tests (15 min)

1. Read the rules in `service/PriceCalculator` and run the complete example test in `PriceCalculatorTest`.
2. Test the price without any discount (TODO 1.1).
3. Test that 0 seats throws `IllegalArgumentException`, including the message (TODO 1.2).
4. Move the creation of the calculator into a `@BeforeEach` method (TODO 1.3).

**Concepts:** `@Test`, arrange / act / assert, `assertEquals`, `assertThrows`, fixture, `@BeforeEach`.

## Exercise 2: Parameterized tests and a regression (15 min)

1. Complete the parameterized test: one `assertEquals` for every row of the table (TODO 2.1).
2. Run it. Some rows fail. Find the bug in `PriceCalculator` and fix it (TODO 2.2).

**Concepts:** `@ParameterizedTest`, `@CsvSource`, tests as documentation of the expected behaviour, finding regressions.

## Exercise 3: Mocking the dependencies of a service (20 min)

1. In `BookingServiceTest`, add `@ExtendWith(MockitoExtension.class)`, `@Mock` on the repositories and `@InjectMocks` on the service (TODO 3.1). Run the complete example test.
2. Test a booking for a new customer and verify that the customer is saved (TODO 3.2).

**Concepts:** `@Mock`, `@InjectMocks`, `when(...).thenReturn(...)`, `thenAnswer`, `verify(...)`.

## Exercise 4: Error cases and interactions (20 min)

1. No seats left: `NotEnoughSeatsException`, and no booking is saved (TODO 4.1).
2. Unknown screening: `ResourceNotFoundException`, and `reserveSeats` is never called (TODO 4.2).
3. Above the limit of 6 seats: `BookingRuleException` (TODO 4.3).
4. Cancelling a booking that is already cancelled (TODO 4.4).
5. **Bonus:** capture the saved booking with an `ArgumentCaptor` (TODO 4.5).

**Concepts:** `assertThrows`, `verify(..., never())`, `anyLong()`, `anyInt()`, `ArgumentCaptor`.

---

# Lab 12: Integration Testing with Spring Boot

**Duration:** 70 minutes.

The application is the **Cinema FMI bookings** API from Lab 10, complete. Today we only write **tests**, in `src/test/java/ro/example/lab12`:

- **integration tests** with `@SpringBootTest`: the whole Spring context (controllers, services, JPA, database);
- `MockMvc` (`@AutoConfigureMockMvc`), the `MOCK` web environment, and test independence with `@Transactional`;
- a real HTTP server with `webEnvironment = RANDOM_PORT`, to check the rollback done by the service;
- a **test slice** with `@WebMvcTest` and `@MockitoBean`.

**You do not need PostgreSQL for this lab.** `src/test/resources/application.properties` replaces the main configuration during tests, and Spring Boot starts an **H2 in-memory database** (the `h2` test dependency in `pom.xml`). `DataLoader` runs in tests too: 4 movies, 4 screenings and Ana's booking of 2 seats at screening 1 (38 seats left).

## Running the tests

- Click the green arrow next to a test class or a test method, or run the `Lab12 - All tests` configuration.
- From a terminal, in the `lab12` folder: `./mvnw test` (Windows: `mvnw.cmd test`).
- The tests marked `fail("TODO ...")` fail until you write them.

## Learning objectives

- Explain the difference between unit tests and integration tests, and why integration tests use an in-memory database.
- Write integration tests with `@SpringBootTest`, `@AutoConfigureMockMvc` and `MockMvc` (`perform`, `andExpect`, `status()`, `jsonPath()`).
- Explain why tests must be independent and use `@Transactional` to roll back each test.
- Explain the web environments `MOCK`, `RANDOM_PORT`, `DEFINED_PORT` and `NONE`, and when a test-level `@Transactional` does not help.
- Test a slice with `@WebMvcTest`, replacing the service with `@MockitoBean`, and verify interactions with Mockito.

## Exercise 1: The first integration test (15 min)

1. Run `Lab12ApplicationTests`. It passes without PostgreSQL. Why?
2. In `MovieApiIntegrationTest`, add `@SpringBootTest` and `@AutoConfigureMockMvc` (TODO 1.1) and inject `MockMvc` (TODO 1.2). Run the complete example test.
3. Test Ana's bookings (TODO 1.3) and a booking that does not exist (TODO 1.4).

**Concepts:** `@SpringBootTest`, `MockMvc`, `perform`, `andExpect`, `jsonPath`, H2 in-memory database.

## Exercise 2: A full flow and test independence (20 min)

1. In `BookingFlowIntegrationTest`, write `bookingReducesSeats`: a `POST` and then a `GET` to check the seats (TODO 2.1).
2. Run the whole class. Why does `initialSeatsAre38` fail, although nobody changed it?
3. Annotate the class with `@Transactional` (TODO 2.2) and run it again.
4. Test an invalid body (TODO 2.3) and a screening that does not exist (TODO 2.4).

**Concepts:** integration across layers, test isolation, `@Transactional` rollback in tests, `@TestMethodOrder`.

## Exercise 3: A real server with RANDOM_PORT (15 min)

1. In `BookingHttpIntegrationTest`, start a real server on a random port (TODO 3.1). Run the complete test.
2. Test that a booking above the limit returns 409 **and** changes nothing in the database (TODO 3.2).
3. Comment out `@Transactional` on `BookingService.book`, run the test, read the failure, and put the annotation back (TODO 3.3).

**Concepts:** `RANDOM_PORT`, `local.server.port`, real HTTP requests, why a test-level `@Transactional` would hide the service's rollback.

## Exercise 4: A test slice with @WebMvcTest (15 min)

1. In `BookingControllerSliceTest`, load only the web layer with `@WebMvcTest(BookingRestController.class)` (TODO 4.1).
2. Replace `BookingService` with a Mockito mock using `@MockitoBean` (TODO 4.2). Run the complete test: the service is never called.
3. Make the mock throw `NotEnoughSeatsException` and check the 409 response (TODO 4.3).
4. Compare the start-up time and the console output with the `@SpringBootTest` tests.

**Concepts:** test slices, `@WebMvcTest`, `@MockitoBean`, `when(...).thenThrow(...)`, `verify(..., never())`.

---

# Lab 11–12 (one session): Unit and Integration Testing

**Duration:** 70 minutes. Folder: `lab11-12`.

Labs 11 and 12 in a single session, with the most important exercise from each. The application is the **Cinema FMI bookings** API from Lab 10, plus `PriceCalculator`. Students only write tests, in `src/test/java/ro/example/testing`. **PostgreSQL is not needed:** unit tests do not use a database, and integration tests use an H2 in-memory database (`src/test/resources/application.properties`).

The thread of the lab: unit tests are fast and find logic bugs, but they cannot see a missing `@Transactional`; an integration test can.

Run the tests with the green arrows, with the `Lab11-12 - All tests` configuration, or with `./mvnw test` in the `lab11-12` folder.

## Exercise 1: Unit test with JUnit 5 (15 min)

1. In `PriceCalculatorTest`, run the complete example (arrange / act / assert).
2. Complete the parameterized test with one `assertEquals` (TODO 1.1) and run it.
3. Some rows fail: find the bug in `service/PriceCalculator` and fix it (TODO 1.2).
4. **Bonus:** test that 0 seats throws `IllegalArgumentException` (TODO 1.3).

## Exercise 2: Unit test with Mockito (20 min)

1. In `BookingServiceTest`, add `@ExtendWith(MockitoExtension.class)`, `@Mock` on the repositories and `@InjectMocks` on the service (TODO 2.1). Run the complete example.
2. No seats left: check `NotEnoughSeatsException` and that no booking is saved (TODO 2.2).
3. **Bonus:** the limit of 6 seats (TODO 2.3).

## Exercise 3: Integration test with `@SpringBootTest` and `MockMvc` (20 min)

1. In `BookingFlowIntegrationTest`, add `@SpringBootTest`, `@AutoConfigureMockMvc` and inject `MockMvc` (TODO 3.1). Run the complete example.
2. Write the booking flow: `POST`, then `GET` the screening (TODO 3.2).
3. Run the whole class. Why does `initialSeatsAre38` fail? Add `@Transactional` to the class (TODO 3.3).

## Exercise 4: A real server and the service's rollback (15 min)

1. In `BookingHttpIntegrationTest`, use `webEnvironment = RANDOM_PORT` (TODO 4.1).
2. Test that a booking above the limit returns 409 and changes nothing in the database (TODO 4.2).
3. Comment out `@Transactional` on `BookingService.book`. Run this test, then `BookingServiceTest`. Which one notices? Put the annotation back (TODO 4.3).

**Bonus:** `BookingControllerSliceTest` – a `@WebMvcTest` slice with `@MockitoBean` (TODO 5.1).
