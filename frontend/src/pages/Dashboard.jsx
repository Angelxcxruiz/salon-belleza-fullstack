import { CalendarDays, LogOut, Sparkles } from 'lucide-react';
import { useAuth } from '../state/AuthContext.jsx';
import AppointmentsPanel from '../components/AppointmentsPanel.jsx';
import ServicesPanel from '../components/ServicesPanel.jsx';

export default function Dashboard() {
  const { user, logout } = useAuth();
  const role = user?.role || 'USER';

  return (
    <main className="dashboard">
      <header className="topbar">
        <div>
          <div className="brand"><Sparkles size={24} /> Salon Belleza</div>
          <p>{user?.name} · <span className={`badge ${role.toLowerCase()}`}>{role}</span></p>
        </div>
        <button className="icon-button" onClick={logout} title="Cerrar sesion"><LogOut size={18} /> Salir</button>
      </header>

      <section className="summary">
        <div><CalendarDays /> Gestion de citas y servicios</div>
        <p>{role === 'ADMIN' ? 'Vista administrativa completa' : 'Vista de cliente con tus citas y catalogo de servicios'}</p>
      </section>

      <div className="grid">
        <AppointmentsPanel user={user} />
        <ServicesPanel role={role} />
      </div>
    </main>
  );
}
