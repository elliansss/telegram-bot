-- liquibase formatted sql

-- changeset your-name:1
CREATE TABLE notifications (
    id BIGSERIAL PRIMARY KEY,
    chat_id BIGINT NOT NULL,
    notification_text TEXT NOT NULL,
    notification_date_time TIMESTAMP NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status VARCHAR(20) DEFAULT 'SCHEDULED'
);

-- changeset your-name:2
CREATE INDEX idx_notifications_datetime_status ON notifications (notification_date_time, status);
CREATE INDEX idx_notifications_chat_id ON notifications (chat_id);