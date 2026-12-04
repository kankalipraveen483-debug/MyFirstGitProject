import { CloudSun, Code2, ExternalLink, Info, Layout, School, Wallet } from 'lucide-react';
import { PROJECTS, ProjectItem } from '../data/portfolioData';
import { useScrollReveal } from '../hooks/useScrollReveal';

interface ProjectsProps {
  onSelectProject: (project: ProjectItem) => void;
  onOpenGithub: (project: ProjectItem) => void;
}

export function Projects({ onSelectProject, onOpenGithub }: ProjectsProps) {
  const { ref, isVisible } = useScrollReveal<HTMLElement>();

  const renderProjectIcon = (id: string) => {
    switch (id) {
      case 'smart-expense-tracker':
        return <Wallet size={22} />;
      case 'weather-monitoring-iot':
        return <CloudSun size={22} />;
      case 'student-management-system':
        return <School size={22} />;
      default:
        return <Layout size={22} />;
    }
  };

  return (
    <section id="projects" ref={ref} className={`section reveal ${isVisible ? 'is-visible' : ''}`}>
      <div className="container">
        <div className="section-header">
          <span className="section-tag">04 // SHOWCASE</span>
          <h2 className="section-title">Featured Projects</h2>
          <div className="section-underline" />
          <p className="section-subtitle">
            Hands-on builds across Python analytics, IoT monitoring, academic systems, and web UI.
          </p>
        </div>

        <div className="grid-2">
          {PROJECTS.map((project) => (
            <article key={project.id} className="glass-card project-card">
              <div className="project-banner">
                <div
                  style={{
                    display: 'flex',
                    justifyContent: 'space-between',
                    alignItems: 'center',
                  }}
                >
                  <span className="status-pill">
                    {renderProjectIcon(project.id)}
                    <span>{project.subtitle}</span>
                  </span>
                </div>

                {/* Abstract geometric visual strip */}
                <svg
                  viewBox="0 0 360 56"
                  fill="none"
                  aria-hidden="true"
                  style={{ width: '100%', height: '52px', opacity: 0.78 }}
                >
                  <path
                    d="M4 42 C 70 8, 140 52, 210 22 C 265 2, 315 38, 356 14"
                    stroke="url(#projStroke)"
                    strokeWidth="2.4"
                    strokeLinecap="round"
                  />
                  <defs>
                    <linearGradient id="projStroke" x1="0" y1="0" x2="360" y2="0">
                      <stop offset="0%" stopColor="#A855F7" />
                      <stop offset="50%" stopColor="#3B82F6" />
                      <stop offset="100%" stopColor="#00F5FF" />
                    </linearGradient>
                  </defs>
                  <circle cx="96" cy="28" r="4" fill="#A855F7" />
                  <circle cx="210" cy="22" r="4" fill="#00F5FF" />
                  <circle cx="315" cy="26" r="4" fill="#3B82F6" />
                </svg>
              </div>

              <div className="project-body">
                <h3 style={{ fontFamily: 'var(--font-display)', fontSize: '1.25rem' }}>
                  {project.title}
                </h3>
                <p style={{ color: 'var(--text-secondary)', fontSize: '0.94rem' }}>
                  {project.description}
                </p>

                <div className="tag-list">
                  {project.techStack.map((tech) => (
                    <span key={tech} className="tech-tag">
                      {tech}
                    </span>
                  ))}
                </div>

                <div className="project-actions">
                  <button
                    type="button"
                    className="btn btn-secondary"
                    onClick={() => onSelectProject(project)}
                  >
                    <Info size={16} />
                    <span>Details</span>
                  </button>
                  <button
                    type="button"
                    className="btn btn-primary"
                    onClick={() => onOpenGithub(project)}
                  >
                    <Code2 size={16} />
                    <span>GitHub</span>
                    <ExternalLink size={14} />
                  </button>
                </div>
              </div>
            </article>
          ))}
        </div>
      </div>
    </section>
  );
}
