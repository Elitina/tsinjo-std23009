CREATE TABLE payments (
                          id VARCHAR(255) PRIMARY KEY,
                          amount DECIMAL(10,2) NOT NULL,
                          date TIMESTAMP NOT NULL,
                          method VARCHAR(50) NOT NULL,
                          status VARCHAR(20) NOT NULL DEFAULT 'VERIFYING'
);

CREATE TABLE donors (
                        id BIGSERIAL PRIMARY KEY,
                        email VARCHAR(255) NOT NULL,
                        full_name VARCHAR(255) NOT NULL
);

CREATE TABLE beneficiaries (
                               id BIGSERIAL PRIMARY KEY,
                               email VARCHAR(255) NOT NULL,
                               full_name VARCHAR(255) NOT NULL
);

CREATE TABLE donations (
                           id BIGSERIAL PRIMARY KEY,
                           donor_id BIGINT REFERENCES donors(id),
                           payment_id VARCHAR(255) REFERENCES payments(id),
                           created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE helps (
                       id BIGSERIAL PRIMARY KEY,
                       beneficiary_id BIGINT REFERENCES beneficiaries(id),
                       payment_id VARCHAR(255) REFERENCES payments(id),
                       accident_description TEXT NOT NULL,
                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);