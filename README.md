# AulaPublisher

Projeto educacional (IFAL) demonstrando o uso de **RabbitMQ** como message broker com Java. O publisher envia mensagens para uma fila, servindo como base para o padrão produtor/consumidor.

## Tecnologias

- Java 17+
- Gradle
- RabbitMQ 3.7 (via Docker)
- amqp-client 5.20
- Jackson 2.17
- SLF4J 2.0

## Pré-requisitos

- JDK 17+
- Docker e Docker Compose

## Como executar

### 1. Subir o RabbitMQ

```bash
docker-compose up -d
```

O painel de gerenciamento fica disponível em `http://localhost:15672` (usuário: `guest`, senha: `guest`).

### 2. Compilar e rodar o publisher

```bash
./gradlew run
```

A aplicação publica a mensagem `Hello World!` na fila `send-email`.

## Estrutura

```
src/main/java/br/edu/ifal/
└── Main.java   # Publisher: conecta ao RabbitMQ e envia mensagem para a fila
```
