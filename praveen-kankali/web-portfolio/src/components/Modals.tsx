import { useEffect, useState } from 'react';
import { Check, CheckCircle2, Copy, Download, ExternalLink, X } from 'lucide-react';
import { EDUCATION, PLACEHOLDERS, PROFILE, PROJECTS, ProjectItem, SKILLS } from '../data/portfolioData';

export interface PlaceholderDialogData {
  title: string;
  url: string;
  hint: string;
}

export function ProjectModal({
  project,
  onOpenGithub,
  onClose,
}: {
  project: ProjectItem;
  onOpenGithub: (p: ProjectItem) => void;
  onClose: () => void;
}) {
  useEffect(() => {
    const onKey = (e: KeyboardEvent) => {
      if (e.key === 'Escape') onClose();
    };
    window.addEventListener('keydown', onKey);
    return () => window.removeEventListener('keydown', onKey);
  }, [onClose]);

  return (
    <div className="modal-backdrop" role="dialog" aria-modal="true" onClick={onClose}>
      <div className="modal-card" onClick={(e) => e.stopPropagation()}>
        <div className="modal-header">
          <span className="status-pill">{project.subtitle}</span>
          <button type="button" className="icon-close-btn" onClick={onClose} aria-label="Close modal">
            <X size={18} />
          </button>
        </div>

        <h3 style={{ fontFamily: 'var(--font-display)', fontSize: '1.5rem', marginBottom: '0.65rem' }}>
          {project.title}
        </h3>
        <p style={{ color: 'var(--text-secondary)', marginBottom: '1.1rem' }}>{project.description}</p>

        <p
          style={{
            fontFamily: 'var(--font-mono)',
            fontSize: '0.76rem',
            color: 'var(--neon-purple)',
            marginBottom: '0.6rem',
          }}
        >
          KEY HIGHLIGHTS
        </p>
        <ul style={{ listStyle: 'none', display: 'grid', gap: '0.55rem', marginBottom: '1.15rem' }}>
          {project.highlights.map((item) => (
            <li
              key={item}
              style={{ display: 'flex', alignItems: 'flex-start', gap: '0.55rem', fontSize: '0.93rem' }}
            >
              <CheckCircle2 size={17} color="var(--cyber-cyan)" style={{ marginTop: 3, flexShrink: 0 }} />
              <span>{item}</span>
            </li>
          ))}
        </ul>

        <div className="tag-list" style={{ marginBottom: '1.35rem' }}>
          {project.techStack.map((tech) => (
            <span key={tech} className="tech-tag">
              {tech}
            </span>
          ))}
        </div>

        <button
          type="button"
          className="btn btn-primary"
          style={{ width: '100%' }}
          onClick={() => onOpenGithub(project)}
        >
          <span>Open GitHub Repository (Placeholder)</span>
          <ExternalLink size={16} />
        </button>
      </div>
    </div>
  );
}

export function ResumePreviewModal({
  onDownloadPdf,
  onClose,
}: {
  onDownloadPdf: () => void;
  onClose: () => void;
}) {
  useEffect(() => {
    const onKey = (e: KeyboardEvent) => {
      if (e.key === 'Escape') onClose();
    };
    window.addEventListener('keydown', onKey);
    return () => window.removeEventListener('keydown', onKey);
  }, [onClose]);

  return (
    <div className="modal-backdrop" role="dialog" aria-modal="true" onClick={onClose}>
      <div className="modal-card" onClick={(e) => e.stopPropagation()}>
        <div className="modal-header">
          <span className="status-pill status-pill--warn">PLACEHOLDER CV PREVIEW</span>
          <button type="button" className="icon-close-btn" onClick={onClose} aria-label="Close preview">
            <X size={18} />
          </button>
        </div>

        <h3 style={{ fontFamily: 'var(--font-display)', fontSize: '1.65rem' }}>{PROFILE.name}</h3>
        <p style={{ color: 'var(--cyber-cyan)', fontWeight: 600, marginBottom: '0.35rem' }}>
          {PROFILE.subtitle}
        </p>
        <p style={{ color: 'var(--text-muted)', fontSize: '0.82rem', marginBottom: '1rem' }}>
          {PLACEHOLDERS.email} &bull; {PLACEHOLDERS.githubDisplay} &bull; {PLACEHOLDERS.linkedinDisplay}
        </p>

        <div style={{ display: 'grid', gap: '0.9rem', fontSize: '0.92rem', color: 'var(--text-secondary)' }}>
          <div>
            <strong style={{ color: 'var(--neon-purple)', fontSize: '0.78rem', fontFamily: 'var(--font-mono)' }}>
              PROFILE
            </strong>
            <p style={{ marginTop: '0.25rem' }}>{PROFILE.aboutBio}</p>
          </div>

          <div>
            <strong style={{ color: 'var(--neon-purple)', fontSize: '0.78rem', fontFamily: 'var(--font-mono)' }}>
              EDUCATION
            </strong>
            <p style={{ marginTop: '0.25rem', color: 'var(--text-primary)' }}>
              {EDUCATION.degree} — {EDUCATION.specialization} ({EDUCATION.institution}, {EDUCATION.status})
            </p>
          </div>

          <div>
            <strong style={{ color: 'var(--neon-purple)', fontSize: '0.78rem', fontFamily: 'var(--font-mono)' }}>
              TECHNICAL SKILLS
            </strong>
            <p style={{ marginTop: '0.25rem' }}>{SKILLS.map((s) => s.name).join(' • ')}</p>
          </div>

          <div>
            <strong style={{ color: 'var(--neon-purple)', fontSize: '0.78rem', fontFamily: 'var(--font-mono)' }}>
              PROJECTS
            </strong>
            <ul style={{ paddingLeft: '1.1rem', marginTop: '0.25rem', display: 'grid', gap: '0.35rem' }}>
              {PROJECTS.map((p) => (
                <li key={p.id}>
                  <strong style={{ color: 'var(--text-primary)' }}>{p.title}:</strong> {p.description}
                </li>
              ))}
            </ul>
          </div>
        </div>

        <button
          type="button"
          className="btn btn-primary"
          style={{ width: '100%', marginTop: '1.35rem' }}
          onClick={() => {
            onDownloadPdf();
            onClose();
          }}
        >
          <Download size={18} />
          <span>Download Resume (PDF)</span>
        </button>
      </div>
    </div>
  );
}

export function PlaceholderModal({
  data,
  onClose,
}: {
  data: PlaceholderDialogData;
  onClose: () => void;
}) {
  const [copied, setCopied] = useState(false);

  const handleCopy = async () => {
    try {
      await navigator.clipboard.writeText(data.url);
      setCopied(true);
      setTimeout(() => setCopied(false), 1800);
    } catch {
      setCopied(false);
    }
  };

  return (
    <div className="modal-backdrop" role="dialog" aria-modal="true" onClick={onClose}>
      <div className="modal-card" onClick={(e) => e.stopPropagation()}>
        <div className="modal-header">
          <span className="status-pill status-pill--warn">EDITABLE PLACEHOLDER LINK</span>
          <button type="button" className="icon-close-btn" onClick={onClose} aria-label="Close modal">
            <X size={18} />
          </button>
        </div>

        <h3 style={{ fontFamily: 'var(--font-display)', fontSize: '1.3rem', marginBottom: '0.75rem' }}>
          {data.title}
        </h3>

        <div
          style={{
            padding: '0.8rem 1rem',
            borderRadius: '10px',
            background: 'rgba(5, 7, 17, 0.78)',
            border: '1px solid var(--glass-border)',
            fontFamily: 'var(--font-mono)',
            fontSize: '0.84rem',
            color: 'var(--cyber-cyan)',
            wordBreak: 'break-all',
            marginBottom: '0.85rem',
          }}
        >
          {data.url}
        </div>

        <p style={{ color: 'var(--text-secondary)', fontSize: '0.92rem', marginBottom: '1.25rem' }}>
          {data.hint}
        </p>

        <div style={{ display: 'flex', gap: '0.75rem', flexWrap: 'wrap' }}>
          <button type="button" className="btn btn-secondary" onClick={handleCopy} style={{ flex: 1 }}>
            {copied ? <Check size={16} /> : <Copy size={16} />}
            <span>{copied ? 'Copied!' : 'Copy URL'}</span>
          </button>
          <a
            href={data.url}
            target={data.url.startsWith('mailto:') ? undefined : '_blank'}
            rel="noopener noreferrer"
            className="btn btn-primary"
            style={{ flex: 1 }}
            onClick={onClose}
          >
            <span>Open Link</span>
            <ExternalLink size={16} />
          </a>
        </div>
      </div>
    </div>
  );
}
