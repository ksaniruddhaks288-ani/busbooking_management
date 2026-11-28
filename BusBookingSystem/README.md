# Bus Travel Booking Management System REST API

A Spring Boot REST API project prepared to match the Bus Travel Booking Management System specification in the supplied mini-project document (pages 10–11).

## Requirements
- JDK 17 or later
- Spring Tools Suite / Eclipse with Spring Tools
- MySQL Server 8.x (or compatible)
- Internet connection on the first Maven build to download dependencies

## Import into Spring Tools Suite
1. Extract `BusBookingSystem.zip`.
2. Open Spring Tools Suite.
3. Select **File > Import > Maven > Existing Maven Projects**.
4. Browse to the extracted `BusBookingSystem` folder.
5. Select the `pom.xml` and click **Finish**.
6. Wait for Maven dependencies to finish downloading.

## Configure MySQL
Open `src/main/resources/application.properties` and replace `CHANGE_ME` with your MySQL root password:

`spring.datasource.password=YOUR_MYSQL_PASSWORD`

The URL includes `createDatabaseIfNotExist=true`, so MySQL creates `bus_booking_db` automatically when the configured user has permission. The application creates/updates the `BusBookings` table through JPA.

## Run
Right-click `BusBookingSystemApplication.java` > **Run As > Spring Boot App**.

The API runs at `http://localhost:8080`.

## REST API endpoints

Base path: `/api/v1/bus-bookings`

| Operation | Method | Endpoint |
|---|---|---|
| Add ticket | POST | `/api/v1/bus-bookings` |
| Display all tickets | GET | `/api/v1/bus-bookings` |
| Get ticket by ID | GET | `/api/v1/bus-bookings/{id}` |
| Update ticket | PUT | `/api/v1/bus-bookings/{id}` |
| Cancel ticket | DELETE | `/api/v1/bus-bookings/{id}` |
| Search by route | GET | `/api/v1/bus-bookings/reports/route?source=Mysuru&dest=Bengaluru` |
| Search by date | GET | `/api/v1/bus-bookings/reports/date?travelDate=2027-01-15` |
| Search by passenger | GET | `/api/v1/bus-bookings/reports/passenger?passengerName=Aniruddha` |

## Sample POST / PUT JSON

```json
{
  "passengerName": "Aniruddha",
  "busNumber": "KA01AB1234",
  "source": "Mysuru",
  "destination": "Bengaluru",
  "travelDate": "2027-01-15",
  "seatNumber": 12,
  "ticketFare": 450.00
}
```

Use a travel date that is today or later. Seat numbers must be from 1 to 50. Source and destination must differ. The same seat cannot be booked twice on the same bus for the same travel date.

## Notes
- This is a backend REST API project; it does not include a separate HTML/React frontend because the supplied specification asks for REST API endpoints.
- Use Postman or another REST client to test the endpoints.
- HTTP response codes follow the specification: POST 201, GET/PUT 200, DELETE 204. Validation errors return 400, missing bookings return 404, and duplicate seats return 409.
