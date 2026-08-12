package com.example.cvapi.service;

import com.example.cvapi.model.CvData;
import com.example.cvapi.model.Cuatrimestre;
import com.example.cvapi.model.DatosPersonales;
import com.example.cvapi.model.ExperienciaLaboral;
import com.example.cvapi.model.Habilidad;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Servicio encargado de leer y escribir los datos del CV en un archivo
 * JSON ubicado en disco (fuera del classpath, para que las escrituras
 * persistan entre ejecuciones).
 */
@Service
public class CvStorageService {

    @Value("${cv.data.file:./data/cv.json}")
    private String dataFilePath;

    private final ObjectMapper objectMapper = new ObjectMapper();

    private CvData cvData;

    @PostConstruct
    public void init() throws IOException {
        File file = new File(dataFilePath);
        if (!file.exists()) {
            file.getParentFile().mkdirs();
            cvData = new CvData();
            save();
        } else {
            cvData = objectMapper.readValue(file, CvData.class);
        }
    }

    private synchronized void save() throws IOException {
        File file = new File(dataFilePath);
        objectMapper.writerWithDefaultPrettyPrinter().writeValue(file, cvData);
    }

    // ---------- Datos personales ----------

    public DatosPersonales getDatosPersonales() {
        return cvData.getDatosPersonales();
    }

    public DatosPersonales updateDatosPersonales(DatosPersonales datosPersonales) throws IOException {
        cvData.setDatosPersonales(datosPersonales);
        save();
        return cvData.getDatosPersonales();
    }

    // ---------- Cuatrimestres (CRUD) ----------

    public List<Cuatrimestre> getAllCuatrimestres() {
        return cvData.getCuatrimestres();
    }

    public Optional<Cuatrimestre> getCuatrimestre(int numero) {
        return cvData.getCuatrimestres().stream()
                .filter(c -> c.getNumero() != null && c.getNumero() == numero)
                .findFirst();
    }

    public Cuatrimestre createCuatrimestre(Cuatrimestre nuevo) throws IOException {
        boolean existe = getCuatrimestre(nuevo.getNumero()).isPresent();
        if (existe) {
            throw new IllegalArgumentException("Ya existe un cuatrimestre con numero " + nuevo.getNumero());
        }
        cvData.getCuatrimestres().add(nuevo);
        save();
        return nuevo;
    }

    public Optional<Cuatrimestre> updateCuatrimestre(int numero, Cuatrimestre datos) throws IOException {
        Optional<Cuatrimestre> existente = getCuatrimestre(numero);
        if (existente.isEmpty()) {
            return Optional.empty();
        }
        Cuatrimestre actual = existente.get();
        actual.setHabilidadesTecnicas(datos.getHabilidadesTecnicas());
        actual.setHabilidadesBlandas(datos.getHabilidadesBlandas());
        actual.setProyectos(datos.getProyectos());
        actual.setLogros(datos.getLogros());
        save();
        return Optional.of(actual);
    }

    public boolean deleteCuatrimestre(int numero) throws IOException {
        List<Cuatrimestre> filtrados = cvData.getCuatrimestres().stream()
                .filter(c -> c.getNumero() == null || c.getNumero() != numero)
                .collect(Collectors.toList());
        boolean eliminado = filtrados.size() != cvData.getCuatrimestres().size();
        if (eliminado) {
            cvData.setCuatrimestres(filtrados);
            save();
        }
        return eliminado;
    }

    // ---------- CV completo (con filtro opcional por sección) ----------

    public CvData getCvCompleto() {
        return cvData;
    }

    /**
     * Devuelve una sección específica del CV: "datosPersonales", "cuatrimestres",
     * "habilidades" o "experienciaLaboral". Si la sección no existe, regresa null.
     */
    public Object getSeccion(String seccion) {
        return switch (seccion) {
            case "datosPersonales" -> cvData.getDatosPersonales();
            case "cuatrimestres" -> cvData.getCuatrimestres();
            case "habilidades" -> cvData.getHabilidades();
            case "experienciaLaboral" -> cvData.getExperienciaLaboral();
            default -> null;
        };
    }

    // ---------- Habilidades (CRUD independiente) ----------

    public List<Habilidad> getAllHabilidades() {
        return cvData.getHabilidades();
    }

    public Optional<Habilidad> getHabilidad(int id) {
        return cvData.getHabilidades().stream()
                .filter(h -> h.getId() != null && h.getId() == id)
                .findFirst();
    }

    public Habilidad createHabilidad(Habilidad nueva) throws IOException {
        int nuevoId = cvData.getHabilidades().stream()
                .mapToInt(h -> h.getId() == null ? 0 : h.getId())
                .max().orElse(0) + 1;
        nueva.setId(nuevoId);
        cvData.getHabilidades().add(nueva);
        save();
        return nueva;
    }

    public Optional<Habilidad> updateHabilidad(int id, Habilidad datos) throws IOException {
        Optional<Habilidad> existente = getHabilidad(id);
        if (existente.isEmpty()) {
            return Optional.empty();
        }
        Habilidad actual = existente.get();
        actual.setNombre(datos.getNombre());
        actual.setTipo(datos.getTipo());
        save();
        return Optional.of(actual);
    }

    public boolean deleteHabilidad(int id) throws IOException {
        List<Habilidad> filtradas = cvData.getHabilidades().stream()
                .filter(h -> h.getId() == null || h.getId() != id)
                .collect(Collectors.toList());
        boolean eliminado = filtradas.size() != cvData.getHabilidades().size();
        if (eliminado) {
            cvData.setHabilidades(filtradas);
            save();
        }
        return eliminado;
    }

    // ---------- Experiencia laboral (CRUD independiente) ----------

    public List<ExperienciaLaboral> getAllExperiencia() {
        return cvData.getExperienciaLaboral();
    }

    public Optional<ExperienciaLaboral> getExperiencia(int id) {
        return cvData.getExperienciaLaboral().stream()
                .filter(e -> e.getId() != null && e.getId() == id)
                .findFirst();
    }

    public ExperienciaLaboral createExperiencia(ExperienciaLaboral nueva) throws IOException {
        int nuevoId = cvData.getExperienciaLaboral().stream()
                .mapToInt(e -> e.getId() == null ? 0 : e.getId())
                .max().orElse(0) + 1;
        nueva.setId(nuevoId);
        cvData.getExperienciaLaboral().add(nueva);
        save();
        return nueva;
    }

    public Optional<ExperienciaLaboral> updateExperiencia(int id, ExperienciaLaboral datos) throws IOException {
        Optional<ExperienciaLaboral> existente = getExperiencia(id);
        if (existente.isEmpty()) {
            return Optional.empty();
        }
        ExperienciaLaboral actual = existente.get();
        actual.setEmpresa(datos.getEmpresa());
        actual.setPuesto(datos.getPuesto());
        actual.setFechaInicio(datos.getFechaInicio());
        actual.setFechaFin(datos.getFechaFin());
        actual.setDescripcion(datos.getDescripcion());
        save();
        return Optional.of(actual);
    }

    public boolean deleteExperiencia(int id) throws IOException {
        List<ExperienciaLaboral> filtradas = cvData.getExperienciaLaboral().stream()
                .filter(e -> e.getId() == null || e.getId() != id)
                .collect(Collectors.toList());
        boolean eliminado = filtradas.size() != cvData.getExperienciaLaboral().size();
        if (eliminado) {
            cvData.setExperienciaLaboral(filtradas);
            save();
        }
        return eliminado;
    }
}
