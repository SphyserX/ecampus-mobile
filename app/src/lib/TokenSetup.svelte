<script>
  import Sheet from './Sheet.svelte';
  import { app, ui, followSync } from './store.svelte.js';
  import { askNotify } from '../../../platform/notify.mjs';

  let busy = $state(false);
  let error = $state('');
  let asked = false;
  const expired = $derived(/invalidtoken/.test(app.data?.sync?.error ?? ''));
  const host = $derived(app.data?.setup?.site ? new URL(app.data.setup.site).host : 'eCampus');

  // Premier lancement sans session : la feuille s'ouvre d'elle-même, une seule fois.
  $effect(() => {
    if (!asked && app.data?.setup && !app.data.setup.tokenSet) { asked = true; ui.token = true; }
  });

  // La page de connexion d'eCampus s'ouvre dans une fenêtre dédiée : le mot de passe y est tapé sur le vrai site,
  // l'appli ne le voit jamais. Seul le jeton renvoyé à la fin est gardé, chiffré, sur ce téléphone.
  async function connect() {
    if (busy) return;
    busy = true; error = '';
    try {
      const r = await fetch('/api/token/login', { method: 'POST' });
      const j = await r.json().catch(() => ({}));
      if (!r.ok) { if (j.error !== 'Connexion annulée.') error = j.error ?? `Échec (${r.status})`; return; }
      ui.token = false;
      // Première connexion : Android demande l'autorisation d'afficher les rappels (une seule fois).
      askNotify().catch(() => {});
      followSync();
    } catch { error = 'Connexion impossible pour le moment.'; } finally { busy = false; }
  }
</script>

<Sheet open={ui.token} onclose={() => (ui.token = false)} title="Connexion à eCampus">
  {#if expired}<p class="banner err flush" role="status">Ta session eCampus a expiré : reconnecte-toi pour mettre tes données à jour. Rien n'a été effacé.</p>{/if}
  <p class="hint-p">La page de connexion de <b>{host}</b> va s'ouvrir. Tu y tapes ton identifiant et ton mot de passe <b>sur le site de l'université</b> : l'appli ne les voit pas et ne les garde pas. Elle ne garde que le jeton d'accès renvoyé à la fin, chiffré sur ce téléphone.</p>
  {#if error}<p class="banner err flush" role="alert">{error}</p>{/if}
  <button class="btn pri block" disabled={busy} onclick={connect}>{busy ? 'Connexion en cours…' : 'Ouvrir la page de connexion'}</button>
</Sheet>
