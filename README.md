# Лабораторная работа 4

## Тема

Технологии работы с базами данных. JPA. Spring Data.

## Описание

В лабораторной работе выполнен переход с Spring JDBC на JPA, Hibernate и Spring Data.

Приложение работает с базой данных H2. Для подключения используется HikariCP. Таблицы создаются автоматически на основе JPA-сущностей.

В проекте реализованы сущности для зоомагазина:

- категории;
- товары;
- покупатели;
- заказы;
- состав заказа.

Также добавлены репозитории Spring Data JPA и сервис для создания заказа.

## Структура проекта

```text
ru.bsuedu.cad.lab
├── app
│   ├── App.java
│   └── AppConfig.java
├── entity
│   ├── Category.java
│   ├── Product.java
│   ├── Customer.java
│   ├── Order.java
│   └── OrderDetail.java
├── repository
│   ├── CategoryRepository.java
│   ├── ProductRepository.java
│   ├── CustomerRepository.java
│   ├── OrderRepository.java
│   └── OrderDetailRepository.java
└── service
    └── OrderService.java
```

## Использованные технологии

```text
Java 17
Gradle
Spring Context
Spring Data JPA
Hibernate
H2 Database
HikariCP
```

## UML-диаграмма классов

```mermaid
classDiagram
    Category "1" --> "*" Product
    Customer "1" --> "*" Order
    Order "1" --> "*" OrderDetail
    Product "1" --> "*" OrderDetail

    OrderService --> OrderRepository
    OrderService --> CustomerRepository
    OrderService --> ProductRepository

    CategoryRepository --> Category
    ProductRepository --> Product
    CustomerRepository --> Customer
    OrderRepository --> Order
    OrderDetailRepository --> OrderDetail

    class Category {
        Integer categoryId
        String name
        String description
    }

    class Product {
        Integer productId
        String name
        String description
        BigDecimal price
        Integer stockQuantity
        String imageUrl
        LocalDateTime createdAt
        LocalDateTime updatedAt
    }

    class Customer {
        Integer customerId
        String name
        String email
        String phone
        String address
    }

    class Order {
        Integer orderId
        LocalDateTime orderDate
        BigDecimal totalPrice
        String status
        String shippingAddress
    }

    class OrderDetail {
        Integer orderDetailId
        Integer quantity
        BigDecimal price
    }

    class OrderService {
        createOrder()
        findAllOrders()
    }

    class CategoryRepository
    class ProductRepository
    class CustomerRepository
    class OrderRepository
    class OrderDetailRepository
```

## Работа приложения

При запуске приложение:

1. создает тестовую категорию;
2. создает товар;
3. создает покупателя;
4. оформляет заказ;
5. сохраняет заказ в базе данных;
6. выводит созданный заказ в консоль.

Создание заказа выполняется в сервисе `OrderService` в рамках транзакции.

## Запуск

```bash
./gradlew run
```

Для Windows:

```bash
.\gradlew.bat run
```

## Пример результата

```text
Создан заказ: 1
Сумма заказа: 2400.00
Статус заказа: CREATED
Список заказов из базы:
Заказ №1, сумма: 2400.00, статус: CREATED
```

## Вывод

В ходе работы приложение было переведено на JPA и Spring Data.  
Была реализована слоистая структура проекта, добавлены JPA-сущности, репозитории и сервис для создания заказа.  
Работа с базой данных выполняется через Hibernate, схема создается автоматически.