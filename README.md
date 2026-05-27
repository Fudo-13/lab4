\# Лабораторная работа № 3



\## Цель работы



Цель работы — добавить в приложение сохранение данных в базу данных H2 и выполнить SQL-запрос через JDBC-инструменты Spring.



\## Что было сделано



В проект была подключена встроенная база данных H2. Для создания таблиц добавлен SQL-скрипт `schema.sql`. При запуске приложения Spring создает таблицы `CATEGORIES` и `PRODUCTS`.



Данные о товарах берутся из файла `products.csv`, данные о категориях добавлены через `ConcreteCategoryProvider`. Новый класс `DataBaseRenderer` сохраняет категории и товары в базу данных. Затем класс `CategoryRequest` выполняет SQL-запрос и выводит в консоль категории, где количество товаров больше одного.



\## Основные классы



\- `Product` — модель товара.

\- `Category` — модель категории.

\- `ProductProvider` — интерфейс для получения товаров.

\- `CategoryProvider` — интерфейс для получения категорий.

\- `ConcreteProductProvider` — получает товары из CSV-файла.

\- `ConcreteCategoryProvider` — предоставляет список категорий.

\- `DataBaseRenderer` — сохраняет данные в базу H2.

\- `CategoryRequest` — выполняет SQL-запрос к базе.

\- `AppConfig` — настраивает Spring, H2 и `JdbcTemplate`.



\## SQL-запрос



```sql

SELECT c.name, COUNT(p.product\_id) AS total

FROM CATEGORIES c

JOIN PRODUCTS p

ON c.category\_id = p.category\_id

GROUP BY c.category\_id, c.name

HAVING COUNT(p.product\_id) > 1;

