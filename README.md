# Online Jewellery Booking System (MySQL + Swing)

## Overview
This is a Java Swing desktop application that demonstrates a simple jewellery booking system using MySQL for persistent storage.
It includes Login/Register, Product listing with images, Place Order, and View Orders.

## Setup
1. Install Java (JDK 8+).
2. Install MySQL (or use XAMPP) and run the server.
3. Create the database and tables:
   - Run `sql/init_db.sql` in your MySQL client (e.g., MySQL Workbench or phpMyAdmin).
4. Update DB credentials in `src/util/DBUtil.java` if needed.
5. Add MySQL JDBC driver to your project (download `mysql-connector-java` and add to Project Structure -> Libraries).
6. Open the project in IntelliJ and run `Main.java`.

## Demo
- Register a new user or use DB to insert a user.
- Products include sample image paths pointing to `src/images/`.
