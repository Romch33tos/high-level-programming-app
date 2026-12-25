CREATE TABLE users (
  login VARCHAR(50) NOT NULL,
  salt_hex VARCHAR(128) NOT NULL,
  password_hash_hex VARCHAR(128) NOT NULL,
  CONSTRAINT pk_users PRIMARY KEY (login)
);

CREATE TABLE resources (
  id INT AUTO_INCREMENT NOT NULL,
  name VARCHAR(50) NOT NULL,
  parent_path VARCHAR(255) NOT NULL,
  max_volume INT NOT NULL,
  CONSTRAINT pk_resources PRIMARY KEY (id)
);

CREATE TABLE access_rules (
  id INT AUTO_INCREMENT NOT NULL,
  login VARCHAR(50) NOT NULL,
  resource_path VARCHAR(255) NOT NULL,
  can_read BOOLEAN NOT NULL DEFAULT FALSE,
  can_write BOOLEAN NOT NULL DEFAULT FALSE,
  can_execute BOOLEAN NOT NULL DEFAULT FALSE,
  CONSTRAINT pk_access_rules PRIMARY KEY (id)
);
