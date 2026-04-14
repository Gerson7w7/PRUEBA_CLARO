insert into projects (id, name, description, start_date, estimated_end_date)
values (1, 'Plataforma Entrevista', 'Proyecto base para gestionar tareas y tiempos.', CURRENT_DATE, DATEADD('DAY', 30, CURRENT_DATE));

insert into type_resources (id, name)
values (1, 'Programador'),
    (2, 'UI'),
    (3, 'QA');

insert into team_resources (id, name, available, type_resource_id)
values (1, 'Ana Backend', true, 1),
    (2, 'Luis Frontend', true, 2);

insert into tasks (id, name, description, status, due_date)
values (1, 'Configurar API REST', 'Implementar CRUD de tareas.', 'EN_PROGRESO', DATEADD('DAY', 7, CURRENT_DATE));

insert into project_tasks (project_id, task_id)
values (1, 1);
