import { Brain, Globe, Sparkles, Terminal } from 'lucide-react';
import { ABOUT_PILLARS, PROFILE } from '../data/portfolioData';
import { useScrollReveal } from '../hooks/useScrollReveal';

export function About() {
  const { ref, isVisible } = useScrollReveal<HTMLElement>();

  const renderIcon = (key: (typeof ABOUT_PILLARS)[number]['iconKey']) => {
    switch (key) {
      case 'brain':
        return <Brain size={22} />;
      case 'terminal':
        return <Terminal size={22} />;
      case 'globe':
        return <Globe size={22} />;
      case 'sparkles':
        return <Sparkles size={22} />;
    }
  };

  return (
    <section id="about" ref={ref} className={`section reveal ${isVisible ? 'is-visible' : ''}`}>
      <div className="container">
        <div className="section-header">
          <span className="section-tag">01 // PROFILE</span>
          <h2 className="section-title">About Me</h2>
          <div className="section-underline" />
        </div>

        <div className="glass-card" style={{ marginBottom: '1.35rem' }}>
          <p style={{ color: 'var(--text-secondary)', fontSize: '1.04rem', lineHeight: 1.75 }}>
            {PROFILE.aboutBio}
          </p>
        </div>

        <div className="grid-2">
          {ABOUT_PILLARS.map((pillar) => (
            <div key={pillar.title} className="glass-card pillar-card">
              <div className="icon-box">{renderIcon(pillar.iconKey)}</div>
              <div>
                <h3
                  style={{
                    fontFamily: 'var(--font-display)',
                    fontSize: '1.1rem',
                    marginBottom: '0.35rem',
                  }}
                >
                  {pillar.title}
                </h3>
                <p style={{ color: 'var(--text-secondary)', fontSize: '0.94rem' }}>
                  {pillar.description}
                </p>
              </div>
            </div>
          ))}
        </div>
      </div>
    </section>
  );
}
