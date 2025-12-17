CREATE TABLE destination (
                             id BIGINT PRIMARY KEY AUTO_INCREMENT,
                             name VARCHAR(100),
                             category VARCHAR(50),
                             description VARCHAR(255),
                             image_url VARCHAR(255),
                             ticket_price DOUBLE,
                             food_cost DOUBLE,
                             travel_cost DOUBLE
);
