# Books API

Java 17 REST API (JDK HTTP server, in-memory data) with JUnit 5 and a JaCoCo coverage gate.

| Method | Path | Action |
|---|---|---|
| GET | `/books?author=` | list or search |
| POST | `/books` | add (form fields `title`, `author`) |
| GET, DELETE | `/books/{id}` | read, delete |
| POST | `/books/{id}/borrow`, `/books/{id}/return` | borrow, return |

## Run
    mvn verify     # tests, report in target/site/jacoco/index.html, fails below 70% line or branch coverage
    mvn compile && java -cp target/classes com.example.books.BooksApi

## Coverage results
| | Tests | Branches | Lines | 70% gate |
|---|---|---|---|---|
| Before (one happy-path test) | 1 | 7.9% (6/76) | 14.9% (17/114) | fails |
| After | 14 | 93.4% (71/76) | 98.2% (112/114) | passes |

The "before" state is a deliberately minimal starting test (`BookServiceTest`).

## Untested branches found in the first report, and the tests added
| Area | Untested | Test |
|---|---|---|
| `BookService.add` | missing or blank title and author | `blankFieldsAreRejected` |
| `BookService.search` | null, blank, matching and non-matching author | `searchFiltersByAuthor` |
| borrow and return | unknown id, already borrowed, not borrowed | `borrowAndReturnRules` |
| `BookService.delete` | unknown id, borrowed book, success | `deleteRules` |
| `BooksApi` | all routes, 400/404/405/409/413, JSON escaping | `BooksApiTest` |

Five branches in `BooksApi` remain partly covered (lines 62, 81, 87, 89, 103).

## Reports
`reports/before/index.html` and `reports/after/index.html` are the JaCoCo HTML reports.
They were generated with JDK 21, the JUnit console launcher and JaCoCo's Ant tasks using the same 70% rules.
`*-threshold.txt` shows the gate failing and then passing.

SonarQube setup: see `sonar/README.md`.
