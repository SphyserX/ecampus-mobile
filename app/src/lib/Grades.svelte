<script>
  // Notes : bulletin ScoDoc rangé sur le téléphone (moyenne générale, compétences, ressources et SAÉ, détail des évaluations).
  import Icon from './Icon.svelte';
  import SettingsButton from './SettingsButton.svelte';
  import { app, ui } from './store.svelte.js';
  import { pull } from './pull.js';
  import { dayLabel, time } from './format.js';

  let data = $state(null);
  let error = $state('');
  let sem = $state(null);
  let busy = $state(false);
  let pulled = $state(0);
  let refreshError = $state('');

  $effect(() => {
    ui.rev; ui.sync;
    const q = sem ? `?sem=${encodeURIComponent(sem)}` : '';
    fetch(`/api/grades${q}`).then((r) => r.json()).then((j) => { data = j; error = ''; }).catch(() => (error = 'Impossible de charger les notes.'));
  });

  // Tirer pour actualiser : relit seulement le bulletin, sans attendre la synchro d'eCampus.
  async function refresh() {
    if (busy || !data?.status.configured) return;
    busy = true; refreshError = '';
    try {
      const r = await fetch('/api/grades/sync', { method: 'POST' });
      if (!r.ok) refreshError = (await r.json().catch(() => ({}))).error ?? 'Actualisation impossible.';
      ui.rev++;
    } finally { busy = false; }
  }

  const b = $derived(data?.bulletin ?? null);
  const fmt = (n) => (n == null ? '–' : n.toFixed(2).replace('.', ','));
  const fDate = new Intl.DateTimeFormat('fr-FR', { timeZone: 'Europe/Paris', day: 'numeric', month: 'short' });
  const date = (d) => { const t = d ? Date.parse(d) : NaN; return Number.isNaN(t) ? '' : fDate.format(new Date(t)); };
  // Sous 10 : rouge ; sous 12 : ambre (l'état de la note, jamais la matière).
  const tone = (n) => (n == null ? '' : n < 10 ? 'late' : n < 12 ? 'soon' : '');
  const graded = (m) => m.evaluations.filter((e) => e.note != null).length;
  const rank = (r) => String(r.value).replace(/ ex$/, ' ex æquo');
  const groups = $derived(b ? [['ressource', 'Ressources'], ['sae', 'SAÉ']].map(([k, label]) => ({ k, label, rows: b.modules.filter((m) => m.kind === k) })).filter((g) => g.rows.length) : []);
  const sub = $derived(b ? [b.titre, b.semestre?.annee].filter(Boolean).join(' · ') : '');
  const synced = $derived(data?.status.synced ? `Mis à jour ${dayLabel(data.status.synced, app.now).toLowerCase()}, ${time(data.status.synced)}` : '');
  const reconnect = () => { ui.keep = true; ui.token = true; };
</script>

<main class="screen page-inner" aria-label="Notes" use:pull={{ onrefresh: refresh, indicator: (v) => (pulled = v) }} style="--pull:{pulled}">
  <header class="appbar"><div class="grow"><h1>Notes</h1>{#if sub}<div class="sub">{sub}</div>{/if}</div><SettingsButton /></header>
  {#if error}<div class="empty"><b>{error}</b></div>{/if}

  {#if data && !data.status.configured}
    <div class="empty">
      <Icon name="grade" />
      <b>Notes non activées</b>
      <span>Reconnecte-toi en cochant « Garder mes identifiants » : l'appli lit ton bulletin ScoDoc (IUT de Vélizy), le garde hors ligne et te prévient à chaque nouvelle note.</span>
      <button class="btn pri gact" onclick={reconnect}>Activer les notes</button>
    </div>
  {:else if data}
    {#if data.status.blocked}
      <div class="banner err" role="status">{data.status.error} <button class="linkbtn" onclick={reconnect}>Se reconnecter</button></div>
    {:else if refreshError || data.status.error}
      <p class="banner err" role="status">Bulletin non mis à jour : {refreshError || data.status.error}</p>
    {/if}
    {#if busy}<p class="banner" role="status">Lecture du bulletin…</p>{/if}

    {#if data.semesters.length > 1}
      <div class="chipbar" role="group" aria-label="Semestre">
        {#each data.semesters as s (s.id)}
          <button class="chip" aria-pressed={(sem ?? data.semesters[0].id) === s.id} onclick={() => (sem = s.id)}>{s.titre}</button>
        {/each}
      </div>
    {/if}

    {#if b}
      {#if !b.publie}<p class="banner">Le bulletin de ce semestre n'est pas encore publié par le secrétariat.</p>{/if}
      <section class="gsum" aria-label="Moyenne générale">
        <div class="gmain">
          <span class="kind">Moyenne générale</span>
          <b class="count {tone(b.moyenne)}">{fmt(b.moyenne)}<small>/ 20</small></b>
        </div>
        {#if b.rang?.value}
          <div class="gside"><span class="kind">Rang</span><b class="count rk">{String(b.rang.value).replace(/ ex$/, '')}<small>/ {b.rang.total}</small></b></div>
        {/if}
        {#if synced}<p class="gsync">{synced}</p>{/if}
      </section>

      {#if b.ues.length}
        <h2 class="grp">Compétences <span class="n">{b.ues.length}</span></h2>
        <div class="group">
          {#each b.ues as u (u.code)}
            <div class="item">
              <div class="main"><span class="t">{u.titre}</span>{#if u.rang?.value || u.ects != null}<span class="s">{[u.rang?.value ? `Rang ${rank(u.rang)}${u.rang.total ? ` sur ${u.rang.total}` : ''}` : '', u.ects != null ? `${fmt(u.ects).replace(/,00$/, '')} ECTS` : ''].filter(Boolean).join(' · ')}</span>{/if}</div>
              <div class="when {tone(u.moyenne)}"><b>{fmt(u.moyenne)}</b>{#if u.stats?.moy != null}<small>promo {fmt(u.stats.moy)}</small>{/if}</div>
            </div>
          {/each}
        </div>
      {/if}

      {#each groups as g (g.k)}
        <h2 class="grp">{g.label} <span class="n">{g.rows.length}</span></h2>
        <div class="group">
          {#each g.rows as m (m.raw)}
            <details class="gmod">
              <summary class="item chev">
                <div class="main"><span class="t">{m.code} · {m.titre}</span><span class="s">{[graded(m) ? `${graded(m)} note${graded(m) > 1 ? 's' : ''} sur ${m.evaluations.length}` : m.evaluations.length ? 'Pas encore de note' : 'Aucune évaluation', m.computed ? 'moyenne indicative' : ''].filter(Boolean).join(' · ')}</span></div>
                <div class="when {tone(m.moyenne)}"><b>{fmt(m.moyenne)}</b>{#if m.stats?.moy != null}<small>promo {fmt(m.stats.moy)}</small>{/if}</div>
                <Icon name="chev" />
              </summary>
              {#each m.evaluations as e (e.id)}
                <div class="geval">
                  <div class="main"><span>{e.description}</span><small>{[date(e.date), e.coef != null ? `coef. ${fmt(e.coef).replace(/,00$/, '')}` : ''].filter(Boolean).join(' · ')}</small></div>
                  <div class="when {e.mark ? '' : tone(e.note)}"><b>{e.mark ?? fmt(e.note)}</b>{#if e.moy != null}<small>promo {fmt(e.moy)}</small>{/if}</div>
                </div>
              {:else}
                <p class="geval none">Aucune évaluation pour l'instant.</p>
              {/each}
            </details>
          {/each}
        </div>
      {/each}
    {:else if !data.status.error}
      <div class="empty"><Icon name="grade" /><b>Pas encore de bulletin</b><span>Il apparaît ici après la prochaine synchronisation. Tire vers le bas pour le lire tout de suite.</span></div>
    {/if}
  {/if}
</main>
