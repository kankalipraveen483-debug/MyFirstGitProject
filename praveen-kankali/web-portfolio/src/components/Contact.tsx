import { FormEvent, useState } from 'react';
import { CheckCircle2, ExternalLink, Github, Linkedin, Mail, Send } from 'lucide-react';
import { SOCIAL_LINKS, SocialPlaceholder } from '../data/portfolioData';
import { useScrollReveal } from '../hooks/useScrollReveal';

interface ContactProps {
  onSelectPlaceholder: (item: SocialPlaceholder) => void;
}

interface FormValues {
  name: string;
  email: string;
  subject: string;
  message: string;
}

interface FormErrors {
  name?: string;
  email?: string;
  subject?: string;
  message?: string;
}

const EMAIL_REGEX = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

export function Contact({ onSelectPlaceholder }: ContactProps) {
  const { ref, isVisible } = useScrollReveal<HTMLElement>();
  const [values, setValues] = useState<FormValues>({
    name: '',
    email: '',
    subject: '',
    message: '',
  });
  const [errors, setErrors] = useState<FormErrors>({});
  const [submittedName, setSubmittedName] = useState<string | null>(null);

  const getIcon = (id: SocialPlaceholder['id']) => {
    if (id === 'github') return <Github size={20} />;
    if (id === 'linkedin') return <Linkedin size={20} />;
    return <Mail size={20} />;
  };

  const validate = (): FormErrors => {
    const next: FormErrors = {};
    if (!values.name.trim()) next.name = 'Please enter your name.';
    else if (values.name.trim().length < 2) next.name = 'Name must be at least 2 characters.';

    if (!values.email.trim()) next.email = 'Please enter your email address.';
    else if (!EMAIL_REGEX.test(values.email.trim())) next.email = 'Please enter a valid email address.';

    if (!values.subject.trim()) next.subject = 'Please enter a subject.';
    else if (values.subject.trim().length < 3) next.subject = 'Subject must be at least 3 characters.';

    if (!values.message.trim()) next.message = 'Please enter a message.';
    else if (values.message.trim().length < 10)
      next.message = 'Message must be at least 10 characters.';

    return next;
  };

  const handleSubmit = (e: FormEvent) => {
    e.preventDefault();
    const validationErrors = validate();
    if (Object.keys(validationErrors).length > 0) {
      setErrors(validationErrors);
      setSubmittedName(null);
      return;
    }

    setErrors({});
    setSubmittedName(values.name.trim());
    setValues({ name: '', email: '', subject: '', message: '' });
  };

  return (
    <section id="contact" ref={ref} className={`section reveal ${isVisible ? 'is-visible' : ''}`}>
      <div className="container">
        <div className="section-header">
          <span className="section-tag">06 // CONNECT</span>
          <h2 className="section-title">Get In Touch</h2>
          <div className="section-underline" />
          <p className="section-subtitle">
            Connect via email, GitHub, or LinkedIn, or send a direct message below. Placeholder links can be updated in{' '}
            <code style={{ color: 'var(--cyber-cyan)' }}>src/data/portfolioData.ts</code>.
          </p>
        </div>

        <div className="contact-grid">
          <div style={{ display: 'flex', flexDirection: 'column', gap: '1rem' }}>
            {SOCIAL_LINKS.map((item) => (
              <button
                key={item.id}
                type="button"
                className="glass-card contact-channel"
                style={{ textAlign: 'left', width: '100%' }}
                onClick={() => onSelectPlaceholder(item)}
              >
                <div style={{ display: 'flex', alignItems: 'center', gap: '0.9rem' }}>
                  <div className="icon-box">{getIcon(item.id)}</div>
                  <div>
                    <div style={{ display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                      <strong style={{ fontSize: '1rem' }}>{item.label}</strong>
                      <span
                        style={{
                          fontFamily: 'var(--font-mono)',
                          fontSize: '0.68rem',
                          color: 'var(--amber-warn)',
                          background: 'rgba(245, 158, 11, 0.14)',
                          padding: '2px 6px',
                          borderRadius: '6px',
                        }}
                      >
                        Placeholder
                      </span>
                    </div>
                    <span style={{ color: 'var(--text-secondary)', fontSize: '0.88rem' }}>
                      {item.displayValue}
                    </span>
                  </div>
                </div>
                <ExternalLink size={17} color="var(--text-muted)" />
              </button>
            ))}
          </div>

          <form className="glass-card" onSubmit={handleSubmit} noValidate>
            <h3
              style={{
                fontFamily: 'var(--font-display)',
                fontSize: '1.25rem',
                marginBottom: '1.1rem',
              }}
            >
              Send a Message
            </h3>

            {submittedName && (
              <div className="form-success" role="status">
                <div style={{ display: 'flex', alignItems: 'center', gap: '0.5rem', fontWeight: 700 }}>
                  <CheckCircle2 size={18} />
                  <span>Message validated and ready!</span>
                </div>
                <p style={{ marginTop: '0.35rem', color: 'var(--text-secondary)' }}>
                  Thank you, {submittedName}. Connect a backend endpoint or email service when deploying.
                </p>
              </div>
            )}

            <div className="form-group">
              <label htmlFor="contact-name" className="form-label">
                Name
              </label>
              <input
                id="contact-name"
                type="text"
                className={`form-input ${errors.name ? 'form-input--error' : ''}`}
                placeholder="Your full name"
                value={values.name}
                onChange={(e) => {
                  setValues({ ...values, name: e.target.value });
                  if (errors.name) setErrors({ ...errors, name: undefined });
                }}
              />
              {errors.name && <span className="form-error">{errors.name}</span>}
            </div>

            <div className="form-group">
              <label htmlFor="contact-email" className="form-label">
                Email
              </label>
              <input
                id="contact-email"
                type="email"
                className={`form-input ${errors.email ? 'form-input--error' : ''}`}
                placeholder="you@example.com"
                value={values.email}
                onChange={(e) => {
                  setValues({ ...values, email: e.target.value });
                  if (errors.email) setErrors({ ...errors, email: undefined });
                }}
              />
              {errors.email && <span className="form-error">{errors.email}</span>}
            </div>

            <div className="form-group">
              <label htmlFor="contact-subject" className="form-label">
                Subject
              </label>
              <input
                id="contact-subject"
                type="text"
                className={`form-input ${errors.subject ? 'form-input--error' : ''}`}
                placeholder="Project collaboration or inquiry"
                value={values.subject}
                onChange={(e) => {
                  setValues({ ...values, subject: e.target.value });
                  if (errors.subject) setErrors({ ...errors, subject: undefined });
                }}
              />
              {errors.subject && <span className="form-error">{errors.subject}</span>}
            </div>

            <div className="form-group">
              <label htmlFor="contact-message" className="form-label">
                Message
              </label>
              <textarea
                id="contact-message"
                rows={4}
                className={`form-input ${errors.message ? 'form-input--error' : ''}`}
                placeholder="Write your message..."
                value={values.message}
                onChange={(e) => {
                  setValues({ ...values, message: e.target.value });
                  if (errors.message) setErrors({ ...errors, message: undefined });
                }}
              />
              {errors.message && <span className="form-error">{errors.message}</span>}
            </div>

            <button type="submit" className="btn btn-primary" style={{ width: '100%' }}>
              <Send size={17} />
              <span>Send Message</span>
            </button>
          </form>
        </div>
      </div>
    </section>
  );
}
