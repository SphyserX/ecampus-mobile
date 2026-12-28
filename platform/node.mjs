// Plateforme de test sous Node : SQLite intégré (node:sqlite) et réseau par fetch vers le faux eCampus.
// Le token est gardé dans une variable du module, comme le ferait le stockage natif.
import { DatabaseSync } from 'node:sqlite';
import { mkdir, rename, rm, stat, readFile } from 'node:fs/promises';
import { createWriteStream } from 'node:fs';
import { dirname, join } from 'node:path';
import { Readable } from 'node:stream';
import { pipeline } from 'node:stream/promises';

export function nodeDriver(path = ':memory:') {
  const db = new DatabaseSync(path);
  db.exec('PRAGMA foreign_keys = ON');
  return {
    exec: async (sql) => { db.exec(sql); },
    run: async (sql, params) => { const r = db.prepare(sql).run(...params); return { changes: Number(r.changes) }; },
    all: async (sql, params) => db.prepare(sql).all(...params).map((r) => ({ ...r })),
    begin: async () => db.exec('BEGIN'),
    commit: async () => db.exec('COMMIT'),
    rollback: async () => db.exec('ROLLBACK'),
    close: async () => db.close(),
  };
}

// root : dossier des fichiers téléchargés ; net : état du réseau simulé ({ connected, metered }), modifiable par les tests.
export function nodeNet({ fetchImpl = fetch, login = null, root = null, net = { connected: true, metered: false } } = {}) {
  let token = null, site = null;
  return {
    net,
    network: async () => ({ ...net }),
    localUrl: null,
    fileExists: async (path) => { try { return (await stat(join(root, path))).isFile(); } catch { return false; } },
    deleteFile: (path) => rm(join(root, path), { force: true }),
    // Écrit d'abord dans un fichier « .part », renommé à la fin : un téléchargement coupé ne laisse jamais un fichier tronqué.
    async download(url, path) {
      if (!token) throw Object.assign(new Error('pas de jeton'), { code: 'notoken' });
      if (!net.connected) throw Object.assign(new Error('réseau'), { code: 'offline' });
      const u = new URL(url);
      u.pathname = u.pathname.replace(/^\/pluginfile\.php\//, '/webservice/pluginfile.php/');
      u.searchParams.set('token', token);
      const res = await fetchImpl(u.href);
      if (!res.ok) throw Object.assign(new Error(`HTTP ${res.status}`), { code: 'http' });
      const dest = join(root, path);
      await mkdir(dirname(dest), { recursive: true });
      await pipeline(Readable.fromWeb(res.body), createWriteStream(`${dest}.part`));
      await rename(`${dest}.part`, dest);
      return { size: (await stat(dest)).size };
    },
    hasToken: async () => !!token,
    setToken: async (t, s) => { token = t; site = s; },
    clearToken: async () => { token = null; },
    login: async (launchUrl) => (login ? login(launchUrl) : null),
    // Téléchargement sans jeton (emploi du temps) : redirections suivies à la main, 4 au plus.
    async get(url, { timeoutMs }) {
      let target = new URL(url);
      for (let hop = 0; hop < 5; hop++) {
        let res;
        try { res = await fetchImpl(target.href, { redirect: 'manual', signal: AbortSignal.timeout(timeoutMs) }); } catch (e) { throw Object.assign(new Error('réseau'), { code: e.name === 'TimeoutError' ? 'timeout' : 'network' }); }
        const loc = res.headers.get('location');
        if (res.status >= 300 && res.status < 400 && loc) { target = new URL(loc, target); continue; }
        return { status: res.status, body: await res.text() };
      }
      throw Object.assign(new Error('trop de redirections'), { code: 'network' });
    },
    // Envoi d'un fichier dans la zone brouillon de l'utilisateur ; itemid 0 crée la zone, puis on réutilise celui renvoyé.
    async upload(path, name, itemid) {
      if (!token) throw Object.assign(new Error('pas de jeton'), { code: 'notoken' });
      if (!net.connected) throw Object.assign(new Error('réseau'), { code: 'network' });
      const form = new FormData();
      form.set('token', token); form.set('filearea', 'draft'); form.set('itemid', String(itemid)); form.set('filepath', '/');
      form.set('file_1', new Blob([await readFile(join(root, path))]), name);
      const res = await fetchImpl(`${site}/webservice/upload.php`, { method: 'POST', body: form });
      const out = await res.json().catch(() => null);
      if (!res.ok || !Array.isArray(out) || !out[0]?.itemid) throw Object.assign(new Error('refusé'), { code: 'http' });
      return { itemid: out[0].itemid };
    },
    async ws(site, wsfunction, params, { timeoutMs }) {
      if (!token) throw Object.assign(new Error('pas de token'), { code: 'notoken' });
      let res;
      try {
        res = await fetchImpl(`${site}/webservice/rest/server.php`, {
          method: 'POST',
          headers: { 'content-type': 'application/x-www-form-urlencoded' },
          body: new URLSearchParams({ ...params, wstoken: token, wsfunction, moodlewsrestformat: 'json' }),
          signal: AbortSignal.timeout(timeoutMs),
        });
      } catch (e) { throw Object.assign(new Error('réseau'), { code: e.name === 'TimeoutError' ? 'timeout' : 'network' }); }
      return { status: res.status, body: await res.text() };
    },
  };
}
