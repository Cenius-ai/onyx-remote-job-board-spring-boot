# Onyx — Installation Guide

## One-command setup

```bash
bash install.sh
```

This downloads fonts, compiles the application, and exits. It is safe to re-run (idempotent).

## What it does

1. Downloads the Onest font family (300–700 weights) from Google Fonts into `src/main/resources/static/fonts/`
2. Runs `sh mvnw -q -DskipTests package` to compile the Spring Boot application

## Prerequisites

- JDK 21 (or 17+)
- Internet access (for Maven dependency resolution and font download — first run only)

## Running the application

```bash
sh mvnw -q spring-boot:run
```

Or use the pre-built jar:

```bash
java -jar target/onyx-1.0.0.jar
```

Open http://localhost:8080 in your browser.

## Configuration

All configuration lives in `src/main/resources/application.properties`. No `.env` file is required — sensible defaults are provided:

- **Server port**: `8080` (override with `PORT` environment variable)
- **Database**: H2 file-based at `./data/onyx` (auto-created on first run)
- **Theme**: Dark mode by default (toggle persists in localStorage)

## Seed data

15 curated remote tech job listings are seeded automatically on first boot. The seed is idempotent — subsequent boots detect existing data and skip.
