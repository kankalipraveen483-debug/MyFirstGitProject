import { EDUCATION, PLACEHOLDERS, PROFILE, PROJECTS, SKILLS } from '../data/portfolioData';

function escapePdfText(text: string): string {
  return text.replace(/\\/g, '\\\\').replace(/\(/g, '\\(').replace(/\)/g, '\\)');
}

function wrapLine(text: string, maxChars: number): string[] {
  const words = text.split(' ');
  const lines: string[] = [];
  let current = '';

  for (const word of words) {
    const candidate = current ? `${current} ${word}` : word;
    if (candidate.length <= maxChars) {
      current = candidate;
    } else {
      if (current) lines.push(current);
      current = word;
    }
  }
  if (current) lines.push(current);
  return lines;
}

/**
 * Generates a valid, standards-compliant PDF 1.4 Blob containing
 * a formatted placeholder resume for Praveen Kankali with zero external dependencies.
 */
export function buildPlaceholderResumePdfBlob(): Blob {
  const commands: string[] = [];
  let y = 760;

  const drawText = (text: string, size: number, bold = false, x = 52) => {
    const font = bold ? '/F2' : '/F1';
    commands.push(`BT ${font} ${size} Tf ${x} ${y} Td (${escapePdfText(text)}) Tj ET`);
  };

  const addGap = (pts: number) => {
    y -= pts;
  };

  // Header
  drawText(PROFILE.name, 22, true);
  addGap(20);
  drawText(PROFILE.subtitle, 11, false);
  addGap(16);
  drawText(
    `Email: ${PLACEHOLDERS.email}  |  GitHub: ${PLACEHOLDERS.githubDisplay}`,
    9.5,
    false
  );
  addGap(14);
  drawText(
    `LinkedIn: ${PLACEHOLDERS.linkedinDisplay}  |  ${PLACEHOLDERS.location}`,
    9.5,
    false
  );
  addGap(16);
  drawText('[PLACEHOLDER RESUME TEMPLATE - REPLACE WITH YOUR ACTUAL CV]', 9, true);
  addGap(24);

  // Summary
  drawText('PROFILE SUMMARY', 12, true);
  addGap(15);
  for (const line of wrapLine(PROFILE.aboutBio, 84)) {
    drawText(line, 10);
    addGap(14);
  }
  addGap(12);

  // Education
  drawText('EDUCATION', 12, true);
  addGap(15);
  drawText(`${EDUCATION.degree} in ${EDUCATION.specialization}`, 10.5, true);
  addGap(14);
  drawText(`${EDUCATION.institution}  |  ${EDUCATION.status}`, 10);
  addGap(14);
  for (const line of wrapLine(EDUCATION.summary, 84)) {
    drawText(line, 9.5);
    addGap(13);
  }
  addGap(12);

  // Skills
  drawText('TECHNICAL SKILLS', 12, true);
  addGap(15);
  const skillsLine = SKILLS.map((s) => `${s.name} (${s.level})`).join('  |  ');
  for (const line of wrapLine(skillsLine, 84)) {
    drawText(line, 10);
    addGap(14);
  }
  addGap(12);

  // Projects
  drawText('PROJECTS', 12, true);
  addGap(16);
  for (const project of PROJECTS) {
    drawText(project.title, 10.5, true);
    addGap(13);
    for (const line of wrapLine(project.description, 82)) {
      drawText(`- ${line}`, 9.5, false, 60);
      addGap(13);
    }
    addGap(6);
  }

  const streamContent = commands.join('\n');

  const objects: string[] = [
    '1 0 obj\n<< /Type /Catalog /Pages 2 0 R >>\nendobj\n',
    '2 0 obj\n<< /Type /Pages /Kids [3 0 R] /Count 1 >>\nendobj\n',
    '3 0 obj\n<< /Type /Page /Parent 2 0 R /MediaBox [0 0 612 792] /Contents 4 0 R /Resources << /Font << /F1 5 0 R /F2 6 0 R >> >> >>\nendobj\n',
    `4 0 obj\n<< /Length ${streamContent.length} >>\nstream\n${streamContent}\nendstream\nendobj\n`,
    '5 0 obj\n<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica >>\nendobj\n',
    '6 0 obj\n<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica-Bold >>\nendobj\n',
  ];

  let pdf = '%PDF-1.4\n';
  const offsets: number[] = [0];
  for (const obj of objects) {
    offsets.push(pdf.length);
    pdf += obj;
  }

  const xrefOffset = pdf.length;
  pdf += `xref\n0 ${objects.length + 1}\n`;
  pdf += '0000000000 65535 f \n';
  for (let i = 1; i < offsets.length; i++) {
    pdf += `${String(offsets[i]).padStart(10, '0')} 00000 n \n`;
  }
  pdf += `trailer\n<< /Size ${objects.length + 1} /Root 1 0 R >>\nstartxref\n${xrefOffset}\n%%EOF`;

  return new Blob([pdf], { type: 'application/pdf' });
}

export function downloadPlaceholderResumePdf(): void {
  const blob = buildPlaceholderResumePdfBlob();
  const url = URL.createObjectURL(blob);
  const link = document.createElement('a');
  link.href = url;
  link.download = 'Praveen_Kankali_Resume_Placeholder.pdf';
  document.body.appendChild(link);
  link.click();
  document.body.removeChild(link);
  setTimeout(() => URL.revokeObjectURL(url), 1000);
}
