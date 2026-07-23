# Usage

Once the application is running (see [Installation](INSTALL.md)), you can interact with it via a web browser or command-line tools.

## Main Pages

- **Job Board Home** – Visit `http://localhost:8080` to browse remote tech job listings. The default page shows a curated list of openings.
- **About** – Access `http://localhost:8080/about` for additional information about the board.
- **Error Handling** – Invalid paths display a generic error page (templated in `src/main/resources/templates/error.html`).

All pages are server‑side rendered with Thymeleaf and do not expose a REST API.

### cURL Examples

```bash
# Fetch the home page
curl http://localhost:8080

# Fetch the about page
curl http://localhost:8080/about
```

## Customisation

The application respects the environment variables listed in `INSTALL.md`. For example, setting `PORT=3000` in your `.env` file will make the server listen on port 3000 instead of the default 8080.

## Stopping the Server

Press `Ctrl+C` in the terminal where `./mvnw spring-boot:run` was executed.