export type SkillCategory = 'All' | 'Languages' | 'Web Tech' | 'Tools';

export interface SkillItem {
  id: string;
  name: string;
  category: Exclude<SkillCategory, 'All'>;
  level: string;
  proficiency: number;
  description: string;
  iconKey: 'cpu' | 'terminal' | 'file-code' | 'palette' | 'braces' | 'git-branch' | 'github';
}

export interface ProjectItem {
  id: string;
  title: string;
  subtitle: string;
  description: string;
  highlights: string[];
  techStack: string[];
  githubUrl: string;
  isPlaceholderUrl: boolean;
  accent: 'purple' | 'cyan' | 'blue';
}

export interface SocialPlaceholder {
  id: 'email' | 'github' | 'linkedin';
  label: string;
  displayValue: string;
  url: string;
  hint: string;
}

/**
 * Editable Placeholders:
 * Replace these values with your real contact info and repository links before deploying.
 */
export const PLACEHOLDERS = {
  // TODO: Replace with your actual email address
  email: 'your.email@example.com',
  // TODO: Replace with your actual GitHub profile URL
  githubUrl: 'https://github.com/your-github-username',
  githubDisplay: 'github.com/your-github-username',
  // TODO: Replace with your actual LinkedIn profile URL
  linkedinUrl: 'https://linkedin.com/in/your-linkedin-profile',
  linkedinDisplay: 'linkedin.com/in/your-linkedin-profile',
  location: 'Bengaluru, India',
};

export const PROFILE = {
  name: 'Praveen Kankali',
  monogram: 'PK',
  headline: 'Turning Ideas Into Intelligent Solutions.',
  subtitle: 'AIML Student | Programmer | Future Innovator',
  rotatingRoles: ['AIML Student', 'Programmer', 'Future Innovator'],
  aboutBio:
    'I am a first-year B.Tech Artificial Intelligence and Machine Learning student at Reva University with a deep passion for programming, artificial intelligence, web development, and emerging technology. I love translating algorithmic ideas into responsive, human-centered digital products.',
};

export const ABOUT_PILLARS = [
  {
    title: 'AI & Machine Learning',
    description: 'Exploring neural networks, data-driven logic, and intelligent problem solving.',
    iconKey: 'brain' as const,
  },
  {
    title: 'Core Programming',
    description: 'Writing structured algorithms in C and building automated workflows with Python.',
    iconKey: 'terminal' as const,
  },
  {
    title: 'Web Development',
    description: 'Designing clean, responsive interfaces with semantic HTML, modern CSS, and JavaScript.',
    iconKey: 'globe' as const,
  },
  {
    title: 'Future Innovation',
    description: 'Connecting IoT hardware telemetry and modern software engineering for real-world impact.',
    iconKey: 'sparkles' as const,
  },
];

export const EDUCATION = {
  degree: 'Bachelor of Technology (B.Tech)',
  specialization: 'Artificial Intelligence and Machine Learning',
  institution: 'Reva University',
  status: 'First Year • Present',
  summary:
    'Building a strong academic foundation in structured programming, web technologies, computational mathematics, and core AI principles.',
  coursework: [
    'Problem Solving in C',
    'Python Programming',
    'Web Technologies',
    'Linear Algebra & Calculus',
    'AI Foundations',
    'Git & Collaborative Workflows',
  ],
};

export const SKILLS: SkillItem[] = [
  {
    id: 'c',
    name: 'C',
    category: 'Languages',
    level: 'Core Systems & Logic',
    proficiency: 82,
    description: 'Pointers, memory fundamentals, control structures, and algorithmic problem solving.',
    iconKey: 'cpu',
  },
  {
    id: 'python',
    name: 'Python',
    category: 'Languages',
    level: 'AI / ML & Scripting',
    proficiency: 88,
    description: 'Automation, data analysis utilities, expense tracking logic, and ML experimentation.',
    iconKey: 'terminal',
  },
  {
    id: 'html',
    name: 'HTML',
    category: 'Web Tech',
    level: 'Semantic Structure',
    proficiency: 90,
    description: 'Accessible, SEO-optimized markup and clean document hierarchy.',
    iconKey: 'file-code',
  },
  {
    id: 'css',
    name: 'CSS',
    category: 'Web Tech',
    level: 'Responsive & Glass UI',
    proficiency: 86,
    description: 'Modern Grid, Flexbox, custom properties, glassmorphism, and keyframe animations.',
    iconKey: 'palette',
  },
  {
    id: 'javascript',
    name: 'JavaScript',
    category: 'Web Tech',
    level: 'Interactive Logic',
    proficiency: 78,
    description: 'DOM workflows, client-side validation, TypeScript readiness, and dynamic state.',
    iconKey: 'braces',
  },
  {
    id: 'git',
    name: 'Git',
    category: 'Tools',
    level: 'Version Control',
    proficiency: 84,
    description: 'Branching, clean commit history, conflict resolution, and iterative workflows.',
    iconKey: 'git-branch',
  },
  {
    id: 'github',
    name: 'GitHub',
    category: 'Tools',
    level: 'Code Hosting & CI',
    proficiency: 86,
    description: 'Repository hosting, documentation, pull requests, and deployment readiness.',
    iconKey: 'github',
  },
];

export const PROJECTS: ProjectItem[] = [
  {
    id: 'smart-expense-tracker',
    title: 'Smart Expense Tracker – Python',
    subtitle: 'FinTech & Analytics Utility',
    description:
      'A Python-based expense tracking tool that categorizes daily spending, computes budget summaries, and highlights monthly financial trends.',
    highlights: [
      'Automated category-wise expense logging and CSV/JSON persistence',
      'Monthly spending breakdown and threshold alert logic',
      'Clean CLI interface built for fast daily entry',
    ],
    techStack: ['Python', 'CSV / JSON', 'Data Analytics', 'CLI'],
    // TODO: Replace with your real repository URL
    githubUrl: `${PLACEHOLDERS.githubUrl}/smart-expense-tracker-python`,
    isPlaceholderUrl: true,
    accent: 'cyan',
  },
  {
    id: 'weather-monitoring-iot',
    title: 'Weather Monitoring System – IoT',
    subtitle: 'Real-Time Environmental Telemetry',
    description:
      'An IoT sensor monitoring prototype that captures ambient temperature and humidity readings and triggers live environmental threshold alerts.',
    highlights: [
      'Continuous sensor reading acquisition and noise filtering',
      'Automated alert conditions for temperature & humidity spikes',
      'Structured telemetry layout for live condition monitoring',
    ],
    techStack: ['IoT Sensors', 'Embedded C', 'Telemetry', 'Monitoring'],
    // TODO: Replace with your real repository URL
    githubUrl: `${PLACEHOLDERS.githubUrl}/weather-monitoring-system-iot`,
    isPlaceholderUrl: true,
    accent: 'blue',
  },
  {
    id: 'student-management-system',
    title: 'Student Management System',
    subtitle: 'Academic Record Platform',
    description:
      'A structured record system for adding, searching, updating, and organizing student profiles, course enrollments, and grade metrics.',
    highlights: [
      'Fast student ID lookup and modular CRUD operations',
      'Attendance and grade record tracking with input validation',
      'Clean file-backed persistence for reliable academic data',
    ],
    techStack: ['C / Python', 'CRUD', 'Data Structures', 'Validation'],
    // TODO: Replace with your real repository URL
    githubUrl: `${PLACEHOLDERS.githubUrl}/student-management-system`,
    isPlaceholderUrl: true,
    accent: 'purple',
  },
  {
    id: 'personal-portfolio-website',
    title: 'Personal Portfolio Website',
    subtitle: 'Futuristic Glassmorphic Web App',
    description:
      'A responsive React + TypeScript portfolio engineered with dark glassmorphism, neon gradients, scroll reveal animations, and a validated contact flow.',
    highlights: [
      'Responsive desktop, tablet, and mobile navigation architecture',
      'Dynamic placeholder resume PDF download and project detail modals',
      'SEO metadata and Vercel-ready Vite production build',
    ],
    techStack: ['React', 'TypeScript', 'Vite', 'Modern CSS'],
    // TODO: Replace with your real repository URL
    githubUrl: `${PLACEHOLDERS.githubUrl}/personal-portfolio-website`,
    isPlaceholderUrl: true,
    accent: 'cyan',
  },
];

export const SOCIAL_LINKS: SocialPlaceholder[] = [
  {
    id: 'email',
    label: 'Email',
    displayValue: PLACEHOLDERS.email,
    url: `mailto:${PLACEHOLDERS.email}`,
    hint: 'Update PLACEHOLDERS.email in src/data/portfolioData.ts with your real email address.',
  },
  {
    id: 'github',
    label: 'GitHub',
    displayValue: PLACEHOLDERS.githubDisplay,
    url: PLACEHOLDERS.githubUrl,
    hint: 'Update PLACEHOLDERS.githubUrl in src/data/portfolioData.ts with your real GitHub profile.',
  },
  {
    id: 'linkedin',
    label: 'LinkedIn',
    displayValue: PLACEHOLDERS.linkedinDisplay,
    url: PLACEHOLDERS.linkedinUrl,
    hint: 'Update PLACEHOLDERS.linkedinUrl in src/data/portfolioData.ts with your real LinkedIn profile.',
  },
];

export const NAV_ITEMS = [
  { id: 'hero', label: 'Home' },
  { id: 'about', label: 'About' },
  { id: 'education', label: 'Education' },
  { id: 'skills', label: 'Skills' },
  { id: 'projects', label: 'Projects' },
  { id: 'resume', label: 'Resume' },
  { id: 'contact', label: 'Contact' },
] as const;
