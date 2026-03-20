-- 회원 테이블
CREATE TABLE Users (
                       user_id varchar(50) NOT NULL COMMENT '아이디',
                       user_name varchar(50) NOT NULL COMMENT '이름',
                       user_password varchar(200) NOT NULL COMMENT 'mysql password 사용',
                       user_birth varchar(8) NOT NULL COMMENT '생년월일 : 19840503',
                       user_auth varchar(10) NOT NULL COMMENT '권한: ROLE_ADMIN,ROLE_USER',
                       user_point int NOT NULL COMMENT 'default : 1000000',
                       created_at datetime NOT NULL COMMENT '가입 일자',
                       latest_login_at datetime DEFAULT NULL COMMENT '마지막 로그인 일자',
                       PRIMARY KEY (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='회원';

-- 주소 테이블
CREATE TABLE User_Addresses (
                                address_id     INT AUTO_INCREMENT PRIMARY KEY,
                                user_id        VARCHAR(50),
                                address_detail VARCHAR(500) NOT NULL,
                                FOREIGN KEY (user_id) REFERENCES Users(user_id)
);

-- 카테고리 테이블
CREATE TABLE Categories (
                            category_id   INT AUTO_INCREMENT PRIMARY KEY,
                            category_name VARCHAR(50) NOT NULL,
                            sort_order    INT NOT NULL
);

-- 상품 테이블
CREATE TABLE Products (
                          product_id    INT AUTO_INCREMENT PRIMARY KEY,
                          product_name  VARCHAR(200) NOT NULL,
                          product_price INT NOT NULL,
                          product_stock INT NOT NULL,
                          thumb_image   LONGTEXT NOT NULL,
                          detail_image  LONGTEXT NOT NULL,
                          thumb_image_type  VARCHAR(100) NOT NULL,
                          detail_image_type VARCHAR(100) NOT NULL
);

-- 상품-카테고리 매핑 테이블
CREATE TABLE Product_Category (
                                  pc_id       INT AUTO_INCREMENT PRIMARY KEY,
                                  product_id  INT,
                                  category_id INT,
                                  FOREIGN KEY (product_id) REFERENCES Products(product_id),
                                  FOREIGN KEY (category_id) REFERENCES Categories(category_id)
);

-- 주문 테이블
CREATE TABLE Orders (
                        order_id     INT AUTO_INCREMENT PRIMARY KEY,
                        order_number VARCHAR(50) NOT NUll UNIQUE ,
                        order_status VARCHAR(50),
                        user_id      VARCHAR(50),
                        total_amount INT NOT NULL,
                        saved_point INT NOT NULL,
                        ordered_at   DATETIME DEFAULT NOW(),
                        FOREIGN KEY (user_id) REFERENCES Users(user_id)

);

-- 주문 상세 테이블
CREATE TABLE Order_Details (
                               detail_id    INT AUTO_INCREMENT PRIMARY KEY,
                               order_id     INT,
                               product_id   INT,
                               quantity     INT NOT NULL,
                               unit_price   INT NOT NULL,
                               FOREIGN KEY (order_id) REFERENCES Orders(order_id),
                               FOREIGN KEY (product_id) REFERENCES Products(product_id)
);

-- 포인트 내역 테이블
CREATE TABLE Point_History (
                               history_id  INT AUTO_INCREMENT PRIMARY KEY,
                               user_id     VARCHAR(50),
                               amount      INT NOT NULL,
                               description VARCHAR(200) NOT NULL,
                               created_at  DATETIME DEFAULT NOW(),
                               FOREIGN KEY (user_id) REFERENCES Users(user_id)
);

CREATE TABLE Cart (
                      cart_id     INT AUTO_INCREMENT PRIMARY KEY, -- 장바구니 고유 번호 (PK)
                      user_id     VARCHAR(50) NOT NULL,           -- 사용자 아이디
                      created_at  DATETIME DEFAULT CURRENT_TIMESTAMP,

                      UNIQUE KEY uk_user_id (user_id),
                      CONSTRAINT fk_cart_user_id FOREIGN KEY (user_id)
                          REFERENCES Users(user_id) ON DELETE CASCADE
);

CREATE TABLE CartItem (
                          cart_item_id INT AUTO_INCREMENT PRIMARY KEY,
                          cart_id      INT NOT NULL,
                          product_id   INT NOT NULL,
                          quantity     INT NOT NULL DEFAULT 1,
                          created_at   DATETIME DEFAULT CURRENT_TIMESTAMP,
                          updated_at   DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

                          UNIQUE KEY uk_cart_product (cart_id, product_id),

                          CONSTRAINT fk_item_cart_id FOREIGN KEY (cart_id)
                              REFERENCES Cart(cart_id) ON DELETE CASCADE,
                          CONSTRAINT fk_item_product_id FOREIGN KEY (product_id)
                              REFERENCES Products(product_id) ON DELETE CASCADE
);

select * from Users;
select * from Orders where user_id = "user3";
select * from Cart;
select * from CartItem;
select * from Products;
select * from Orders;
SET FOREIGN_KEY_CHECKS = 1;