# Onyx Remote Job Board — Spring Boot marketplace platform reference implementation

Need a self-hosted marketplace platform? **Onyx Remote Job Board** is the open-source answer: a Spring Boot project you can clone, run, and own. We will build a server-rendered web application for browsing remote tech job listings. Every Onyx Remote Job Board line of code is here — no stripped demo, no paywalled features. Apache-2.0-licensed; [remix Onyx Remote Job Board on cenius.ai](https://cenius.ai/marketplace/p/onyx-remote-job-board?ref=gh&utm_campaign=onyx-remote-job-board-spring-boot) for a bespoke custom version.


[![License: Apache 2.0](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](LICENSE) ![Stack](https://img.shields.io/badge/Stack-Spring%20Boot-3b82f6) [![Built with cenius.ai](https://img.shields.io/badge/Built%20with-cenius.ai-8b5cf6)](https://cenius.ai)

[![Open in cenius.ai](https://img.shields.io/badge/▶%20Open%20%26%20edit%20in-cenius.ai-8b5cf6?style=for-the-badge)](https://cenius.ai/marketplace/p/onyx-remote-job-board?ref=gh&utm_campaign=onyx-remote-job-board-spring-boot)

> **▶ [Open & edit in cenius.ai](https://cenius.ai/marketplace/p/onyx-remote-job-board?ref=gh&utm_campaign=onyx-remote-job-board-spring-boot)** — one click to an editable workspace: describe changes in plain English, get an instant preview, one-click deploy and host. Modifications made on the platform come with full rebrand & relicense rights.

_Local clone? See [Quick start](#quick-start) below. cenius.ai is the zero-setup path._

## Demo

![Onyx Remote Job Board — marketplace platform](.github/media/poster.png)

![Onyx Remote Job Board demo — marketplace platform built with Spring Boot](.github/media/hero_flagship.gif)

▶ **[Video walkthrough](https://cenius.ai/marketplace/p/onyx-remote-job-board?ref=gh&utm_campaign=onyx-remote-job-board-spring-boot)** — see the app in action on the cenius.ai project page · [MP4 file](.github/media/demo.mp4)

## Screenshots

<img src=".github/media/shot-1.png" width="32%" alt="Onyx Remote Job Board marketplace platform screenshot 1"/> <img src=".github/media/shot-2.png" width="32%" alt="Onyx Remote Job Board marketplace platform screenshot 2"/> <img src=".github/media/shot-3.png" width="32%" alt="Onyx Remote Job Board marketplace platform screenshot 3"/>

## Quick start

```bash
./install.sh   # installs dependencies + seeds demo data
```

See [`INSTALL.md`](INSTALL.md) for full setup and usage instructions.

## Usage guide

Once the application is running (see [Installation](INSTALL.md)), you can interact with it via a web browser or command-line tools.

### Main Pages

- **Job Board Home** – Visit `http://localhost:8080` to browse remote tech job listings. The default page shows a curated list of openings.
- **About** – Access `http://localhost:8080/about` for additional information about the board.
- **Error Handling** – Invalid paths display a generic error page (templated in `src/main/resources/templates/error.html`).

All pages are server‑side rendered with Thymeleaf and do not expose a REST API.

#### cURL Examples

```bash
## Fetch the home page
curl http://localhost:8080

## Fetch the about page
curl http://localhost:8080/about
```

### Customisation

The application respects the environment variables listed in `INSTALL.md`. For example, setting `PORT=3000` in your `.env` file will make the server listen on port 3000 instead of the default 8080.

### Stopping the Server

Press `Ctrl+C` in the terminal where `./mvnw spring-boot:run` was executed.

_Full guide: [`USAGE.md`](USAGE.md)_

## Features

- Browse job listings with search and filter
- View job detail
- Light/dark theme toggle
- Responsive design
- About page

## Architecture

A self-contained Spring Boot project (44 files): top-level directories include `src/`. Run `./install.sh` once to install packages and populate demo data — the app is ready to use immediately after. For environment-specific setup, see [`INSTALL.md`](INSTALL.md).

## FAQ

### Can I deploy Onyx Remote Job Board on my own infrastructure?

`git clone` + `./install.sh` gets you a running instance — the install script provisions dependencies and demo data. Full steps live in [`INSTALL.md`](INSTALL.md); nothing external is needed to try it.

### How can I customize Onyx Remote Job Board without editing code?

Open it on [cenius.ai](https://cenius.ai/marketplace/p/onyx-remote-job-board?ref=gh&utm_campaign=onyx-remote-job-board-spring-boot) and describe the changes you want in plain English — the platform modifies the app and gives you a new, downloadable build.

### How do I customise Onyx Remote Job Board's branding?

Rebranding is straightforward under the MIT license — change what you want in the source. Or [open it on cenius.ai](https://cenius.ai/marketplace/p/onyx-remote-job-board?ref=gh&utm_campaign=onyx-remote-job-board-spring-boot): the platform handles the changes and grants full rebrand rights on the result.

### What powers Onyx Remote Job Board under the hood?

Powered by Spring Boot. This repo is the real thing — full source, seed data, and all — ready to clone and start up. Highlights include responsive design.

### Is Onyx Remote Job Board free for commercial use?

It is. Apache-2.0 licensing means you can build a product on it, sell it, or use it inside a company with no fees. Details: [LICENSE](LICENSE).

## License & rebranding

Released under the [Apache License 2.0](LICENSE) (© 2026 Cenius AI) — free for personal and commercial use. The Cenius name/logo are trademarks (see NOTICE).

**Need a customized version?** [Remix this app on cenius.ai](https://cenius.ai/marketplace/p/onyx-remote-job-board?ref=gh&utm_campaign=onyx-remote-job-board-spring-boot) — modifications made on the platform come with **full rebrand & relicense rights** over your derivative.

## Built with cenius.ai

This entire application — code, design, seeded demo data — was generated on **[cenius.ai](https://cenius.ai)** from a plain-English description.

- 🚀 [Build your own app on cenius.ai](https://cenius.ai)
- 🎛️ [Remix Onyx Remote Job Board on the marketplace](https://cenius.ai/marketplace/p/onyx-remote-job-board?ref=gh&utm_campaign=onyx-remote-job-board-spring-boot) — open it in a workspace, prompt for changes, and ship your own version.

More open-source apps: [the Cenius-ai catalog](https://github.com/Cenius-ai) · [showcase index](https://github.com/Cenius-ai/showcase)
