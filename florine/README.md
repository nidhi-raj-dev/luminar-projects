# Florine - Flower Shop Management System

Florine is a web application for managing a small flower shop. It keeps the flowers, their rates, the stock, the customers, the bills and the payments in one place.

It was built as Mini Project 1 during my Java Full Stack training at Luminar Technolab.


## Features

- Add, edit and delete flowers
- Update flower rates and see the rate history
- Update stock and see the stock history
- Add, edit and delete customers
- Make a bill with many flowers in one go (the rate comes from the latest flower rate, and the stock goes down automatically)
- Pay a bill by cash, UPI or Card
- See the bill history and the payment history


## Technologies

- Java 17
- Spring Boot 4.0.10 (Spring MVC)
- Spring Data JPA (Hibernate)
- JSP and JSTL for the pages
- HTML, CSS and a little JavaScript
- MySQL 8
- Maven
- Tomcat 11
- Spring Tool Suite (STS)

## Screenshots

### Dashboard
![Dashboard](screenshots/index.jpg)

### Flowers
![Flowers](screenshots/flowers.jpg)

### New bill
![New bill](screenshots/new-bill.jpg)

### Bill
![Bill](screenshots/view-bill.jpg)

### Payment history
![Payment history](screenshots/payments.jpg)

## Database

The database is called `florine` and it has 8 tables:

- flowers
- flower_rate_history
- stock_details
- flower_stock_history
- customers
- sales_main_details
- sales_sub_item_details
- payment

## Project structure

- `controller` - handles the web requests
- `service` - business logic (billing, stock, rates)
- `repository` - Spring Data JPA repositories
- `entity` - the 8 table classes
- `src/main/webapp/WEB-INF/jsp` - JSP pages
- `src/main/resources/static` - CSS and images


