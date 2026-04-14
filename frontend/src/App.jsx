import React, { useEffect, useMemo, useState } from 'react';

const API_URL = import.meta.env.VITE_API_URL ?? 'http://localhost:8080';

const defaultForm = {
  name: '',
  description: '',
  status: 'PENDIENTE',
  dueDate: '',
  projectId: ''
};

const defaultTimeForm = {
  taskId: '',
  resourceId: '',
  minutesSpent: '',
  entryDate: new Date().toISOString().slice(0, 10),
  notes: ''
};

async function api(path, options = {}) {
  const response = await fetch(`${API_URL}${path}`, {
    headers: { 'Content-Type': 'application/json' },
    ...options
  });

  if (!response.ok) {
    const body = await response.json().catch(() => ({}));
    throw new Error(body.message ?? 'Error inesperado en la API');
  }

  if (response.status === 204) {
    return null;
  }

  return response.json();
}

export default function App() {
  const [projects, setProjects] = useState([]);
  const [tasks, setTasks] = useState([]);
  const [resources, setResources] = useState([]);
  const [resourcesByProject, setResourcesByProject] = useState({});
  const [taskTotals, setTaskTotals] = useState({});
  const [projectTotals, setProjectTotals] = useState({});
  const [form, setForm] = useState(defaultForm);
  const [timeForm, setTimeForm] = useState(defaultTimeForm);
  const [editingTaskId, setEditingTaskId] = useState(null);
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(true);

  const selectedProjectName = useMemo(() => {
    const project = projects.find((item) => String(item.id) === String(form.projectId));
    return project?.name ?? 'Proyecto no seleccionado';
  }, [form.projectId, projects]);

  async function loadData() {
    setLoading(true);
    setError('');
    try {
      const [projectData, taskData] = await Promise.all([
        api('/api/projects'),
        api('/api/tasks')
      ]);

      const resourceData = await api('/api/resources');

      const resourcesEntries = await Promise.all(
        projectData.map(async (project) => {
          const resourcesForProject = await api(`/api/projects/${project.id}/resources`);
          return [project.id, resourcesForProject];
        })
      );

      const taskTotalsEntries = await Promise.all(
        taskData.map(async (task) => {
          const total = await api(`/api/reports/tasks/${task.id}/total-time`);
          return [task.id, total];
        })
      );

      const projectTotalsEntries = await Promise.all(
        projectData.map(async (project) => {
          const total = await api(`/api/reports/projects/${project.id}/total-time`);
          return [project.id, total];
        })
      );

      setProjects(projectData);
      setTasks(taskData);
      setResources(resourceData);
      setResourcesByProject(Object.fromEntries(resourcesEntries));
      setTaskTotals(Object.fromEntries(taskTotalsEntries));
      setProjectTotals(Object.fromEntries(projectTotalsEntries));

      if (!form.projectId && projectData.length > 0) {
        setForm((current) => ({ ...current, projectId: String(projectData[0].id) }));
      }

      setTimeForm((current) => ({
        ...current,
        taskId: current.taskId || (taskData[0] ? String(taskData[0].id) : ''),
        resourceId: current.resourceId || (resourceData[0] ? String(resourceData[0].id) : '')
      }));
    } catch (requestError) {
      setError(requestError.message);
    } finally {
      setLoading(false);
    }
  }

  useEffect(() => {
    loadData();
  }, []);

  function onChange(event) {
    const { name, value } = event.target;
    setForm((current) => ({ ...current, [name]: value }));
  }

  function onTimeChange(event) {
    const { name, value } = event.target;
    setTimeForm((current) => ({ ...current, [name]: value }));
  }

  async function onSubmit(event) {
    event.preventDefault();
    setError('');

    const payload = {
      ...form,
      projectId: Number(form.projectId)
    };

    try {
      if (editingTaskId) {
        await api(`/api/tasks/${editingTaskId}`, {
          method: 'PUT',
          body: JSON.stringify(payload)
        });
      } else {
        await api('/api/tasks', {
          method: 'POST',
          body: JSON.stringify(payload)
        });
      }

      setForm((current) => ({ ...defaultForm, projectId: current.projectId }));
      setEditingTaskId(null);
      await loadData();
    } catch (requestError) {
      setError(requestError.message);
    }
  }

  function onEdit(task) {
    setEditingTaskId(task.id);
    setForm({
      name: task.name,
      description: task.description ?? '',
      status: task.status,
      dueDate: task.dueDate,
      projectId: String(task.projectId)
    });
  }

  async function onDelete(taskId) {
    setError('');
    try {
      await api(`/api/tasks/${taskId}`, { method: 'DELETE' });
      await loadData();
    } catch (requestError) {
      setError(requestError.message);
    }
  }

  function cancelEdit() {
    setEditingTaskId(null);
    setForm((current) => ({ ...defaultForm, projectId: current.projectId }));
  }

  async function onSubmitTime(event) {
    event.preventDefault();
    setError('');

    const payload = {
      taskId: Number(timeForm.taskId),
      resourceId: Number(timeForm.resourceId),
      minutesSpent: Number(timeForm.minutesSpent),
      entryDate: timeForm.entryDate,
      notes: timeForm.notes
    };

    try {
      await api('/api/time-entries', {
        method: 'POST',
        body: JSON.stringify(payload)
      });

      setTimeForm((current) => ({
        ...current,
        minutesSpent: '',
        notes: ''
      }));
      await loadData();
    } catch (requestError) {
      setError(requestError.message);
    }
  }

  return (
    <main className="layout">
      <section className="hero">
        <p className="label">Plataforma de Gestion</p>
        <h1>Tablero de Tareas</h1>
        <p className="subtitle">
          CRUD de tareas por REST. Proyecto activo: <strong>{selectedProjectName}</strong>
        </p>
      </section>

      {error && <p className="alert">{error}</p>}

      <section className="panel">
        <h2>{editingTaskId ? 'Editar tarea' : 'Nueva tarea'}</h2>
        <form className="task-form" onSubmit={onSubmit}>
          <input name="name" placeholder="Nombre" value={form.name} onChange={onChange} required />
          <textarea
            name="description"
            placeholder="Descripcion"
            value={form.description}
            onChange={onChange}
            rows={3}
          />
          <div className="row">
            <select name="status" value={form.status} onChange={onChange}>
              <option value="PENDIENTE">Pendiente</option>
              <option value="EN_PROGRESO">En progreso</option>
              <option value="COMPLETADA">Completada</option>
            </select>
            <input name="dueDate" type="date" value={form.dueDate} onChange={onChange} required />
          </div>
          <select name="projectId" value={form.projectId} onChange={onChange} required>
            {projects.map((project) => (
              <option key={project.id} value={project.id}>
                {project.name}
              </option>
            ))}
          </select>

          <div className="actions">
            <button type="submit">{editingTaskId ? 'Guardar cambios' : 'Crear tarea'}</button>
            {editingTaskId && (
              <button type="button" className="ghost" onClick={cancelEdit}>
                Cancelar
              </button>
            )}
          </div>
        </form>
      </section>

      <section className="panel">
        <h2>Registrar tiempo</h2>
        <form className="task-form" onSubmit={onSubmitTime}>
          <div className="row">
            <select name="taskId" value={timeForm.taskId} onChange={onTimeChange} required>
              {tasks.map((task) => (
                <option key={task.id} value={task.id}>
                  {task.name}
                </option>
              ))}
            </select>
            <select name="resourceId" value={timeForm.resourceId} onChange={onTimeChange} required>
              {resources.map((resource) => (
                <option key={resource.id} value={resource.id}>
                  {resource.name} ({resource.typeResourceName})
                </option>
              ))}
            </select>
          </div>

          <div className="row">
            <input
              name="minutesSpent"
              type="number"
              min="1"
              placeholder="Minutos"
              value={timeForm.minutesSpent}
              onChange={onTimeChange}
              required
            />
            <input
              name="entryDate"
              type="date"
              value={timeForm.entryDate}
              onChange={onTimeChange}
              required
            />
          </div>

          <textarea
            name="notes"
            placeholder="Notas"
            rows={2}
            value={timeForm.notes}
            onChange={onTimeChange}
          />

          <div className="actions">
            <button type="submit">Registrar tiempo</button>
          </div>
        </form>
      </section>

      <section className="panel">
        <h2>Tareas registradas</h2>
        {loading ? (
          <p>Cargando...</p>
        ) : (
          <div className="task-grid">
            {tasks.map((task) => (
              <article className="task-card" key={task.id}>
                <header>
                  <h3>{task.name}</h3>
                  <span className={`status ${task.status.toLowerCase()}`}>{task.status.replace('_', ' ')}</span>
                </header>
                <p>{task.description || 'Sin descripcion'}</p>
                <small>Proyecto: {task.projectName}</small>
                <small>Vence: {task.dueDate}</small>
                <small className="metric">
                  Tiempo total: {taskTotals[task.id]?.totalMinutes ?? 0} min ({(taskTotals[task.id]?.totalHours ?? 0).toFixed(2)} h)
                </small>
                <footer>
                  <button type="button" className="ghost" onClick={() => onEdit(task)}>
                    Editar
                  </button>
                  <button type="button" className="danger" onClick={() => onDelete(task.id)}>
                    Eliminar
                  </button>
                </footer>
              </article>
            ))}
          </div>
        )}
      </section>

      <section className="panel">
        <h2>Recursos asignados por proyecto</h2>
        {loading ? (
          <p>Cargando...</p>
        ) : (
          <div className="project-grid">
            {projects.map((project) => {
              const resources = resourcesByProject[project.id] ?? [];
              const total = projectTotals[project.id];
              return (
                <article className="project-card" key={project.id}>
                  <h3>{project.name}</h3>
                  <p className="metric">
                    Tiempo total: {total?.totalMinutes ?? 0} min ({(total?.totalHours ?? 0).toFixed(2)} h)
                  </p>
                  {resources.length === 0 ? (
                    <p>Sin recursos asignados.</p>
                  ) : (
                    <ul className="resource-list">
                      {resources.map((resource) => (
                        <li key={resource.id}>
                          <strong>{resource.name}</strong> - {resource.typeResourceName}
                        </li>
                      ))}
                    </ul>
                  )}
                </article>
              );
            })}
          </div>
        )}
      </section>
    </main>
  );
}
