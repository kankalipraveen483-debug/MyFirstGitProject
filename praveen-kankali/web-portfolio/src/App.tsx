import { useEffect, useState } from 'react';
import { ArrowUp } from 'lucide-react';
import { About } from './components/About';
import { Contact } from './components/Contact';
import { Education } from './components/Education';
import { Footer } from './components/Footer';
import { Hero } from './components/Hero';
import {
  PlaceholderDialogData,
  PlaceholderModal,
  ProjectModal,
  ResumePreviewModal,
} from './components/Modals';
import { Navbar } from './components/Navbar';
import { Projects } from './components/Projects';
import { Resume } from './components/Resume';
import { Skills } from './components/Skills';
import { NAV_ITEMS, ProjectItem, SocialPlaceholder } from './data/portfolioData';
import { downloadPlaceholderResumePdf } from './utils/resumePdf';

export function App() {
  const [activeSection, setActiveSection] = useState<string>('hero');
  const [showBackToTop, setShowBackToTop] = useState(false);
  const [selectedProject, setSelectedProject] = useState<ProjectItem | null>(null);
  const [resumePreviewOpen, setResumePreviewOpen] = useState(false);
  const [placeholderDialog, setPlaceholderDialog] = useState<PlaceholderDialogData | null>(null);

  useEffect(() => {
    const handleScroll = () => {
      setShowBackToTop(window.scrollY > 380);

      const scrollMarker = window.scrollY + 140;
      for (let i = NAV_ITEMS.length - 1; i >= 0; i--) {
        const el = document.getElementById(NAV_ITEMS[i].id);
        if (el && el.offsetTop <= scrollMarker) {
          setActiveSection(NAV_ITEMS[i].id);
          break;
        }
      }
    };

    window.addEventListener('scroll', handleScroll, { passive: true });
    handleScroll();
    return () => window.removeEventListener('scroll', handleScroll);
  }, []);

  const openSocialPlaceholder = (item: SocialPlaceholder) => {
    setPlaceholderDialog({
      title: item.label,
      url: item.url,
      hint: item.hint,
    });
  };

  const openProjectGithub = (project: ProjectItem) => {
    setSelectedProject(null);
    setPlaceholderDialog({
      title: `${project.title} — GitHub`,
      url: project.githubUrl,
      hint: 'Replace PLACEHOLDERS.githubUrl or the project githubUrl in src/data/portfolioData.ts with your real repository link.',
    });
  };

  return (
    <>
      <div className="nebula-bg" aria-hidden="true">
        <div className="nebula-orb nebula-orb--purple" />
        <div className="nebula-orb nebula-orb--cyan" />
        <div className="nebula-orb nebula-orb--blue" />
      </div>
      <div className="cyber-grid" aria-hidden="true" />

      <Navbar activeSection={activeSection} />

      <main>
        <Hero
          onDownloadResume={downloadPlaceholderResumePdf}
          onSelectPlaceholder={openSocialPlaceholder}
        />
        <About />
        <Education />
        <Skills />
        <Projects
          onSelectProject={setSelectedProject}
          onOpenGithub={openProjectGithub}
        />
        <Resume
          onDownloadPdf={downloadPlaceholderResumePdf}
          onOpenPreview={() => setResumePreviewOpen(true)}
        />
        <Contact onSelectPlaceholder={openSocialPlaceholder} />
      </main>

      <Footer onSelectPlaceholder={openSocialPlaceholder} />

      {showBackToTop && (
        <button
          type="button"
          className="back-to-top"
          aria-label="Back to top"
          onClick={() => window.scrollTo({ top: 0, behavior: 'smooth' })}
        >
          <ArrowUp size={20} />
        </button>
      )}

      {selectedProject && (
        <ProjectModal
          project={selectedProject}
          onOpenGithub={openProjectGithub}
          onClose={() => setSelectedProject(null)}
        />
      )}

      {resumePreviewOpen && (
        <ResumePreviewModal
          onDownloadPdf={downloadPlaceholderResumePdf}
          onClose={() => setResumePreviewOpen(false)}
        />
      )}

      {placeholderDialog && (
        <PlaceholderModal
          data={placeholderDialog}
          onClose={() => setPlaceholderDialog(null)}
        />
      )}
    </>
  );
}

export default App;
