import { useState } from 'react';
import { Braces, Cpu, FileCode2, GitBranch, Github, Palette, Terminal } from 'lucide-react';
import { SKILLS, SkillCategory, SkillItem } from '../data/portfolioData';
import { useScrollReveal } from '../hooks/useScrollReveal';

const CATEGORIES: SkillCategory[] = ['All', 'Languages', 'Web Tech', 'Tools'];

export function Skills() {
  const { ref, isVisible } = useScrollReveal<HTMLElement>();
  const [selectedCategory, setSelectedCategory] = useState<SkillCategory>('All');

  const filteredSkills =
    selectedCategory === 'All'
      ? SKILLS
      : SKILLS.filter((skill) => skill.category === selectedCategory);

  const renderSkillIcon = (key: SkillItem['iconKey']) => {
    switch (key) {
      case 'cpu':
        return <Cpu size={22} />;
      case 'terminal':
        return <Terminal size={22} />;
      case 'file-code':
        return <FileCode2 size={22} />;
      case 'palette':
        return <Palette size={22} />;
      case 'braces':
        return <Braces size={22} />;
      case 'git-branch':
        return <GitBranch size={22} />;
      case 'github':
        return <Github size={22} />;
    }
  };

  return (
    <section id="skills" ref={ref} className={`section reveal ${isVisible ? 'is-visible' : ''}`}>
      <div className="container">
        <div className="section-header">
          <span className="section-tag">03 // TECH STACK</span>
          <h2 className="section-title">Technical Skills</h2>
          <div className="section-underline" />
          <p className="section-subtitle">
            Core programming languages, web technologies, and version control tools I work with.
          </p>
        </div>

        <div className="filter-row" role="tablist" aria-label="Filter technical skills">
          {CATEGORIES.map((category) => (
            <button
              key={category}
              type="button"
              role="tab"
              aria-selected={selectedCategory === category}
              className={`filter-pill ${selectedCategory === category ? 'active' : ''}`}
              onClick={() => setSelectedCategory(category)}
            >
              {category}
            </button>
          ))}
        </div>

        <div className="grid-skills">
          {filteredSkills.map((skill) => (
            <article key={skill.id} className="glass-card">
              <div className="skill-card-head">
                <div className="skill-identity">
                  <div className="icon-box">{renderSkillIcon(skill.iconKey)}</div>
                  <div>
                    <h3 style={{ fontFamily: 'var(--font-display)', fontSize: '1.15rem' }}>
                      {skill.name}
                    </h3>
                    <span className="skill-level">{skill.level}</span>
                  </div>
                </div>
                <span
                  style={{
                    fontFamily: 'var(--font-mono)',
                    fontSize: '0.82rem',
                    color: 'var(--text-secondary)',
                  }}
                >
                  {skill.proficiency}%
                </span>
              </div>

              <div className="progress-track" aria-hidden="true">
                <div
                  className="progress-fill"
                  style={{ width: isVisible ? `${skill.proficiency}%` : '0%' }}
                />
              </div>

              <p style={{ color: 'var(--text-secondary)', fontSize: '0.9rem' }}>
                {skill.description}
              </p>
            </article>
          ))}
        </div>
      </div>
    </section>
  );
}
