package com.example.demo.service;

import com.example.demo.model.Cursos;
import com.example.demo.model.DetalleCurso;
import com.example.demo.model.TipoSuscripcion;
import com.example.demo.model.Usuario;
import com.example.demo.repository.CursosRepository;
import com.example.demo.repository.DetalleCursoRepository;
import com.example.demo.repository.TipoSuscripcionRepository;
import com.example.demo.repository.UsuarioRepository;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@ConditionalOnProperty(name = "app.seed.enabled", havingValue = "true")
public class SeedDataService implements ApplicationRunner {
    private final UsuarioRepository usuarios;
    private final CursosRepository cursos;
    private final DetalleCursoRepository detalles;
    private final TipoSuscripcionRepository tiposSuscripcion;

    public SeedDataService(UsuarioRepository usuarios, CursosRepository cursos, DetalleCursoRepository detalles,
            TipoSuscripcionRepository tiposSuscripcion) {
        this.usuarios = usuarios;
        this.cursos = cursos;
        this.detalles = detalles;
        this.tiposSuscripcion = tiposSuscripcion;
    }

    @Override
    @Transactional(rollbackFor = IOException.class)
    public void run(ApplicationArguments args) throws IOException {
        cargarUsuarios();
        cargarCursos();
        cargarDetallesCursos();
        cargarTiposSuscripcion();
    }

    private void cargarUsuarios() throws IOException {
        var archivo = new ClassPathResource("seed/usuarios.csv");
        try (var lector = new BufferedReader(new InputStreamReader(archivo.getInputStream(), StandardCharsets.UTF_8))) {
            if (!"nombre,email,password,telefono".equals(lector.readLine())) {
                throw new IOException("Cabecera incorrecta en seed/usuarios.csv");
            }
            String fila;
            int numeroLinea = 1;
            while ((fila = lector.readLine()) != null) {
                numeroLinea++;
                if (fila.isBlank()) {
                    continue;
                }
                String[] campos = fila.split(",", -1);
                if (campos.length != 4 || campos[0].isBlank() || campos[1].isBlank() || campos[3].isBlank()
                        || !campos[2].matches("\\$2[aby]\\$[0-9]{2}\\$[./A-Za-z0-9]{53}")) {
                    throw new IOException("Fila inválida en seed/usuarios.csv, línea " + numeroLinea);
                }
                String email = campos[1].strip();
                if (usuarios.existsByEmailIgnoreCase(email)) {
                    usuarios.completarPasswordDePrueba(email, campos[2]);
                    continue;
                }
                Usuario usuario = new Usuario();
                usuario.setNombre(campos[0].strip());
                usuario.setEmail(email);
                usuario.setPassword(campos[2]);
                usuario.setTelefono(campos[3].strip());
                usuarios.save(usuario);
            }
        }
    }

    private void cargarCursos() throws IOException {
        var archivo = new ClassPathResource("seed/cursos.csv");
        try (var lector = new BufferedReader(new InputStreamReader(archivo.getInputStream(), StandardCharsets.UTF_8))) {
            if (!"nombre,nivel".equals(lector.readLine())) {
                throw new IOException("Cabecera incorrecta en seed/cursos.csv");
            }
            String fila;
            int numeroLinea = 1;
            while ((fila = lector.readLine()) != null) {
                numeroLinea++;
                if (fila.isBlank()) {
                    continue;
                }
                String[] campos = fila.split(",", -1);
                if (campos.length != 2 || campos[0].isBlank() || campos[1].isBlank()) {
                    throw new IOException("Fila inválida en seed/cursos.csv, línea " + numeroLinea);
                }
                String nombre = campos[0].strip();
                String nivel = campos[1].strip();
                if (!cursos.existsByNombreIgnoreCaseAndNivelIgnoreCase(nombre, nivel)) {
                    Cursos curso = new Cursos();
                    curso.setNombre(nombre);
                    curso.setNivel(nivel);
                    cursos.save(curso);
                }
            }
        }
    }
    private void cargarTiposSuscripcion() throws IOException {
        var archivo = new ClassPathResource("seed/tipoSuscripcion.csv");
        try (var lector = new BufferedReader(new InputStreamReader(archivo.getInputStream(), StandardCharsets.UTF_8))) {
            if (!"nombre,descripcion,periocidad,precio".equals(lector.readLine())) {
                throw new IOException("Cabecera incorrecta en seed/tipoSuscripcion.csv");
            }
            String fila;
            int numeroLinea = 1;
            while ((fila = lector.readLine()) != null) {
                numeroLinea++;
                if (fila.isBlank()) {
                    continue;
                }
                String[] campos = fila.split(",", -1);
                String error = "Fila inválida en seed/tipoSuscripcion.csv, línea " + numeroLinea;
                if (campos.length != 4 || campos[0].isBlank() || campos[1].isBlank() || campos[2].isBlank()) {
                    throw new IOException(error);
                }
                double precio;
                try {
                    precio = Double.parseDouble(campos[3].strip());
                } catch (NumberFormatException e) {
                    throw new IOException(error, e);
                }
                if (!Double.isFinite(precio) || precio < 0) {
                    throw new IOException(error);
                }
                String nombre = campos[0].strip();
                if (!tiposSuscripcion.existsByNombreIgnoreCase(nombre)) {
                    TipoSuscripcion tipo = new TipoSuscripcion();
                    tipo.setNombre(nombre);
                    tipo.setDescripcion(campos[1].strip());
                    tipo.setPeriocidad(campos[2].strip());
                    tipo.setPrecio(precio);
                    tiposSuscripcion.save(tipo);
                }
            }
        }
    }

    private void cargarDetallesCursos() throws IOException {
        var archivo = new ClassPathResource("seed/detalleCursos.csv");
        try (var lector = new BufferedReader(new InputStreamReader(archivo.getInputStream(), StandardCharsets.UTF_8))) {
            String cabecera = lector.readLine();
            if (cabecera == null || !"duracionHoras,dias,horas,cupo".equals(cabecera.replaceAll("\\s+", ""))) {
                throw new IOException("Cabecera incorrecta en seed/detalleCursos.csv");
            }
            String fila;
            int numeroLinea = 1;
            while ((fila = lector.readLine()) != null) {
                numeroLinea++;
                if (fila.isBlank()) {
                    continue;
                }
                String[] campos = fila.split(",", -1);
                String error = "Fila inválida en seed/detalleCursos.csv, línea " + numeroLinea;
                if (campos.length != 4 || campos[1].isBlank()) {
                    throw new IOException(error);
                }
                String[] horario = campos[2].split("-", -1);
                if (horario.length != 2) {
                    throw new IOException(error);
                }
                try {
                    int duracion = Integer.parseInt(campos[0].strip());
                    String dias = campos[1].strip();
                    LocalTime inicio = LocalTime.parse(horario[0].strip());
                    LocalTime fin = LocalTime.parse(horario[1].strip());
                    int cupo = Integer.parseInt(campos[3].strip());
                    if (duracion < 1 || duracion >= 24 || cupo < 0 || !inicio.plusHours(duracion).equals(fin)) {
                        throw new IOException(error);
                    }
                    if (!detalles.existsByCursoIsNullAndDiasIgnoreCaseAndHorasAndDuracionHoras(dias, inicio, duracion)) {
                        DetalleCurso detalle = new DetalleCurso();
                        detalle.setDuracionHoras(duracion);
                        detalle.setDias(dias);
                        detalle.setHoras(inicio);
                        detalle.setCupo(cupo);
                        detalles.save(detalle);
                    }
                } catch (NumberFormatException | DateTimeParseException e) {
                    throw new IOException(error, e);
                }
            }
        }
    }
}
