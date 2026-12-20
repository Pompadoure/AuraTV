# Upstream sync log

Weekly review of ahXN00/OwnTV changes. Only improvements that do not conflict with Aura TV's own changes are taken.

## 2026-12-20

Range: 59df711c..fcbea647 (17 commits, v5.2.3 released 2026-12-18). Upstream core pin moved 1.0.72 -> 1.0.73.
`CORE_SHA` is unchanged (AuraTV_Core `aura` is still based on 38f30e6).

Taken (hand-ported, no new strings; branch run of CI green: tests, lint, build):
- 32c2bf6a, channel numbers hidden in the TV Guide, Live preview caption, programme/channel menus and Search when
  Settings > Channel numbers is off. Ported without the Programme day page (Aura TV does not have it). Numbers ON is
  unchanged. Reviewed by a separate agent, no findings.

Skipped:
- 50727e0f, 220cbfff (numbers on zap cards, Sports, Home plate, startup picker, Glass preview): NEUTRAL, small, left
  for a later week; they rely on a new CompositionLocal in OwnTVShell.
- 363d5119 (audio delay when tunneling) and 98647f3a/7533cbca (auto frame rate 50/60 Hz, Free frame timing, Settings
  counts), 1ceb301c (offline-server choice, film details, Retry), c6b7b0f4 / 804d2176 / 6d6a6ed6 (WebDAV and SMB,
  music bar, Jellyfin labels), core pin 1.0.73: RISKY, need the new core APIs and strings (core merge is a separate
  task), and some new features change player and Settings behaviour.
- Docs and changelog only commits (df7181cd, 4f90a0ff, 4e924ed6, ec8ccb16, fcbea647): describe work not taken.

Last upstream commit: fcbea647

## 2026-12-13

Range: 61ef7d6a..59df711c (2 commits, v5.2.3 unreleased). Upstream core pin unchanged at 1.0.72.
`CORE_SHA` is unchanged.

Taken (hand-ported, no new strings):
- 59df711c, Multiview part: opening the grid stops the live tune, so the full-screen channel cannot start again
  behind it. Adapted after review: a CH+/- step still waiting is cancelled too, and the return from
  Home / screensaver does not re-tune while the grid is up.
  Accepted side effects, found in review by reading code, not tested: entering the grid with a kept selection may
  skip the History entry of that first channel (timing); with local timeshift on, going full screen on that channel
  from a tile may offer "Resume from buffer".

Skipped:
- 086622ae Files section, music player, Jellyfin and WebDAV downloads (RISKY): large new feature that changes
  navigation, player modes and Sources; needs newer core (database v58).
- 59df711c, "All channels" rule and rail after a playlist switch: they belong to the hide-"All channels" setting,
  which Aura TV does not have.
- 59df711c, lint cleanup and docs: no user-visible change, or describes work not taken.
- OwnTV_Core fixes named in upstream's changelog (.xz guides, LAN sync with VPN, timeshift connection release,
  Stalker and frozen-channel engine fallback): not merged into AuraTV_Core; core merge is a separate task.

Seen in review, not changed: after "full screen" on a Multiview tile, CH+/- may follow the category last picked in
the tile picker, or the channel's provider category, instead of the list first browsed (inferred from code).

Last upstream commit: 59df711c

## 2026-12-06

Range: 926b83bc..61ef7d6a (10 commits without merges, v5.2.3). Upstream core pin unchanged at 1.0.72.
`CORE_SHA` is unchanged.

Taken (both hand-ported, no new strings):
- 3e8e7806 Live TV follows the clock: the now/next card is read again when its programme turns over, and the two
  row lookups no longer cancel each other. Adapted: upstream re-reads every minute; review found that could cancel a
  running provider lookup, which core then caches as an empty guide. Stale cached answers are invalidated in the app
  because AuraTV_Core lacks upstream core fdd73589. `NowNextDueTest` covers the rule.
- 437bc4fd, plus the `PlayerHudChrome` part of 61ef7d6a: the player's info chips stay on one line.

Skipped:
- 546cc490, 4c26df5b, 3fc1ff07, 55a35625 per-profile "Save watch history", and "Allow downloads" moved out of the
  profile editor (RISKY): moves existing settings and needs newer core.
- 977e49a7 skip button "First 30 seconds": belongs to TheIntroDB, not taken (needs core 1.0.73).
- c5070427 catch-up programme length: needs core 0453d0aa (`programmeLengthMs`).
- 61ef7d6a, `safe_literals` part: classifies literals of the skipped settings page.
- 566ea196 changelog: mostly describes work not taken.
- OwnTV_Core up to 3edf94be (playback, timeshift, Stalker, watch history fixes, libmpv 2026.12.0): not merged into
  AuraTV_Core; core merge is a separate task. Known gap until then: a row whose guide comes only from the
  provider's short EPG can show an ended programme for up to five minutes (core fdd73589).

Last upstream commit: 61ef7d6a

## 2026-11-29

Range: 25698fc6..926b83bc (10 commits, v5.2.2+). Upstream core pin moved 1.0.71 -> 1.0.72 (the range also uses
1.0.73 APIs). `CORE_SHA` is unchanged.

Taken (each works with the current AuraTV_Core; none adds strings):
- f8a60167 Sports: match and league pages report focus, so the floating menu no longer opens over them (hand-port).
- d32a0afa, `StageFieldRow` part only: the keyboard is requested a frame after focus, for popup fields.
- 9b9402a7, `MoveOrderOverlay` part only: Left/Right in the Move window jump to Cancel/Save (hand-port).

Skipped:
- 70836c7d episode pictures: needs `EpisodeEntity.imageUrl` (core database v57).
- 4d1a6bce skip intro/recap/credits (TheIntroDB): needs core 1.0.73; also changes the player controls and watched state.
- 9b9402a7, rest: remote shortcuts, allowances, Stalker film handling and notices depend on that newer work or core.
  The channel-list minute refresh (candidate to hand-port later) and the Local sync / Home reload changes touch
  the Live list, `LiveStage`, shell and Home code that Aura TV customised. The Live "next" width fix targets
  `LiveEpgCard`, which Aura TV only uses for the replayed programme in its own stacked layout; not shown to occur here.
- 926b83bc close the player when a film cannot open: needs `openFailed` from the skipped Stalker work.
- d32a0afa, rest: Force 20:9 needs core `ZoomMode.forcedAspect`; Re-sync first changes the playlist menu order;
  Delete in a custom category's side panel is left out because review found focus is probably lost after deleting
  (inferred from code), the confirmation starts on Delete, and the panel gets nearly full.
- 88e54406 lint cleanup: no user-visible change, 71 files including customised ones.
- 22df4d0d, 6c2b5ce8 core pin 1.0.72: CI builds against AuraTV_Core source.
- 520f0cd9 and other changelog/user guide updates: they mostly describe features not taken.
- OwnTV_Core Stalker playback fixes (up to c5d761e5): not merged into AuraTV_Core; core merge is a separate task.

Last upstream commit: 926b83bc

## 2026-11-22

Range: 42057337..25698fc6 (30 commits, 50 files, v5.2.2+). Core pin upstream still 1.0.71.

Taken: nothing.

Skipped (same blocker as 2026-11-08/15: the app code is written against OwnTV_Core 1.0.70+, AuraTV_Core `aura` is still based on 38f30e6):
- Catch-up Archive page, "Prefer HLS for catch-up", guide/Live TV matches via core's `GuideMatches` (RISKY): needs new core APIs and strings.
- D-pad Up/Down player setting, folder subtitles, voice search / search in every alphabet, per-profile sizes, sports standings (new features): need core settings/models; touch PlayerHud, shell and Settings code.
- Downloads opens on Recordings, Home trending menu, Keep watching focus, rail Search focus (RISKY): change existing default behaviour and touch StageRail/HomeScreen/Live code that Aura TV customised.
- TV Guide keeps its category, CH+/CH- paging, Live TV hands Home to core's tuner (RISKY): rewrite the zapping/category lists where Aura TV makes zapping follow the displayed list.
- Docs, changelog, safe_literals and locales.json updates: only meaningful together with the code above.

Candidates for later once upstream core is merged into `aura`.

Last upstream commit: 25698fc6

## 2026-11-15

Range: cce761ff..42057337 (5 commits, 14 files, v5.2.2). Core pin upstream moved 1.0.70 -> 1.0.71.

Taken: nothing.

Skipped (all depend on core APIs that AuraTV_Core `aura` does not have, same blocker as 2026-11-08):
- Player title art and 4K badge (PlayerHudChrome, MovieViewModel, SeriesViewModel/SeriesScreen): needs `player.setTitleLogo`,
  `MetadataImages.logo`, `StageTitleArt` and the details' `logoPath` from newer core. Also changes the player bar layout.
- "Every showing" rules listed in Recordings (RecordingsScreen/ViewModel, DownloadsScreen): needs `SeriesRecording`,
  `observeSeriesRecordings`, `removeSeriesRule` and new strings from core 1.0.70+.
- Sports "Show likely channels" filter: needs `showLikely` in the core filter model and new strings.
- Core pin bump 1.0.71, changelog/docs and safe_literals entries: only meaningful together with the code above.

Candidates for later once upstream core is merged into `aura`.

Last upstream commit: 42057337

## 2026-11-08

Range: bc4cab5d..cce761ff (126 commits, 117 files, v5.2.1-213). Core pin upstream moved 1.0.69 -> 1.0.70.

Taken: nothing.

Skipped (all RISKY, one reason shared by the whole range):
- The new app code is written against OwnTV_Core 1.0.70 (99 commits, 306 files ahead of 38f30e6, the base of
  AuraTV_Core `aura`). Our core fork does not have those APIs, so no app change can be taken without first merging
  upstream core into `aura`, which would be a large core merge on its own and should be a separate, deliberate task.
- It rewrites the places where Aura TV differs: LiveViewModel/LiveScreen/LiveStage (zapping follows the displayed
  category list), StageRail (nav rail labels when focused), HomeScreen/HomeViewModel (Start page with Live now card and
  favourites), EpgScreen/EpgViewModel, plus Live TV category memory and "OK previews first" behaviour changes.
- Features in the range: auto start on boot/wake, Settings lock and protected profiles, profile-based restore and
  Local sync auto-sync, Program details page, two-pane channel browser, Sources button, catch-up guide past days,
  per-profile category memory, rail widening, live edge after TV off. Each is a new feature or behaviour change that
  needs the new core; candidates for later hand-porting once core is merged.

Last upstream commit: cce761ff

## 2026-11-01

Range: 2de7883a..bc4cab5d (1 commit)

Taken: nothing.

Skipped:
- bc4cab5d "Guide Back focuses the playing channel, moved items keep their place, delete asks first" (RISKY).
  It was built against OwnTV_Core 236cecaa ("core's new rule" for Moves), which AuraTV_Core (based on 38f30e6)
  does not have, so the app code would not match our core. It also rewrites the zap lists and paging in
  Live/Movies/Series view models and EpgViewModel/EpgScreen, which is exactly where Aura TV makes zapping follow
  the displayed category list, and it changes Move/sort behaviour. Worth porting by hand later, piece by piece
  (small independent parts: Downloads delete confirmation, Series "0 min" fix) once core is merged.

Last upstream commit: bc4cab5d8adb70fd4a476b8d8e007050abb295e5
