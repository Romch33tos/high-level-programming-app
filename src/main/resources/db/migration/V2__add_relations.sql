ALTER TABLE access_rules
  ADD CONSTRAINT fk_access_rules_user
  FOREIGN KEY (login) REFERENCES users(login) ON DELETE CASCADE;

CREATE INDEX idx_resources_parent_path ON resources(parent_path);

CREATE INDEX idx_access_rules_login ON access_rules(login);

CREATE INDEX idx_access_rules_login_resource_path ON access_rules(login, resource_path);
