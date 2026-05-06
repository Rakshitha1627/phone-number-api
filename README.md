# Phone Number API

REST API for Telecom operator to manage customer phone numbers.

## API Endpoints
- `GET /api/phone-numbers` - Get all phone numbers
- `GET /api/customers/{customerId}/phone-numbers` - Get phone numbers of a customer
- `POST /api/phone-numbers/{number}/activate` - Activate a phone number

## Run Application
./mvnw spring-boot:run