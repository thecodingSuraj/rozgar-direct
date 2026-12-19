
const BASE = import.meta.env.VITE_API_BASE_URL || '/api';

export const currentUser = () =>
  JSON.parse(localStorage.getItem('rd_user') || 'null');

export async function api(path, opts = {}) {
  const token = localStorage.getItem('rd_token');

  const response = await fetch(`${BASE}${path}`, {
    ...opts,
    headers: {
      'Content-Type': 'application/json',
      ...(token ? { Authorization: `Bearer ${token}` } : {}),
      ...(opts.headers || {})
    }
  });

  const data = await response.json().catch(() => ({}));

  if (!response.ok) {
    throw new Error(
      data.error || data.message || `Request failed (${response.status})`
    );
  }

  return data;
}
