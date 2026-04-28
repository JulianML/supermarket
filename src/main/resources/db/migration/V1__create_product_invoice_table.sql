CREATE TABLE product_invoice
(
    invoice_id              BIGINT NOT NULL AUTO_INCREMENT,
    branch                  VARCHAR(255),
    city                    VARCHAR(255),
    customer_type           VARCHAR(255),
    gender                  VARCHAR(255),
    product_line            VARCHAR(255),
    unit_price              VARCHAR(255),
    quantity                VARCHAR(255),
    tax5                    VARCHAR(255),
    sales                   VARCHAR(255),
    date                    VARCHAR(255),
    time                    VARCHAR(255),
    payment                 VARCHAR(255),
    cogs                    VARCHAR(255),
    gross_margin_percentage VARCHAR(255),
    gross_income            VARCHAR(255),
    rating                  VARCHAR(255),
    PRIMARY KEY (invoice_id)
);