import { Scissors } from 'lucide-react';
import { useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { useAuth } from '../state/AuthContext.jsx';

export default function Login() {
  const { login } = useAuth();
  const navigate = useNavigate();
  const [form, setForm] = useState({ email: 'admin@salon.com', password: 'Admin12345' });
  const [error, setError] = useState('');

  async function handleSubmit(event) {
    event.preventDefault();
    setError('');
    try {
      await login(form.email, form.password);
      navigate('/');
    } catch {
      setError('Credenciales invalidas');
    }
  }

  return (
    <main className="auth-screen">
      <section className="auth-panel">
        <div className="brand"><Scissors size={28} /> Salon Belleza</div>
        <h1>Iniciar sesion</h1>
        <form onSubmit={handleSubmit} className="form">
          <input type="email" placeholder="Email" value={form.email} onChange={(e) => setForm({ ...form, email: e.target.value })} />
          <input type="password" placeholder="Password" value={form.password} onChange={(e) => setForm({ ...form, password: e.target.value })} />
          {error && <p className="error">{error}</p>}
          <button type="submit">Entrar</button>
        </form>
        <Link to="/register">Crear cuenta</Link>
      </section>
    </main>
  );
}
