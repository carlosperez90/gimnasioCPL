# AGENTS.md

Spring Boot 4.2 app (artifact `demo`, package root `com.example.demo`): a small gym ("gimnasio") site with login, courses/classes, and subscriptions. Boot project in the "native layout" — `src/main/java`, `src/main/resources`, etc. sit directly at the repo root; there is no `demo/` source prefix.

## Commands (Windows / PowerShell)

Maven is the bundled wrapper, not a global install. Always use it from the repo root:

- `.\mvnw.cmd compile` / `.\mvnw.cmd test` / `.\mvnw.cmd start`
- Single test: `.\mvnw.cmd test -Dtest=DemoApplicationTests#contextLoads`

**JDK gotcha (verified):** `pom.xml` pins `<java.version>25</java.version>`, so the toolchain compiles with `--release 25`. The JDK installed on this machine is Temurin 17, and IDEA's project JDK is 21 (`.idea/misc.xml`) — both are below 25, so `mvnw.cmd compile` fails with `error: release version 25 not supported`. Do not treat a compile/test failure as a code bug first — check the JDK version before editing. Building or running requires a Java 25 JDK.

**Workaround (verified):** CLI override wins over the pom pin, e.g. `.\mvnw.cmd test "-Djava.version=17"` compiles and runs the whole suite (used successfully on 2026-12-01). Note the quotes around `-D...` in PowerShell. The app's own code must not then use post-17 language features (Boot layout uses `var`, union `catch`, `.strip()` — all fine at 17).

## IntelliJ IDEA + OpenCode tooling

The project is opened and managed in IntelliJ IDEA (Maven wrapper integration; Git remote `https://github.com/carlosperez90/gimnasioCPL.git`, default branch `main`).

- IDEA has a saved Spring Boot run configuration `DemoApplication` (main class `com.example.demo.DemoApplication`); the app serves at `http://localhost:8080` (e.g. `GET /cursos`).
- The JetBrains plugin's MCP server is connected as the `idea` namespace: ~100 tools callable **only from Code Mode** as `tools.idea.<tool>(...)` (e.g. `tools.idea.build_project(...)`). They are not direct tool calls.
- Most useful `idea.*` tools here:
  - `get_run_configurations` / `execute_run_configuration` — run the `DemoApplication` Spring Boot config instead of hand-launching `mvnw start`.
  - `get_file_problems` / `lint_files` — IntelliJ inspections; use as the verification step after edits (there is no linter config in the repo).
  - `search_symbol` / `search_text` / `search_regex` / `read_file` — IDE-backed lookup, safer than glob for case-sensitive Java symbols.
  - `rename_refactoring` (use `preview=true` first), `optimize_imports`, `reformat_file` — prefer these over hand-edits for renames/formatting.
  - `git_status`, changelist tools (`get_changelists`, `create_changelist`, `move_changes_to_changelist`) — IDEA changelists, not `git add`.
  - `list_database_connections` / `execute_sql_query` / `get_database_object_description` — IDEA Database plugin; handy to inspect the MySQL tables JPA generates (DB currently `mydb`; see `application.properties`).
- OpenCode side: the session shell is **PowerShell, not bash** (`ls -la` and other GNU flags fail); prefer the dedicated read/edit/write/grep/glob tools over shell, and prefix local commands with `.\` (e.g. `.\mvnw.cmd`).

## Layout and ownership

Packages mirror folder names exactly, including case: `Controller` (capital C — do not "fix" it), `service`, `repository`, `model`, `config`. Note Windows' case-insensitive filesystem: `loginController.java` holds `class LoginController` (file/class case already mismatch). Be careful with case-only renames; verify with `git ls-files`.

- `model/` — JPA entities (`@Entity` + Lombok `@Getter`/`@Setter`; Jakarta namespace: `import jakarta.persistence.*`). `repository/` — one `JpaRepository` interface per entity.
- `service/` — Spring `@Service` classes (business logic + REST services). `Controller/` — Spring Web controllers (Jakarta), not "UI controllers".
- Controllers render by returning a Thymeleaf template name (e.g. `return "cursos"`, `"formCursos"`) or `"redirect:/login"` — never HTML.

## Runtime configuration (`src/main/resources/application.properties`)

- MySQL via `mysql-connector-j`. Defaults: `jdbc:mysql://127.0.0.1:3306/mydb`, user `root`, empty password; override with `DB_URL` / `DB_USERNAME` / `DB_PASSWORD` env vars.
- `spring.jpa.hibernate.ddl-auto=update` — tables are auto-generated on startup; there are no migrations, do not hand-create SQL.
- Seed data: CSVs in `src/main/resources/seed/` (`usuarios`, `cursos`, `tipoSuscripcion`, `detalleCursos`) loaded by `SeedDataService` (an `ApplicationRunner`) when `app.seed.enabled=true`. Seeding is idempotent (existence checks). The password column in `usuarios.csv` must contain real BCrypt hashes (`$2[aby]$nn$...` regex) or seeding aborts.
- `spring.thymeleaf.prefix=file:./src/main/resources/templates/` is a **relative** path: run the app from the repo root, otherwise templates stop resolving.

## Conventions

- Login uses Spring Boot security `formLogin` (`/login`) with a `UserDetailsService` backed by `UsuarioRepository`; `SecurityConfig` permits all requests (`permitAll`).
- Code style uses bleeding-edge Java (`var`, `catch (A | B e)`, `.strip()`, Jakarta imports). Match it; do not rewrite to `org.springframework.boot.orm.jpa` imports or classic JPA getter boilerplate.
- Commit messages are Spanish with a bracket tag prefix: `[upt] breve description`.

## Testing

Only the stock `@SpringBootTest contextLoads` test exists (`src/test/java/.../DemoApplicationTests.java`); no lint, formatter, or CI config. `mvnw test` also needs the Java 25 JDK (see gotcha above).
