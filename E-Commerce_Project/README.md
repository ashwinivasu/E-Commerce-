# E-Commerce API

A small Spring Boot e-commerce app with a storefront for browsing products, maintaining a cart, and completing a simulated payment. It uses Spring Data JPA/Hibernate with an in-memory H2 database and seeds six sample products at startup. Prices are shown in Indian rupees (INR).

## Run

Requires Java 17+ and Maven 3.6.3+.

```bash
mvn spring-boot:run
```

The storefront is available at `http://localhost:8080`. The REST API listens under `/api`. The H2 console is available at `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:ecommerce`, user `sa`, blank password).

## REST endpoints

| Method | Endpoint | Description |
| --- | --- | --- |
| GET | `/api/products` | List catalog |
| GET | `/api/products/{id}` | Get one product |
| GET | `/api/orders/{id}` | Get a completed order |
| GET | `/api/cart/{cartId}` | View a cart |
| POST | `/api/cart/{cartId}/items` | Add quantity: `{"productId":1,"quantity":2}` |
| DELETE | `/api/cart/{cartId}/items/{productId}` | Remove a product from a cart |
| POST | `/api/cart/{cartId}/checkout` | Simulate payment: `{"paymentApproved":true}` |

Use any string as `cartId` (for example `demo-cart`). A declined simulation uses `{"paymentApproved":false}`. Successful checkout creates a paid order snapshot, reduces stock, and empties the cart. This demo does not connect to a real payment provider or implement accounts/authentication.

## Example flow

```bash
curl http://localhost:8080/api/products
curl -X POST http://localhost:8080/api/cart/demo-cart/items -H "Content-Type: application/json" -d '{"productId":1,"quantity":1}'
curl -X POST http://localhost:8080/api/cart/demo-cart/checkout -H "Content-Type: application/json" -d '{"paymentApproved":true}'
```
