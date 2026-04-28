CREATE TABLE sub_categories
(
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    name       VARCHAR(150) NOT NULL UNIQUE,
    created_at TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE products
(
    id                  BIGINT AUTO_INCREMENT PRIMARY KEY,
    sub_category_id     BIGINT         NOT NULL,

    title               VARCHAR(500)   NOT NULL,
    price               DECIMAL(10, 2) NOT NULL,
    discount            DECIMAL(5, 2) NULL,
    rating              DECIMAL(3, 2) NULL,
    review_count        INT NULL,
    currency            VARCHAR(3)     NOT NULL,

    feature             TEXT NULL,
    product_description TEXT NULL,

    created_at          TIMESTAMP      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at          TIMESTAMP NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_products_sub_category
        FOREIGN KEY (sub_category_id)
            REFERENCES sub_categories (id),

    CONSTRAINT chk_products_price
        CHECK (price >= 0),

    CONSTRAINT chk_products_discount
        CHECK (discount IS NULL OR discount >= 0),

    CONSTRAINT chk_products_rating
        CHECK (rating IS NULL OR rating >= 0 AND rating <= 5),

    CONSTRAINT chk_products_review_count
        CHECK (review_count IS NULL OR review_count >= 0)
);

CREATE INDEX idx_products_sub_category_id ON products (sub_category_id);
CREATE INDEX idx_products_title ON products (title);
CREATE INDEX idx_products_rating ON products (rating);