-- Script de creation de la base de donnees MailBox

CREATE DATABASE IF NOT EXISTS mailbox_db;
USE mailbox_db;

-- Table pour les mails entrants
CREATE TABLE IF NOT EXISTS inbox (
    id INT AUTO_INCREMENT PRIMARY KEY,
    sender VARCHAR(255) NOT NULL,
    subject VARCHAR(255) NOT NULL,
    content LONGTEXT,
    received_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    label VARCHAR(100)
);

-- Table pour les mails sortants
CREATE TABLE IF NOT EXISTS outbox (
    id INT AUTO_INCREMENT PRIMARY KEY,
    recipient VARCHAR(255) NOT NULL,
    subject VARCHAR(255) NOT NULL,
    content LONGTEXT,
    sent_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    label VARCHAR(100)
);

-- Table pour les dossiers auto-crees (Trigger)
CREATE TABLE IF NOT EXISTS folders (
    id INT AUTO_INCREMENT PRIMARY KEY,
    mail_id INT,
    mail_type VARCHAR(10),
    folder_name VARCHAR(255),
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (mail_id) REFERENCES inbox(id) ON DELETE CASCADE
);

-- Index pour optimiser les recherches
CREATE INDEX idx_label_inbox ON inbox(label);
CREATE INDEX idx_label_outbox ON outbox(label);
CREATE INDEX idx_sender ON inbox(sender);
CREATE INDEX idx_recipient ON outbox(recipient);
