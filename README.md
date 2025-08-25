# API Gateway

The API Gateway is a crucial component of the PoltLoc architecture, serving as the single entry point for all client requests. It is responsible for routing requests to the appropriate microservices, aggregating responses, and ensuring secure and efficient communication between clients and backend services.

## Key Responsibilities

1. **Request Routing**: The API Gateway routes incoming requests to the appropriate microservices based on the request path and method.

2. **Response Aggregation**: For requests that require data from multiple microservices, the API Gateway aggregates the responses and returns a unified response to the client.

3. **Authentication and Authorization**: The API Gateway handles user authentication and authorization, ensuring that only authorized users can access certain endpoints.

4. **Rate Limiting**: To prevent abuse and ensure fair usage, the API Gateway implements rate limiting for API requests.

5. **Logging and Monitoring**: The API Gateway logs all incoming requests and responses, providing valuable data for monitoring and debugging.

## Implementation Details

- The API Gateway is built using 
    - Spring Cloud Gateway
    - Spring Cloud Netflix Eureka Client
    - Spring Security
    - Zipkin
    - Micrometer
- It communicates with microservices over HTTP/REST.


