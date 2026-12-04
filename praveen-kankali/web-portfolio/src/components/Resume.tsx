import { Download, Eye, FileText } from 'lucide-react';
import { EDUCATION, PROFILE } from '../data/portfolioData';
import { useScrollReveal } from '../hooks/useScrollReveal';

interface ResumeProps {
  onDownloadPdf: () => void;
  onOpenPreview: () => void;
}

export function Resume({ onDownloadPdf, onOpenPreview }: ResumeProps) {
  const { ref, isVisible } = useScrollReveal<HTMLElement>();

  return (
    <section id="resume" ref={ref} className={`section reveal ${isVisible ? 'is-visible' : ''}`}>
      <div className="container">
        <div className="section-header">
          <span className="section-tag">05 // CREDENTIALS</span>
          <h2 className="section-title">Resume &amp; CV</h2>
          <div className="section-underline" />
          <p className="section-subtitle">
            Download a placeholder PDF resume template or preview it below until your final CV is uploaded.
          </p>
        </div>

        <div className="glass-card">
          <div
            style={{
              display: 'flex',
              flexWrap: 'wrap',
              justifyContent: 'space-between',
              alignItems: 'center',
              gap: '1rem',
            }}
          >
            <div style={{ display: 'flex', alignItems: 'center', gap: '0.9rem' }}>
              <div className="icon-box">
                <FileText size={24} />
              </div>
              <div>
                <h3 style={{ fontFamily: 'var(--font-display)', fontSize: '1.25rem' }}>
                  {PROFILE.name} — Resume (Placeholder)
                </h3>
                <p style={{ color: 'var(--text-muted)', fontSize: '0.88rem' }}>
                  PDF Format • Instant Download • Editable Template
                </p>
              </div>
            </div>

            <span className="status-pill status-pill--warn">
              <span className="status-dot" />
              <span>PLACEHOLDER PDF</span>
            </span>
          </div>

          <div className="resume-snapshot">
            <p style={{ fontFamily: 'var(--font-mono)', fontSize: '0.75rem', color: 'var(--cyber-cyan)' }}>
              CURRICULUM SNAPSHOT
            </p>
            <p style={{ fontSize: '0.95rem', color: 'var(--text-primary)' }}>
              <strong>Education:</strong> {EDUCATION.degree} in {EDUCATION.specialization} —{' '}
              {EDUCATION.institution} ({EDUCATION.status})
            </p>
            <p style={{ fontSize: '0.92rem', color: 'var(--text-secondary)' }}>
              <strong>Skills:</strong> C, Python, HTML, CSS, JavaScript, Git, GitHub
            </p>
            <p style={{ fontSize: '0.92rem', color: 'var(--text-secondary)' }}>
              <strong>Projects:</strong> Smart Expense Tracker – Python, Weather Monitoring System – IoT,
              Student Management System, Personal Portfolio Website
            </p>
          </div>

          <div style={{ display: 'flex', flexWrap: 'wrap', gap: '0.85rem' }}>
            <button type="button" className="btn btn-primary" onClick={onDownloadPdf}>
              <Download size={18} />
              <span>Download Resume (PDF)</span>
            </button>
            <button type="button" className="btn btn-secondary" onClick={onOpenPreview}>
              <Eye size={18} />
              <span>Preview Resume</span>
            </button>
          </div>
        </div>
      </div>
    </section>
  );
}
