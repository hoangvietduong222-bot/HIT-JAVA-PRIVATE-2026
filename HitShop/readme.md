# HitShop — BTVN Buổi 07 (Maven & JDBC)

## 1. Khởi tạo Database, Bảng, Dữ liệu mẫu và Tài khoản MySQL

Chạy các câu lệnh SQL sau bằng tài khoản quản trị (`root`):

```sql
CREATE DATABASE IF NOT EXISTS shop_db CHARACTER SET utf8mb4;
USE shop_db;

CREATE TABLE IF NOT EXISTS customers (
    id VARCHAR(20) PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    phone VARCHAR(30) NOT NULL
);

CREATE TABLE IF NOT EXISTS products (
    id VARCHAR(20) PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    price DECIMAL(12, 2) NOT NULL CHECK (price > 0),
    stock INT NOT NULL CHECK (stock >= 0),
    type VARCHAR(20) NOT NULL CHECK (type IN ('GENERAL', 'BOOK', 'CAKE')),
    author VARCHAR(150),
    brand VARCHAR(150)
);

CREATE TABLE IF NOT EXISTS orders (
    id VARCHAR(20) PRIMARY KEY,
    customer_id VARCHAR(20) NOT NULL,
    product_id VARCHAR(20) NOT NULL,
    quantity INT NOT NULL CHECK (quantity > 0),
    FOREIGN KEY (customer_id) REFERENCES customers(id),
    FOREIGN KEY (product_id) REFERENCES products(id)
);

INSERT INTO customers (id, name, phone) VALUES
('C01', 'Linh Nguyễn', '0900000001'),
('C02', 'An', '0900000002');

INSERT INTO products (id, name, price, stock, type, author, brand) VALUES
('P01', 'Áo thun', 150000, 20, 'GENERAL', NULL, NULL),
('P02', 'Bình nước', 50000, 10, 'GENERAL', NULL, NULL);

CREATE USER IF NOT EXISTS 'java_student'@'localhost'
IDENTIFIED BY 'JavaDemo_2026!Local';

GRANT SELECT, INSERT, UPDATE, DELETE ON shop_db.*
TO 'java_student'@'localhost';
```

## 2. Cấu hình kết nối

Kiểm tra thông tin kết nối trong file `src/main/resources/application.properties`:

```properties
db.url=jdbc:mysql://localhost:3306/shop_db
db.username=java_student
db.password=JavaDemo_2026!Local
```

Nếu sử dụng cổng hoặc tài khoản MySQL khác, cập nhật lại giá trị tương ứng trong file trên.

## 3. Hướng dẫn chạy project bằng Maven

Mở terminal tại thư mục gốc `HitShop/` (chứa file `pom.xml`) và chạy:

```powershell
mvn compile
mvn exec:java
```

Hoặc mở `HitShop/pom.xml` bằng IntelliJ IDEA dưới dạng Maven project, chọn **Reload All Maven Projects** rồi chạy class `HitShop`.
