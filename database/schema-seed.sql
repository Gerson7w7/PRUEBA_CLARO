-- Datos de ejemplo para el esquema de gestion de proyectos.
-- Incluye 3 tipos de recurso, 5 recursos y 5 proyectos.

-- Tipos de recurso
insert into type_resources (id, name) values (1, 'Programador');
insert into type_resources (id, name) values (2, 'UI');
insert into type_resources (id, name) values (3, 'QA');

-- Recursos de equipo
insert into team_resources (id, name, available, type_resource_id)
values (1, 'Ana Backend', 1, 1);
insert into team_resources (id, name, available, type_resource_id)
values (2, 'Luis Frontend', 1, 2);
insert into team_resources (id, name, available, type_resource_id)
values (3, 'Maria Tester', 1, 3);
insert into team_resources (id, name, available, type_resource_id)
values (4, 'Carlos Fullstack', 1, 1);
insert into team_resources (id, name, available, type_resource_id)
values (5, 'Sofia UX', 0, 2);

-- Proyectos
insert into projects (id, name, description, start_date, estimated_end_date)
values (1, 'Portal Clientes', 'Redisenio del portal para clientes corporativos.', date '2026-04-01', date '2026-07-15');
insert into projects (id, name, description, start_date, estimated_end_date)
values (2, 'App Inventario', 'Aplicacion interna para control de inventario.', date '2026-04-10', date '2026-08-01');
insert into projects (id, name, description, start_date, estimated_end_date)
values (3, 'Modulo Facturacion', 'Automatizacion del flujo de facturacion.', date '2026-05-01', date '2026-09-30');
insert into projects (id, name, description, start_date, estimated_end_date)
values (4, 'Dashboard BI', 'Paneles ejecutivos y metricas operativas.', date '2026-04-20', date '2026-10-15');
insert into projects (id, name, description, start_date, estimated_end_date)
values (5, 'Migracion Legacy', 'Migracion de servicios legacy a arquitectura moderna.', date '2026-03-15', date '2026-12-20');

-- Asignaciones proyecto-recurso
insert into project_resources (project_id, resource_id) values (1, 1);
insert into project_resources (project_id, resource_id) values (1, 2);
insert into project_resources (project_id, resource_id) values (2, 4);
insert into project_resources (project_id, resource_id) values (2, 3);
insert into project_resources (project_id, resource_id) values (3, 1);
insert into project_resources (project_id, resource_id) values (3, 3);
insert into project_resources (project_id, resource_id) values (4, 2);
insert into project_resources (project_id, resource_id) values (4, 5);
insert into project_resources (project_id, resource_id) values (5, 4);
insert into project_resources (project_id, resource_id) values (5, 3);
