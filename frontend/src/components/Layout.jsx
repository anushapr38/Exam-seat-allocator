import { NavLink } from "react-router-dom";

const links = [
  { to: "/", label: "Dashboard", icon: "D" },
  { to: "/students", label: "Students", icon: "S" },
  { to: "/rooms", label: "Rooms", icon: "R" },
  { to: "/allocation", label: "Allocate", icon: "A" },
  { to: "/visualization", label: "Visualization", icon: "V" },
  { to: "/reports", label: "Reports", icon: "P" },
  { to: "/search", label: "Search", icon: "F" },
  { to: "/invigilators", label: "Invigilators", icon: "I" }
];

export default function Layout({ children }) {
  return (
    <div className="app-shell">
      <header className="app-header">
        <div className="app-header-inner">
          <div>
            <h1 className="brand-title">Exam Seat Allocator</h1>
            <p className="brand-subtitle">Automates exam seat assignments to optimize seating arrangements.</p>
          </div>
        </div>
      </header>

      <main className="page-content">
        <div className="nav-strip">
          <nav className="nav-list">
            {links.map((link) => (
              <NavLink key={link.to} to={link.to} className={({ isActive }) => (isActive ? "nav-link active" : "nav-link")}>
                <span className="nav-icon">{link.icon}</span>
                {link.label}
              </NavLink>
            ))}
          </nav>
        </div>
        {children}
      </main>
    </div>
  );
}
