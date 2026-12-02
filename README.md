<div align="center">
  <a id="top"></a>
  <p>
    <img src=".github/assets/your-ui-logo.png" alt="Your UI television logo" width="150" height="150" />
  </p>

  <h1>Your TV Friend</h1>

  <h3>Your UI — a native Android TV launcher in five selectable looks</h3>

  <p>
    A launcher for Android TV and Google TV written in plain Java, with no web views and no account.
    It replaces the home screen with a glass platter, TMDB picks, live TV inputs, weather, prices and
    a photo screensaver — the same motion, icons and navigation in every look.
  </p>

  <p>
    <a href="https://zvirox.in/projects/ytf/">Project Page</a> ·
    <a href="https://zvirox.in/downloads/ytf/">Download APK</a> ·
    <a href="https://github.com/zvirox/your-tv-friend/releases">GitHub Releases</a> ·
    <a href="#quickstart">Quickstart</a> ·
    <a href="#key-features">Features</a> ·
    <a href="#documentation">Documentation</a> ·
    <a href="#maintainer-and-ecosystem">Maintainer</a>
  </p>

  <p>
    <a href="https://github.com/zvirox/your-tv-friend/releases">
      <img src="https://img.shields.io/github/v/release/zvirox/your-tv-friend?include_prereleases&style=flat-square&label=release&labelColor=111213&color=10B981" alt="Latest Release" />
    </a>
    <a href="https://zvirox.in/projects/ytf/">
      <img src="https://img.shields.io/badge/project-zvirox.in%2Fprojects%2Fytf-3355FF?style=flat-square&labelColor=111213" alt="Project Page" />
    </a>
    <a href="https://zvirox.in/downloads/ytf/">
      <img src="https://img.shields.io/badge/download-APK%20via%20zvirox.in-3355FF?style=flat-square&labelColor=111213" alt="Download APK" />
    </a>
    <a href="LICENSE">
      <img src="https://img.shields.io/badge/License-MIT-blue.svg?style=flat-square&labelColor=111213" alt="License: MIT" />
    </a>
    <img src="https://img.shields.io/badge/Version-0.0.3-success.svg?style=flat-square&labelColor=111213" alt="Version 0.0.3" />
  </p>

  <table>
    <tr>
      <td align="right"><b>Start</b></td>
      <td align="center"><a href="#what-is-your-tv-friend">What It Is</a></td>
      <td align="center"><a href="#key-features">Features</a></td>
      <td align="center"><a href="#quickstart">Install</a></td>
    </tr>
    <tr>
      <td align="right"><b>Use</b></td>
      <td align="center"><a href="#remote-controls">Remote</a></td>
      <td align="center"><a href="#your-own-photos">My Photos</a></td>
      <td align="center"><a href="#host-tools">Host Tools</a></td>
    </tr>
    <tr>
      <td align="right"><b>Project</b></td>
      <td align="center"><a href="#documentation">Documentation</a></td>
      <td align="center"><a href="#frequently-asked-questions">FAQ</a></td>
      <td align="center"><a href="#maintainer-and-ecosystem">Maintainer</a></td>
    </tr>
  </table>
</div>

<br />

<p align="center">
  <img src=".github/assets/banner.svg" alt="Your UI: five selectable looks for Android TV, one launcher behaviour" width="100%" />
  <br />
  <sub><b>Your UI</b> — Glass UI, Material 3 Expressive, Win UI, Cyberpunk and Retro UI are the same launcher: only palette, surfaces and shape change.</sub>
</p>

---

<a id="what-is-your-tv-friend"></a>

## What Is Your TV Friend?

Factory launchers put ads, promo channels and a fixed grid between you and your apps. Your TV Friend is the **Your UI** launcher instead: a custom-drawn home screen that runs on the TV itself, in plain Java, from Android 8.0 up to Android 14 and 4K panels.

It is one launcher with five looks — Glass UI by default, plus Material 3 Expressive, Win UI, Cyberpunk and Retro UI — switched live from Settings › Theme. A look changes palette, surfaces and shape; it never changes motion, geometry, icons, navigation or type. Everything is local: no account, no telemetry and no network listener in the app.

---

<a id="key-features"></a>

## Key Features

- **Five selectable looks** — Glass UI, Material 3 Expressive, Win UI, Cyberpunk and Retro UI, each with a day/night pair blended by the existing 2 s crossfade.
- **For You picks** — three cards refreshed hourly from the streaming apps actually installed on the TV, through TMDB with your own free API key; without a key the clock, weather and price card take the row.
- **Wide and square cards** — a banner-priority hero and two square covers with provider pills, cached images and deep links to the service's own app on OK.
- **Shelf and All Apps** — hold OK to reorder the home shelf with the D-pad, or to pin and unpin an app from the full-screen five-column grid.
- **Drawer with real inputs** — HDMI 1–3, AV and USB through the TV Input Framework, plus shortcuts, weather and a Binance price card.
- **Weather and prices** — Open-Meteo conditions, feels-like, wind, six hourly slots (or five days) and city search; Binance tickers for the coins you enable.
- **Photo screensaver** — full-screen picks or your own photos with a slow Ken Burns zoom and a 3 s crossfade, a liquid-glass clock, date, weather and prices; any remote key exits.
- **My Photos** — send your own JPEG, PNG, WebP or HEIC files from a computer; the launcher crops and caches up to 100 of them, in the order sent.
- **Sleep timer** — live countdown with a small "Off in 12 min" pill over any app where the TV allows drawing over other apps, otherwise on the home screen.
- **Nine settings panes** — Home Settings, Greetings, Theme, Screensaver, Shelf, Top Buttons, Remote Buttons, Sleep Timer and About, drawn by the launcher itself.
- **26 languages** — English, Czech, Danish, German, Greek, Spanish, Finnish, French, Hindi, Indonesian, Italian, Japanese, Korean, Norwegian, Dutch, Polish, Portuguese, Romanian, Russian, Swedish, Thai, Turkish, Ukrainian, Vietnamese and Chinese (Simplified and Traditional).
- **Safe handover** — installed as a normal app; the install script only takes the Home role after the app answers, and a watchdog gives the original home screen back after three crashes in five minutes.

---

<a id="quickstart"></a>

## Quickstart

Requires Python 3.8+ on the host, a JDK 17 for the Gradle build and a TV with network ADB enabled. The host tools install their own Python dependencies from `tools/requirements.txt`.

```sh
git clone https://github.com/zvirox/your-tv-friend.git
cd your-tv-friend

python3 -m venv tools/venv
tools/venv/bin/pip install -r tools/requirements.txt

adb connect <YOUR_TV_IP>:5555
TV_HOST=<YOUR_TV_IP> ./launcher/build-and-install.sh
```

Replace `<YOUR_TV_IP>` with the TV's address on your network. The script probes the TV's SDK against the app's `minSdk`, builds the release APK, pushes it over the TV's own shell, starts the app once and only then takes the Home role. Anything unexpected — the setup wizard, an unknown launcher or Android's chooser — stops with an explanation and changes nothing.

To try the launcher without taking over Home:

```sh
cd launcher
./gradlew assembleRelease
adb install -r app/build/outputs/apk/release/app-release.apk
adb shell am start -n io.yourtv.home/.MainActivity
```

Fire TV and a few models (for example the Kalley 43G200) stay *app only*: the Home button cannot be handed over safely, and the launcher says so instead of trying.

---

<a id="remote-controls"></a>

## Remote Controls

| Button | Action |
| --- | --- |
| **D-pad UP / DOWN** | Title tabs and cards → shelf → drawer → back |
| **D-pad LEFT / RIGHT** | Cards, tabs, shelf; moves the tile in reorder mode |
| **OK** | Opens the focused app, pick, input or setting |
| **Hold OK (home shelf)** | Reorder: `← →` to move, OK to drop, Back to cancel |
| **Hold OK (All Apps)** | Pin / unpin the app on the home shelf |
| **BACK** | Closes All Apps or Settings, leaves reorder mode, returns Home |
| **Branded buttons** | Netflix, YouTube, Prime Video, Disney+… mapped per brand in Settings › Remote Buttons |
| **All Apps button** | Opens All Apps, including Xiaomi's 284 and other OEM codes |

---

<a id="your-own-photos"></a>

## Your Own Photos

`tools/photos.py` sends photos from a computer to the TV:

```sh
TV_HOST=<YOUR_TV_IP> tools/venv/bin/python -I tools/photos.py ~/Pictures/holiday/*.jpg
```

It takes JPEG, PNG, WebP and HEIC (where the TV decodes it), skips anything under 640 px on the short side and writes to the app's own folder on Android 8–10, or to the app's photo content provider on Android 11+ and Fire OS 8. The launcher imports what is waiting the next time Home, the screensaver or Settings opens: each photo is turned upright, cropped to 16:9, re-encoded at 2112×1188 as JPEG (dropping EXIF and GPS) and kept in send order, up to 100. OK on that row removes them all.

---

<a id="host-tools"></a>

## Host Tools

Everything under `tools/` talks to the TV with the project's own small ADB client, so these helpers do not need the `adb` binary — only Python 3 and a reachable TV with debugging allowed.

| Tool | What it does |
| --- | --- |
| `tools/tv.py` | ADB-over-TCP client: probe, shell commands, screenshots, key presses and batches; used by the install script. |
| `tools/b64push.py` | Pushes the APK and photos in 48 KB base64 chunks through one shell channel, verified with `md5sum`. |
| `tools/adb-closed.py` | Checks that the TV's ADB port 5555 is closed again after debugging is switched off. |
| `tools/photos.py` | Sends your own photos to the launcher over whichever path the Android version allows. |
| `tools/bench.py`, `tools/trace.py`, `tools/screendiff.py` | Frame-time benchmarks, Perfetto traces and screenshot diffs used while tuning the launcher. |
| `tools/theme.sh`, `tools/theme.ps1`, `tools/manage.py` | Helpers for working on the looks and the project's add-ons from a host machine. |

Useful build commands:

```sh
make build                        # release APK
make install TV_HOST=<TV_IP>      # build, install and take the Home role
make verify-closed TV_HOST=<TV_IP> # confirm ADB port 5555 is closed
make clean
```

---

<a id="documentation"></a>

## Documentation

- [UI_MAP.md](UI_MAP.md) — section-by-section map of every screen, with look tokens and contrast tables.
- [RULES.md](RULES.md) — the rule book: which launcher behaviour is frozen and how a change is proposed.
- [docs/architecture.md](docs/architecture.md) — process model, springs, the theme seam, drawing pipeline and measured size/memory.
- [docs/testing.md](docs/testing.md) — remote navigation matrix and ADB runbooks.
- [docs/changelog.md](docs/changelog.md) — every release, including v0.0.3.
- [docs/releases/v0.0.3.md](docs/releases/v0.0.3.md) — the rename release, install and upgrade steps.
- [docs/releases/v0.0.2.md](docs/releases/v0.0.2.md) — the last release published as Climin UI.
- [docs/roadmap.md](docs/roadmap.md) — what is planned next.

---

<a id="frequently-asked-questions"></a>

## Frequently Asked Questions

**Does the launcher need an internet connection?**
No. Navigation, settings, shelf, inputs, photos and screensaver work offline. TMDB picks, weather and prices need a connection, and picks need your own free TMDB API key; without them the clock, weather and price view is shown instead.

**Does it root the TV or change the firmware?**
No. The APK is installed as a normal app. The install script uses Android's own Home-role APIs over ADB, and the watchdog can hand Home back to the original launcher.

**Is a TMDB key required?**
No. With a key you get three hourly-refreshed picks from the apps installed on the TV; without one the home screen shows the clock, weather line and price card.

**Can I keep the stock launcher?**
Yes. Use the normal app mode in the Quickstart: the APK installs like any other app and you open **Your UI** from the app drawer without changing Home.

**Can I remove Your UI later?**
Yes. Uninstall it like any app; the install script also restores the original Home component on rollback.

---

<a id="maintainer-and-ecosystem"></a>

## Maintainer and Ecosystem

<p align="center">
  <a href="https://www.zvirox.in">
    <img src=".github/assets/zvirox-logo.png" alt="Zvirox logo" width="220" />
  </a>
</p>

<p align="center">
  <strong>Prakashpuri Gauswami (<a href="https://github.com/zvirox">@zvirox</a>)</strong><br />
  Cybersecurity Analyst &amp; SOC Practitioner · Agentic AI Builder · Blue Team &amp; SIEM · Patan, Gujarat, India
</p>

<p align="center">
  <a href="https://github.com/sponsors/zvirox">
    <img src="https://img.shields.io/badge/Sponsor-GitHub%20Sponsors-ea4aaa?style=for-the-badge&logo=githubsponsors&logoColor=white" alt="Sponsor on GitHub Sponsors" />
  </a>
  <a href="https://ko-fi.com/zvirox">
    <img src="https://img.shields.io/badge/Support-Ko--fi-ff5e5b?style=for-the-badge&logo=ko-fi&logoColor=white" alt="Support on Ko-fi" />
  </a>
</p>

I build local-first open-source Linux and Android tools under **Zvirox**. Writing real software helps me study system boundaries and security architecture hands-on while giving TV and desktop users fast tools free from subscriptions and telemetry.

### Connect and Support

- **GitHub Profile**: [github.com/zvirox](https://github.com/zvirox)
- **Website**: [www.zvirox.in](https://www.zvirox.in)
- **Project Page**: [zvirox.in/projects/ytf](https://zvirox.in/projects/ytf/)
- **Email**: [info@zvirox.in](mailto:info@zvirox.in)
- **Sponsor**: [GitHub Sponsors](https://github.com/sponsors/zvirox) · [Ko-fi](https://ko-fi.com/zvirox)
- **Socials**: [LinkedIn (`in/plgsevala`)](https://www.linkedin.com/in/plgsevala) · [YouTube (`@zvirox_in`)](https://www.youtube.com/@zvirox_in) · [Instagram (`plg.sevala`)](https://www.instagram.com/plg.sevala) · [Facebook (`plg.sevala`)](https://www.facebook.com/plg.sevala)

### Zvirox App Suite

| Application | Purpose | Repository |
| --- | --- | --- |
| **Your TV Friend** | Your UI launcher for Android TV and Google TV | [github.com/zvirox/your-tv-friend](https://github.com/zvirox/your-tv-friend) |
| **[Starship Control](https://zvirox.in/projects/sc/)** | Local-first AI desktop cockpit and floating HUD | [github.com/zvirox/starship-control](https://github.com/zvirox/starship-control) |
| **[Easy Edits Pro](https://zvirox.in/projects/eep/)** | Non-destructive multitrack video editor for Linux | [github.com/zvirox/easy-edits-pro](https://github.com/zvirox/easy-edits-pro) |

---

<a id="license"></a>

## License

Licensed under the **MIT License**. See [LICENSE](LICENSE) for details.

Your TV Friend and Your UI are independent open-source projects, not affiliated with, endorsed by or sponsored by any TV maker, platform or streaming service. Brand, model, service and app names are used only to say what the launcher works with and remain the trademarks of their owners. You run this on a TV you own, at your own risk; changing a TV's software may affect its warranty or support. Everything here is provided as is, without warranty of any kind.

[↑ Back to top](#top)
