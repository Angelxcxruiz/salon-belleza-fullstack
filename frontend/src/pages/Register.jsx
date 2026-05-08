import { Scissors } from 'lucide-react';
import { useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { useAuth } from '../state/AuthContext.jsx';

export default function Register() {
  const { register } = useAuth();
  const navigate = useNavigate();
  const [form, setForm] = useState({ name: '', email: '', password: '' });
  const [error, setError] = useState('');

  async function handleSubmit(event) {
    event.preventDefault();
    setError('');
    try {
      await register(form.name, form.email, form.password);
      navigate('/');
    } catch {
      setError('No se pudo registrar el usuario');
    }
  }

  return (
    <main className="auth-screen">
      <section className="auth-panel">
        <div className="brand"><Scissors size={28} /> Salon Belleza</div>
        <h1>Registro</h1>
        <form onSubmit={handleSubmit} className="form">
          <input placeholder="Nombre" value={form.name} onChange={(e) => setForm({ ...form, name: e.target.value })} />
          <input type="email" placeholder="Email" value={form.email} onChange={(e) => setForm({ ...form, email: e.target.value })} />
          <input type="password" placeholder="Password" value={form.password} onChange={(e) => setForm({ ...form, password: e.target.value })} />
          {error && <p className="error">{error}</p>}
          <button type="submit">Registrarme</button>
        </form>
        <Link to="/login">Ya tengo cuenta</Link>
      </section>
    </main>
  );
}
