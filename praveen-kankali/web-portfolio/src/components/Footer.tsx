import { Github, Linkedin, Mail } from 'lucide-react';
import { NAV_ITEMS, PROFILE, SOCIAL_LINKS, SocialPlaceholder } from '../data/portfolioData';

interface FooterProps {
  onSelectPlaceholder: (item: SocialPlaceholder) => void;
}

export function Footer({ onSelectPlaceholder }: FooterProps) {
  const getIcon = (id: SocialPlaceholder['id']) => {
    if (id === 'github') return <Github size={18} />;
    if (id === 'linkedin') return <Linkedin size={18} />;
    return <Mail size={18} />;
  };

  return (
    <footer className="footer">
      <div className="container footer-inner">
        <div className="footer-links">
          {NAV_ITEMS.map((item) => (
            <a key={item.id} href={`#${item.id}`}>
              {item.label}
            </a>
          ))}
        </div>

        <div className="social-row" style={{ justifyContent: 'center' }}>
          {SOCIAL_LINKS.map((item) => (
            <button
              key={item.id}
              type="button"
              className="social-icon-btn"
              aria-label={item.label}
              onClick={() => onSelectPlaceholder(item)}
            >
              {getIcon(item.id)}
            </button>
          ))}
        </div>

        <p style={{ fontSize: '0.92rem', color: 'var(--text-primary)' }}>
          &copy; {new Date().getFullYear()} {PROFILE.name}. All rights reserved.
        </p>
        <p style={{ fontFamily: 'var(--font-mono)', fontSize: '0.76rem', color: 'var(--text-muted)' }}>
          Built with React, TypeScript &amp; Vite • AIML Student at Reva University
        </p>
      </div>
    </footer>
  );
}
