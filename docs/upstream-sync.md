# Upstream sync log

Weekly review of ahXN00/OwnTV changes. Only improvements that do not conflict with Aura TV's own changes are taken.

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
