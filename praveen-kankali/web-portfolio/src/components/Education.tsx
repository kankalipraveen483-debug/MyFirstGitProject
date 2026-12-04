import { GraduationCap, MapPin } from 'lucide-react';
import { EDUCATION } from '../data/portfolioData';
import { useScrollReveal } from '../hooks/useScrollReveal';

export function Education() {
  const { ref, isVisible } = useScrollReveal<HTMLElement>();

  return (
    <section id="education" ref={ref} className={`section reveal ${isVisible ? 'is-visible' : ''}`}>
      <div className="container">
        <div className="section-header">
          <span className="section-tag">02 // ACADEMICS</span>
          <h2 className="section-title">Education</h2>
          <div className="section-underline" />
        </div>

        <div className="glass-card edu-card">
          <div className="edu-timeline" aria-hidden="true">
            <div className="icon-box">
              <GraduationCap size={24} />
            </div>
            <div className="edu-line" />
          </div>

          <div style={{ flex: 1 }}>
            <span className="status-pill" style={{ marginBottom: '0.85rem' }}>
              <span className="status-dot" />
              <span>{EDUCATION.status}</span>
            </span>

            <h3
              style={{
                fontFamily: 'var(--font-display)',
                fontSize: '1.4rem',
                marginBottom: '0.35rem',
              }}
            >
              {EDUCATION.degree} — {EDUCATION.specialization}
            </h3>

            <p
              style={{
                display: 'inline-flex',
                alignItems: 'center',
                gap: '0.45rem',
                color: 'var(--cyber-cyan)',
                fontWeight: 600,
                marginBottom: '0.75rem',
              }}
            >
              <MapPin size={16} />
              <span>{EDUCATION.institution}</span>
            </p>

            <p style={{ color: 'var(--text-secondary)', fontSize: '0.96rem' }}>
              {EDUCATION.summary}
            </p>

            <div className="tag-list">
              {EDUCATION.coursework.map((course) => (
                <span key={course} className="tech-tag">
                  {course}
                </span>
              ))}
            </div>
          </div>
        </div>
      </div>
    </section>
  );
}
