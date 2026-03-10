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
                                PRIMARY KEY (address_id)
                                FOREIGN KEY (user_id) REFERENCES Users(user_id)
);

-- 카테고리 테이블
CREATE TABLE Categories (
                            category_id   INT AUTO_INCREMENT PRIMARY KEY,
                            category_name VARCHAR(50) NOT NULL,
                            PRIMARY KEY (category_id)
);

-- 상품 테이블
CREATE TABLE Products (
                          product_id    INT AUTO_INCREMENT PRIMARY KEY,
                          product_name  VARCHAR(200) NOT NULL,
                          product_price INT NOT NULL,
                          product_stock INT NOT NULL,
                          thumb_image   VARCHAR(500) NULL,
                          detail_image  VARCHAR(500) NULL,
                          PRIMARY KEY (product_id)
);

-- 상품-카테고리 매핑 테이블
CREATE TABLE Product_Category (
                                  pc_id       INT AUTO_INCREMENT PRIMARY KEY,
                                  product_id  INT,
                                  category_id INT,
                                  PRIMARY KEY (pc_id)
                                  FOREIGN KEY (product_id) REFERENCES Products(product_id),
                                  FOREIGN KEY (category_id) REFERENCES Categories(category_id)
);

-- 주문 테이블
CREATE TABLE Orders (
                        order_id     INT AUTO_INCREMENT PRIMARY KEY,
                        user_id      VARCHAR(50),
                        total_amount INT NOT NULL,
                        ordered_at   DATETIME DEFAULT NOW(),
                        PRIMARY KEY (order_id)
                        FOREIGN KEY (user_id) REFERENCES Users(user_id)
);

-- 주문 상세 테이블
CREATE TABLE Order_Details (
                               detail_id    INT AUTO_INCREMENT PRIMARY KEY,
                               order_id     INT,
                               product_id   INT,
                               quantity     INT NOT NULL,
                               unit_price   INT NOT NULL,
                               PRIMARY KEY (detail_id)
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
                               PRIMARY KEY(history_id)
                               FOREIGN KEY (user_id) REFERENCES Users(user_id)
);