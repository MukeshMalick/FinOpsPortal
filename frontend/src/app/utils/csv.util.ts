export function arrayToCsv(rows: any[]): string {
  if (!rows || rows.length === 0) return '';
  const keys = Object.keys(rows[0]);
  const header = keys.join(',');
  const lines = rows.map(r => keys.map(k => {
    const v = r[k] == null ? '' : String(r[k]).replace(/"/g, '""');
    return '"' + v + '"';
  }).join(','));
  return [header].concat(lines).join('\n');
}

export function downloadCsv(filename: string, rows: any[]) {
  const csv = arrayToCsv(rows);
  const blob = new Blob([csv], { type: 'text/csv;charset=utf-8;' });
  const link = document.createElement('a');
  const url = URL.createObjectURL(blob);
  link.setAttribute('href', url);
  link.setAttribute('download', filename);
  link.style.visibility = 'hidden';
  document.body.appendChild(link);
  link.click();
  document.body.removeChild(link);
}
