import { useEffect, useState } from 'react';
import { Menu, X } from 'lucide-react';
import { NAV_ITEMS, PROFILE } from '../data/portfolioData';

interface NavbarProps {
  activeSection: string;
}

export function Navbar({ activeSection }: NavbarProps) {
  const [drawerOpen, setDrawerOpen] = useState(false);

  useEffect(() => {
    const onKeyDown = (e: KeyboardEvent) => {
      if (e.key === 'Escape') setDrawerOpen(false);
    };
    window.addEventListener('keydown', onKeyDown);
    return () => window.removeEventListener('keydown', onKeyDown);
  }, []);

  return (
    <header className="navbar">
      <div className="container navbar-inner">
        <a href="#hero" className="brand-link" aria-label="Go to home section">
          <span className="brand-monogram">{PROFILE.monogram}</span>
          <span>
            <span className="brand-name">{PROFILE.name}</span>
            <span className="brand-sub">AIML • REVA</span>
          </span>
        </a>

        <nav className="nav-links" aria-label="Primary navigation">
          {NAV_ITEMS.map((item) => (
            <a
              key={item.id}
              href={`#${item.id}`}
              className={`nav-link ${activeSection === item.id ? 'active' : ''}`}
            >
              {item.label}
            </a>
          ))}
        </nav>

        <button
          type="button"
          className="mobile-menu-btn"
          onClick={() => setDrawerOpen(true)}
          aria-label="Open navigation menu"
          aria-expanded={drawerOpen}
        >
          <Menu size={22} />
        </button>
      </div>

      {drawerOpen && (
        <div
          className="mobile-drawer"
          role="dialog"
          aria-modal="true"
          aria-label="Mobile navigation"
          onClick={() => setDrawerOpen(false)}
        >
          <div className="mobile-drawer-panel" onClick={(e) => e.stopPropagation()}>
            <div className="mobile-drawer-header">
              <span className="brand-name">Navigation</span>
              <button
                type="button"
                className="icon-close-btn"
                onClick={() => setDrawerOpen(false)}
                aria-label="Close navigation menu"
              >
                <X size={20} />
              </button>
            </div>
            {NAV_ITEMS.map((item, idx) => (
              <a
                key={item.id}
                href={`#${item.id}`}
                className={`mobile-nav-item ${activeSection === item.id ? 'active' : ''}`}
                onClick={() => setDrawerOpen(false)}
              >
                <span>{item.label}</span>
                <span style={{ fontFamily: 'var(--font-mono)', fontSize: '0.78rem', opacity: 0.7 }}>
                  0{idx + 1}
                </span>
              </a>
            ))}
          </div>
        </div>
      )}
    </header>
  );
}
