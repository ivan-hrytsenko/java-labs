INSERT INTO departments (name, phone) VALUES ('IT', '+380441110001');
INSERT INTO departments (name, phone) VALUES ('Human Resources', '+380441110002');
INSERT INTO departments (name, phone) VALUES ('Finance', NULL);

INSERT INTO employees (last_name, first_name, position, department_id) VALUES ('Shevchenko', 'Taras', 'Developer', 1);
INSERT INTO employees (last_name, first_name, position, department_id) VALUES ('Kovalenko', 'Olena', 'Team Lead', 1);
INSERT INTO employees (last_name, first_name, position, department_id) VALUES ('Bondarenko', 'Andrii', NULL, 1);
INSERT INTO employees (last_name, first_name, position, department_id) VALUES ('Melnyk', 'Iryna', 'Recruiter', 2);
INSERT INTO employees (last_name, first_name, position, department_id) VALUES ('Tkachenko', 'Mykhailo', 'HR Manager', 2);
INSERT INTO employees (last_name, first_name, position, department_id) VALUES ('Kravchenko', 'Natalia', 'Accountant', 3);
INSERT INTO employees (last_name, first_name, position, department_id) VALUES ('Savchenko', 'Volodymyr', NULL, 3);

INSERT INTO tasks (description, employee_id) VALUES ('Fix login bug', 1);
INSERT INTO tasks (description, employee_id) VALUES ('Write unit tests', 1);
INSERT INTO tasks (description, employee_id) VALUES ('Review pull requests', 2);
INSERT INTO tasks (description, employee_id) VALUES ('Update deployment script', 3);
INSERT INTO tasks (description, employee_id) VALUES ('Interview candidates', 4);
INSERT INTO tasks (description, employee_id) VALUES ('Prepare onboarding plan', 5);
INSERT INTO tasks (description, employee_id) VALUES ('Prepare quarterly report', 6);
INSERT INTO tasks (description, employee_id) VALUES ('Check invoices', 6);
INSERT INTO tasks (description, employee_id) VALUES ('Reconcile payments', 7);