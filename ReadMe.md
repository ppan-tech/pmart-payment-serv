
input request - sample for postman testing:
    curl --location 'http://localhost:8080/api/payments/v1/initiate?gateway=stripe' \
    --header 'Content-Type: application/json' \
    --data-raw '{
    "productName": "EarPhone",
    "amount": 1000,
    "currency": "INR",
    "successRedirectUrl": "http://localhost:8080/api/payments/v1/stripeWebhook",
    "description": "EarPhone-description",
    "customerEmail": "punepant@gmail.com",
    "orderId": 12,
    "quantity": 2
    }'

Note:amount should be in cents.

Output sample:
    https://buy.stripe.com/test_5kQ8wR7ZZbtGgaVdMZgEg05
