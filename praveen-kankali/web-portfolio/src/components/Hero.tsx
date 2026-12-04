import { useEffect, useState } from 'react';
import { ArrowRight, Download, Github, Linkedin, Mail } from 'lucide-react';
import { PROFILE, SOCIAL_LINKS, SocialPlaceholder } from '../data/portfolioData';

interface HeroProps {
  onDownloadResume: () => void;
  onSelectPlaceholder: (item: SocialPlaceholder) => void;
}

export function Hero({ onDownloadResume, onSelectPlaceholder }: HeroProps) {
  const [roleIndex, setRoleIndex] = useState(0);
  const [typedText, setTypedText] = useState('');
  const [isDeleting, setIsDeleting] = useState(false);

  useEffect(() => {
    const currentRole = PROFILE.rotatingRoles[roleIndex];
    const isPause = !isDeleting && typedText.length === currentRole.length;
    const speed = isPause ? 1200 : isDeleting ? 35 : 65;

    const timer = setTimeout(() => {
      if (!isDeleting && typedText.length < currentRole.length) {
        setTypedText(currentRole.slice(0, typedText.length + 1));
      } else if (isPause) {
        setIsDeleting(true);
      } else if (isDeleting && typedText.length > 0) {
        setTypedText(currentRole.slice(0, typedText.length - 1));
      } else if (isDeleting && typedText.length === 0) {
        setIsDeleting(false);
        setRoleIndex((prev) => (prev + 1) % PROFILE.rotatingRoles.length);
      }
    }, speed);

    return () => clearTimeout(timer);
  }, [typedText, isDeleting, roleIndex]);

  const getSocialIcon = (id: SocialPlaceholder['id']) => {
    if (id === 'github') return <Github size={19} />;
    if (id === 'linkedin') return <Linkedin size={19} />;
    return <Mail size={19} />;
  };

  return (
    <section id="hero" className="hero-section">
      <div className="container hero-grid">
        <div>
          <div className="status-pill">
            <span className="status-dot" />
            <span>B.TECH AIML // REVA UNIVERSITY</span>
          </div>

          <p className="hero-greeting">Hello, I&apos;m</p>
          <h1 className="hero-name gradient-text">{PROFILE.name}</h1>

          <div className="hero-typing-box">
            <div className="hero-typing-line">
              <span className="hero-typing-prefix">&gt; role: </span>
              <span>{typedText}</span>
              <span className="typing-cursor" aria-hidden="true" />
            </div>
            <span className="hero-subtitle-full">{PROFILE.subtitle}</span>
          </div>

          <h2 className="hero-headline">{PROFILE.headline}</h2>

          <div className="hero-actions">
            <a href="#projects" className="btn btn-primary">
              <span>View Projects</span>
              <ArrowRight size={18} />
            </a>
            <button type="button" className="btn btn-secondary" onClick={onDownloadResume}>
              <Download size={18} />
              <span>Download Resume</span>
            </button>
          </div>

          <div className="social-row">
            <span className="social-label">CONNECT:</span>
            {SOCIAL_LINKS.map((item) => (
              <button
                key={item.id}
                type="button"
                className="social-icon-btn"
                aria-label={`${item.label} (editable placeholder)`}
                onClick={() => onSelectPlaceholder(item)}
              >
                {getSocialIcon(item.id)}
              </button>
            ))}
          </div>
        </div>

        {/* Abstract Futuristic Neural Core SVG (No human portrait) */}
        <div className="glass-card hero-visual-card">
          <div className="neural-svg-frame">
            <svg
              viewBox="0 0 420 300"
              fill="none"
              xmlns="http://www.w3.org/2000/svg"
              role="img"
              aria-label="Abstract futuristic AI neural network core graphic"
              style={{ width: '100%', height: 'auto', display: 'block' }}
            >
              <defs>
                <linearGradient id="nnGrad" x1="0" y1="0" x2="420" y2="300" gradientUnits="userSpaceOnUse">
                  <stop offset="0%" stopColor="#A855F7" />
                  <stop offset="50%" stopColor="#3B82F6" />
                  <stop offset="100%" stopColor="#00F5FF" />
                </linearGradient>
                <radialGradient id="coreGlow" cx="50%" cy="50%" r="50%">
                  <stop offset="0%" stopColor="#00F5FF" stopOpacity="0.55" />
                  <stop offset="60%" stopColor="#A855F7" stopOpacity="0.2" />
                  <stop offset="100%" stopColor="#050711" stopOpacity="0" />
                </radialGradient>
              </defs>

              <circle cx="210" cy="150" r="118" fill="url(#coreGlow)" />
              <circle cx="210" cy="150" r="96" stroke="url(#nnGrad)" strokeWidth="1.2" strokeDasharray="6 6" opacity="0.7" />
              <circle cx="210" cy="150" r="64" stroke="#00F5FF" strokeWidth="1.2" opacity="0.45" />

              {/* Neural Links */}
              <g stroke="url(#nnGrad)" strokeWidth="1.5" opacity="0.68">
                <line x1="70" y1="80" x2="155" y2="120" />
                <line x1="70" y1="150" x2="155" y2="120" />
                <line x1="70" y1="220" x2="155" y2="180" />
                <line x1="70" y1="150" x2="155" y2="180" />
                <line x1="155" y1="120" x2="210" y2="150" />
                <line x1="155" y1="180" x2="210" y2="150" />
                <line x1="210" y1="150" x2="268" y2="105" />
                <line x1="210" y1="150" x2="268" y2="195" />
                <line x1="268" y1="105" x2="350" y2="90" />
                <line x1="268" y1="105" x2="350" y2="150" />
                <line x1="268" y1="195" x2="350" y2="150" />
                <line x1="268" y1="195" x2="350" y2="215" />
              </g>

              {/* Nodes */}
              <circle cx="70" cy="80" r="7" fill="#A855F7" />
              <circle cx="70" cy="150" r="7" fill="#3B82F6" />
              <circle cx="70" cy="220" r="7" fill="#00F5FF" />

              <circle cx="155" cy="120" r="9" fill="#0B1024" stroke="#A855F7" strokeWidth="2.5" />
              <circle cx="155" cy="180" r="9" fill="#0B1024" stroke="#00F5FF" strokeWidth="2.5" />

              <polygon
                points="210,122 234,136 234,164 210,178 186,164 186,136"
                fill="#0B1024"
                stroke="url(#nnGrad)"
                strokeWidth="2.8"
              />
              <circle cx="210" cy="150" r="8" fill="#00F5FF" />

              <circle cx="268" cy="105" r="9" fill="#0B1024" stroke="#3B82F6" strokeWidth="2.5" />
              <circle cx="268" cy="195" r="9" fill="#0B1024" stroke="#A855F7" strokeWidth="2.5" />

              <circle cx="350" cy="90" r="7" fill="#00F5FF" />
              <circle cx="350" cy="150" r="7" fill="#3B82F6" />
              <circle cx="350" cy="215" r="7" fill="#A855F7" />
            </svg>
          </div>
          <div className="hero-metrics">
            <span className="metric-chip">B.Tech AIML</span>
            <span className="metric-chip">Reva University</span>
            <span className="metric-chip">1st Year</span>
          </div>
        </div>
      </div>
    </section>
  );
}
