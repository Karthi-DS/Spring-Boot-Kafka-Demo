# Spring Boot Kafka – Producer & Consumer

A hands-on project demonstrating asynchronous message communication between Spring Boot applications using Apache Kafka. The producer publishes Java objects as JSON messages, while the consumer subscribes to Kafka topics and deserializes messages back into Java objects.

## Tech Stack

- Java 25
- Spring Boot 4.2.1
- Spring Kafka 4.2.1
- Apache Kafka
- Jackson 3
- Maven
- Docker

## Architecture

```text
                 HTTP Client (Postman)
                          |
                          v
                 Producer Application
                          |
                     REST Controller
                          |
                     Kafka Service
                          |
                     KafkaTemplate
                          |
                  JacksonJsonSerializer
                          |
                          v
                    Apache Kafka
                          |
                     product-topic
                          |
                          v
                  JacksonJsonDeserializer
                          |
                    Consumer Listener
                          |
                  Consumer Application
                          |
                    Process Message
```

## Project Structure

```text
kafka-project/
│
├── producer/
│   ├── src/main/java/
│   │   └── com/karthi/producer/
│   │       ├── controller/
│   │       ├── service/
│   │       ├── model/
│   │       └── ProducerApplication.java
│   └── src/main/resources/
│       └── application.yml
│
├── consumer/
│   ├── src/main/java/
│   │   └── com/karthi/consumer/
│   │       ├── controller/
│   │       ├── service/
│   │       ├── model/
│   │       └── ConsumerApplication.java
│   └── src/main/resources/
│       └── application.yml
│
└── README.md
```

## Prerequisites

- Java 25
- Maven
- Docker Desktop
- Apache Kafka running locally on port `9092`

## Start Kafka

Start your Kafka Docker container with port `9092` exposed.

Verify the container:

```bash
docker ps
```

Both Spring Boot applications connect to Kafka through:

```text
localhost:9092
```

## Producer Configuration

`producer/src/main/resources/application.yml`

```yaml
server:
  port: 8081

spring:
  kafka:
    bootstrap-servers: localhost:9092
    producer:
      key-serializer: org.apache.kafka.common.serialization.StringSerializer
      value-serializer: org.springframework.kafka.support.serializer.JacksonJsonSerializer
```

### Producer Responsibilities

1. Accept product details through a REST API.
2. Convert incoming JSON into a Java `Product` object.
3. Publish the object using `KafkaTemplate`.
4. Serialize the Java object into JSON.
5. Send the message to the `product-topic` topic.

## Consumer Configuration

`consumer/src/main/resources/application.yml`

```yaml
server:
  port: 8082

spring:
  kafka:
    bootstrap-servers: localhost:9092
    consumer:
      group-id: product-group
      auto-offset-reset: earliest
      key-deserializer: org.apache.kafka.common.serialization.StringDeserializer
      value-deserializer: org.springframework.kafka.support.serializer.JacksonJsonDeserializer
      properties:
        "[spring.json.value.default.type]": com.karthi.consumer.model.Product
        "[spring.json.trusted.packages]": "*"
```

Replace the default type with the actual fully qualified package of your consumer's `Product` class.

### Consumer Responsibilities

1. Subscribe to the `product-topic` topic.
2. Receive JSON messages from Kafka.
3. Deserialize JSON into a Java `Product` object.
4. Process the received object using a Kafka listener.

## Test the Producer

Start the producer application and send a POST request using Postman.

**Endpoint**

```http
POST http://localhost:8081/kafka/
```

**Request Body**

```json
{
  "id": 1,
  "name": "Laptop",
  "price": 55000
}
```

The producer publishes this object to Kafka as a JSON message.

## Run the Consumer

Start the consumer application.

The listener subscribes to `product-topic` and receives the published product.

Example listener:

```java
@KafkaListener(topics = "product-topic", groupId = "product-group")
public void consume(Product product) {
    System.out.println("Received: " + product);
}
```

## Key Kafka Concepts

| Concept | Description |
|---|---|
| Producer | Publishes messages to Kafka |
| Consumer | Reads messages from Kafka |
| Broker | Kafka server that stores and serves messages |
| Topic | Logical channel for messages |
| Partition | Divides a topic for scalability |
| Consumer Group | Coordinates consumers reading a topic |
| Serializer | Converts Java objects into bytes |
| Deserializer | Converts bytes into Java objects |
| Offset | Identifies a message's position in a partition |

## Important Notes

- Start Kafka before running either Spring Boot application.
- Producer and consumer must use the same topic name.
- Producer and consumer model fields should have compatible names and data types.
- Jackson serialization and deserialization must be compatible.
- The consumer's default type must point to its actual `Product` class.
- The `product-topic` topic must exist, or Kafka topic auto-creation must be enabled.
- Multiple consumers in the same consumer group share partition assignments.

