import { Plus, RefreshCw, Trash2 } from 'lucide-react';
import { useEffect, useState } from 'react';
import { appointmentsApi } from '../api/client.js';

const empty = { clientName: '', serviceName: '', appointmentDate: '', status: 'PENDING', userEmail: '' };

export default function AppointmentsPanel({ user }) {
  const [items, setItems] = useState([]);
  const [form, setForm] = useState(empty);
  const [editingId, setEditingId] = useState(null);

  async function load() {
    const { data } = await appointmentsApi.get('/appointments');
    setItems(data);
  }

  useEffect(() => {
    load();
  }, []);

  async function save(event) {
    event.preventDefault();
    const payload = { ...form, userEmail: form.userEmail || user?.email };
    if (editingId) {
      await appointmentsApi.put(`/appointments/${editingId}`, payload);
    } else {
      await appointmentsApi.post('/appointments', payload);
    }
    setForm(empty);
    setEditingId(null);
    load();
  }

  async function remove(id) {
    await appointmentsApi.delete(`/appointments/${id}`);
    load();
  }

  function edit(item) {
    setEditingId(item.id);
    setForm({ ...item, appointmentDate: item.appointmentDate?.slice(0, 16) || '' });
  }

  return (
    <section className="panel">
      <div className="panel-head">
        <h2>Citas</h2>
        <button className="icon-button" onClick={load} title="Actualizar"><RefreshCw size={16} /></button>
      </div>
      <form className="compact-form" onSubmit={save}>
        <input placeholder="Cliente" value={form.clientName} onChange={(e) => setForm({ ...form, clientName: e.target.value })} />
        <input placeholder="Servicio" value={form.serviceName} onChange={(e) => setForm({ ...form, serviceName: e.target.value })} />
        <input type="datetime-local" value={form.appointmentDate} onChange={(e) => setForm({ ...form, appointmentDate: e.target.value })} />
        <select value={form.status} onChange={(e) => setForm({ ...form, status: e.target.value })}>
          <option>PENDING</option>
          <option>CONFIRMED</option>
          <option>CANCELLED</option>
          <option>DONE</option>
        </select>
        {user?.role === 'ADMIN' && (
          <input placeholder="Email usuario" value={form.userEmail} onChange={(e) => setForm({ ...form, userEmail: e.target.value })} />
        )}
        <button type="submit"><Plus size={16} /> {editingId ? 'Actualizar' : 'Crear'}</button>
      </form>
      <div className="table">
        {items.map((item) => (
          <div className="row" key={item.id}>
            <button className="link-button" onClick={() => edit(item)}>{item.clientName}</button>
            <span>{item.serviceName}</span>
            <span>{new Date(item.appointmentDate).toLocaleString()}</span>
            <span className="pill">{item.status}</span>
            <button className="icon-button danger" onClick={() => remove(item.id)} title="Eliminar"><Trash2 size={16} /></button>
          </div>
        ))}
      </div>
    </section>
  );
}
