# improve.md — consejos de mejora (repo `gim`)

Verificadas por lectura del code + Maven/IDE configs el 2026-12-01.

## Toolchain (bloquea el build hoy)

- `pom.xml` fija `<java.version>25</java.version>`; la machine has JDK 17 y IDEA project-JDK 21 → `mvnw.cmd compile` fails with `error: release version 25 not supported`.
- Quick win: try `<java.version>21</java.version>` — el code only uses features from ≤17 (`var`, `catch (A | B e)`, `.strip()`). Lower the pin or install JDK 25.

## Security / Spring Security

- `SecurityConfig` uses `authorizeHttpRequests(...permitAll())`: the `USUARIO` role is set but nothing ever requires roles. Move protected endpoints (`/registroCursos`, `/registroCurso`, `/suscripcion`) to `.roleAware(...)` or remove `permitAll`.
- `DB_PASSWORD` defaults to empty with user `root` in `application.properties`. Force no default and require `DB_PASSWORD` from the environment in non-dev runs.
- Spring Security session secret is regenerated per process start: invalidates JSESSIONID on restart and breaks multi-worker. Set a fixed secret via env.
- BCrypt regex `\\$2[aby]\\$[0-9]{2}\\$[./A-Za-z0-9]{53}` is duplicated (`SecurityConfig` + `SeedDataService`) — extract a shared constant.

## Real / suspected bugs (check first)

- `CursosController.guardarInscripcion`: `inscritosCursosService.guardar(inscrito)` runs **before** `inscrito.setSuscripcion(suscripcion)`. JPA `save()` returns a (possibly new) entity; the mutation may never persist. Set `suscripcion` before `guardar`, and save the returned entity.
- `SuscripcionService.suscribir` imports `@Transactional` but never annotates: `suscribir` and `guardarInscripcion` are multi-entity saves with no transaction, so partial failures leave inconsistent data. (Compare `SeedDataService`, which uses `@Transactional(rollbackFor = IOException.class)`.)
- `catch (Exception e)` swallowing in controllers only shows a generic Spanish message — the app logs nothing. At least log the exception.
- `Gimnasio` entity + `GimnasioRepository` (`horaApertura`/`horaCierre`) exist but no service/controller uses them — either dead leftover or an unfinished feature.

## Style / consistency

- Injection style is mixed in `CursosController`: constructor params + `@Autowired` on `suscripcionService`. Pick constructor injection for services (Spring MVC has no real constructor injection for `@Controller` — verify on Spring Boot 4 — otherwise move everything to `@Autowired`).
- `Controller` folder/package uses capital `C` (`com.example.demo.Controller`) — violates the Java package convention and bites case-sensitive tools/CI. If you clean it, `idea.rename_refactoring` + `git ls-files` verify.
- `loginController.java` vs `class LoginController` (file/class case mismatch) — rename the file; case-only renames are risky on Windows, do it in IDEA or `git ls-files` check.
- `@Entity` models rely on Lombok `@Getter`/`@Setter` + snake fields — fine — but keep it consistent when adding new entities.

## Runtime config (`application.properties`)

- `spring.thymeleaf.prefix=file:./src/main/resources/templates/` is **CWD-relative**: launched from anywhere but the repo root, templates break. Prefer `classpath:/templates/` + move CSVs/templates under resources, or document the hard CWD requirement (it is already in `AGENTS.md`).
- `spring.jpa.hibernate.ddl-auto=update` regenerates schema every start; for deploys use `ddl-auto=false` + Hibernate versioned migrations instead of hand SQL.
- CSV seeding (`SeedDataService`) parses with `split(",", -1)`: names/emails containing commas explode and abort the seed. Keep field-count validation (already does) and document "no commas in seed values", or switch to a real parser.

## Testing

- Only the stock `@SpringBootTest contextLoads` exists — add tests for seeding (fixture CSVs in `src/test/resources`), login flow, and the enrollment transaction. `mvnw.cmd test -Dtest=<TestClass>#<method>`.
- `@SpringBootTest` boots the MySQL-backed app, so the test JVM must reach DB `mydb` on 127.0.0.1:3306 or point `DB_URL` to a test DB. That is the current test-prerequisite gotcha nobody wrote down.

## Misc

- Commit convention `[upt] texto en español` is a single tag for everything — consider `[fix]`, `[feat]` tags to match the history's intent.
- Bundled Bootstrap css/js under `src/main/resources/static/` are vendored duplicates; fine offline — just don't edit them, edit `estilos.css` and the app JS only.
- `improve.md` and notes files like this are not in `.gitignore` — decide whether to commit or ignore (the ignore already lists `HELP.md` and IDE files).
