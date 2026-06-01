-- MySQL schema for FinOpsPortal
CREATE DATABASE IF NOT EXISTS finops;
USE finops;

CREATE TABLE IF NOT EXISTS banks (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(255) NOT NULL UNIQUE,
  created_at DATETIME NOT NULL,
  updated_at DATETIME,
  created_by VARCHAR(255),
  updated_by VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS roles (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(255) NOT NULL UNIQUE,
  created_at DATETIME NOT NULL,
  updated_at DATETIME,
  created_by VARCHAR(255),
  updated_by VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS users (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(255) NOT NULL UNIQUE,
  display_name VARCHAR(255),
  created_at DATETIME NOT NULL,
  updated_at DATETIME,
  created_by VARCHAR(255),
  updated_by VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS user_roles (
  user_id BIGINT NOT NULL,
  role_id BIGINT NOT NULL,
  PRIMARY KEY (user_id, role_id),
  FOREIGN KEY (user_id) REFERENCES users(id),
  FOREIGN KEY (role_id) REFERENCES roles(id)
);

CREATE TABLE IF NOT EXISTS user_banks (
  user_id BIGINT NOT NULL,
  bank_id BIGINT NOT NULL,
  PRIMARY KEY (user_id, bank_id),
  FOREIGN KEY (user_id) REFERENCES users(id),
  FOREIGN KEY (bank_id) REFERENCES banks(id)
);

CREATE TABLE IF NOT EXISTS incidents (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  incident_id VARCHAR(255) NOT NULL,
  title VARCHAR(512),
  description TEXT,
  severity VARCHAR(10),
  status VARCHAR(50),
  created_date DATETIME,
  bank_id BIGINT,
  created_at DATETIME NOT NULL,
  updated_at DATETIME,
  created_by VARCHAR(255),
  updated_by VARCHAR(255),
  FOREIGN KEY (bank_id) REFERENCES banks(id)
);

CREATE INDEX idx_incident_severity ON incidents(severity);
CREATE INDEX idx_incident_status ON incidents(status);
CREATE INDEX idx_incident_bank ON incidents(bank_id);

CREATE TABLE IF NOT EXISTS releases (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  release_id VARCHAR(255),
  application_name VARCHAR(255),
  version VARCHAR(255),
  deployment_date DATETIME,
  status VARCHAR(50),
  bank_id BIGINT,
  created_at DATETIME NOT NULL,
  updated_at DATETIME,
  created_by VARCHAR(255),
  updated_by VARCHAR(255),
  FOREIGN KEY (bank_id) REFERENCES banks(id)
);

CREATE TABLE IF NOT EXISTS dr_reports (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  drill_id VARCHAR(255),
  system_name VARCHAR(255),
  test_date DATETIME,
  rto VARCHAR(255),
  result VARCHAR(50),
  observations TEXT,
  bank_id BIGINT,
  created_at DATETIME NOT NULL,
  updated_at DATETIME,
  created_by VARCHAR(255),
  updated_by VARCHAR(255),
  FOREIGN KEY (bank_id) REFERENCES banks(id)
);

CREATE TABLE IF NOT EXISTS sla_reports (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  service_name VARCHAR(255),
  sla_target VARCHAR(255),
  actual_performance VARCHAR(255),
  breach BOOLEAN,
  month VARCHAR(50),
  bank_id BIGINT,
  created_at DATETIME NOT NULL,
  updated_at DATETIME,
  created_by VARCHAR(255),
  updated_by VARCHAR(255),
  FOREIGN KEY (bank_id) REFERENCES banks(id)
);
