# Sprint 2 - Selenium Testing (MovieBookingAutomation)

College mini project built using Selenium WebDriver, Java, Maven and TestNG in Eclipse IDE.
I created a local movie ticket booking page (`index.html`) with 2 intentional bugs so the test suite can run offline and capture both passed and failed results.

## Project Files
- `index.html` - local CineBook movie booking page
- `pom.xml` - Selenium 4.39.0 and TestNG 7.11.0 dependencies
- `src/test/java/com/movie/tests/` - BaseTest and 5 test classes
- `src/test/resources/testng.xml` - TestNG suite file
- `test-output/emailable-report.html` - TestNG HTML report
- `Movie_Booking_Report.xlsx` - Test Scenarios and Bug Report sheets

## Execution Result
Ran all 10 test cases through `testng.xml`:
- Passed: 8
- Failed: 2
- Skipped: 0
- Total time: 16,379 ms

Excel Report: [Movie_Booking_Report.xlsx](Movie_Booking_Report.xlsx) (open the file and click Download to view in Excel).

## Bugs Found
- **MOVIE-001:** Booking gets confirmed even when Name, Email and Phone are empty (`BookingFormTest.verifyEmptyMandatoryFields`).
- **MOVIE-002:** Promo code `SAVE50` subtracts Rs. 10 instead of Rs. 50, showing 390 instead of 350 (`BookingFormTest.verifyPromoCodeDiscount`).

## Output Screenshots

Dummy Website:
![Website](screenshots/website.png)

Eclipse Console Output:
![Console](screenshots/console-output.png)

TestNG Report Summary:
![Summary](screenshots/report-summary.png)

Failed Test Details:
![Errors](screenshots/report-errors.png)

## How to Run
1. Import the project in Eclipse as an Existing Maven Project.
2. Right click the project -> Maven -> Update Project.
3. Right click `src/test/resources/testng.xml` -> Run As -> TestNG Suite.
