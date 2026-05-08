import { Plus, RefreshCw, Trash2 } from 'lucide-react';
import { useEffect, useState } from 'react';
import { productsApi } from '../api/client.js';

const empty = { name: '', description: '', price: '', durationMinutes: '', active: true };

export default function ServicesPanel({ role }) {
  const [items, setItems] = useState([]);
  const [form, setForm] = useState(empty);
  const [editingId, setEditingId] = useState(null);
  const isAdmin = role === 'ADMIN';

  async function load() {
    const { data } = await productsApi.get('/services');
    setItems(data);
  }

  useEffect(() => {
    load();
  }, []);

  async function save(event) {
    event.preventDefault();
    const payload = { ...form, price: Number(form.price), durationMinutes: Number(form.durationMinutes) };
    if (editingId) {
      await productsApi.put(`/services/${editingId}`, payload);
    } else {
      await productsApi.post('/services', payload);
    }
    setForm(empty);
    setEditingId(null);
    load();
  }

  async function remove(id) {
    await productsApi.delete(`/services/${id}`);
    load();
  }

  function edit(item) {
    if (!isAdmin) return;
    setEditingId(item.id);
    setForm(item);
  }

  return (
    <section className="panel">
      <div className="panel-head">
        <h2>Servicios</h2>
        <button className="icon-button" onClick={load} title="Actualizar"><RefreshCw size={16} /></button>
      </div>
      {isAdmin && (
        <form className="compact-form" onSubmit={save}>
          <input placeholder="Nombre" value={form.name} onChange={(e) => setForm({ ...form, name: e.target.value })} />
          <input placeholder="Descripcion" value={form.description} onChange={(e) => setForm({ ...form, description: e.target.value })} />
          <input type="number" placeholder="Precio" value={form.price} onChange={(e) => setForm({ ...form, price: e.target.value })} />
          <input type="number" placeholder="Minutos" value={form.durationMinutes} onChange={(e) => setForm({ ...form, durationMinutes: e.target.value })} />
          <label className="check"><input type="checkbox" checked={form.active} onChange={(e) => setForm({ ...form, active: e.target.checked })} /> Activo</label>
          <button type="submit"><Plus size={16} /> {editingId ? 'Actualizar' : 'Crear'}</button>
        </form>
      )}
      <div className="cards">
        {items.map((item) => (
          <article className="service-card" key={item.id} onClick={() => edit(item)}>
            <div>
              <h3>{item.name}</h3>
              <p>{item.description}</p>
            </div>
            <div className="service-meta">
              <span>${item.price}</span>
              <span>{item.durationMinutes} min</span>
              <span className="pill">{item.active ? 'Activo' : 'Inactivo'}</span>
              {isAdmin && <button className="icon-button danger" onClick={(e) => { e.stopPropagation(); remove(item.id); }} title="Eliminar"><Trash2 size={16} /></button>}
            </div>
          </article>
        ))}
      </div>
    </section>
  );
}
