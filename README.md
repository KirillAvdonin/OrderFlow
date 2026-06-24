# OrderFlow — Интернет-магазин на Java

Консольное приложение интернет-магазина с чистой архитектурой и полным покрытием тестами (JUnit 5). Проект демонстрирует навыки работы с Java Core, ООП, Collections, Stream API, исключениями, а также написанием тестов.

---

## Стек технологий

- Java 17
- Maven
- JUnit 5
- Git

---

## Архитектура проекта

Проект построен по принципу трёхслойной архитектуры:

Entity (сущности) -> Service (бизнес-логика) -> Storage (хранение данных в памяти)

Слои:

- entity — бизнес-сущности (Product, User, Cart, Order)
- service — бизнес-логика (ProductService, UserService, CartService, OrderService)
- storage — хранение данных в памяти (ProductStorage, UserStorage, CartStorage, OrderStorage)
- exception — кастомные исключения (ProductNotFoundException, UserNotFoundException)
- util — утилитные классы (ValidationUtils)

---

## Запуск проекта

Требования:
- Java 17
- Maven

Инструкция:

1. Клонируйте репозиторий:
   git clone https://github.com/твой_логин/orderflow.git

2. Перейдите в папку проекта:
   cd orderflow

3. Соберите проект:
   mvn clean compile

4. Запустите приложение:
   mvn exec:java -Dexec.mainClass="com.orderflow.Main"

Или запустите Main.java из Intellij IDEA.

---

## Тесты

Проект покрыт тестами на 100% (проверка всех сервисов и хранилищ).

Запуск тестов:
mvn clean test

---

## Планы по развитию

- Миграция на Spring Boot
- REST API вместо консоли
- Подключение PostgreSQL через Spring Data JPA
- Docker-контейнеризация
- Подключение Spring Security + JWT-аутентификация

---

## Автор

Кирилл Авдонин
GitHub: https://github.com/KirillAvdonin
Email: kiruhaavdonin@yandex.ru

---

## Лицензия

Этот проект создан в образовательных целях и не предназначен для коммерческого использования.