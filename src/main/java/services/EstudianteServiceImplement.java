// Autor: Erick Sanguña
// Fecha: 28/11/2025

package services;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import modelos.Estudiantes;
import modelos.Notas;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@WebService(endpointInterface = "services.EstudianteService", serviceName = "EstudianteService")
public class EstudianteServiceImplement implements EstudianteService {

    // Lista en memoria para almacenar estudiantes
    private static final List<Estudiantes> estudiantes = new ArrayList<>();

    // Lista en memoria para almacenar notas
    private static final List<Notas> notasList = new ArrayList<>();

    // Generador automático de ID
    private static final AtomicLong idGenerado = new AtomicLong();

    @WebMethod
    @Override
    public List<Estudiantes> listar() {
        return estudiantes;
    }

    @WebMethod
    @Override
    public Estudiantes estudiante(Estudiantes estudiante) {
        estudiante.setIdEstudiante(idGenerado.incrementAndGet());
        estudiantes.add(estudiante);
        return estudiante;
    }

    @WebMethod
    @Override
    public Notas calcularNotas(Long idEstudiante, double n1, double n2, double n3, double examen) {

        // Buscar estudiante por ID
        Estudiantes estudiante = estudiantes.stream()
                .filter(e -> e.getIdEstudiante().equals(idEstudiante))
                .findFirst()
                .orElse(null);

        if (estudiante == null) {
            return null;
        }

        // Calcular el promedio ponderado
        double promedio = n1 * 0.22 + n2 * 0.22 + n3 * 0.22 + examen * 0.34;

        // Determinar estado
        String estado;
        if (promedio >= 7.0) {
            estado = "Aprobado";
        } else if (promedio < 3.6 && promedio <= 6.99) {
            estado = "Reprobado";
        } else {
            estado = "Reprovado";
        }

        // Crear objeto Notas y guardarlo
        Notas notas = new Notas();
        notas.setIdEstudiante(idEstudiante);
        notas.setNota1(n1);
        notas.setNota2(n2);
        notas.setNota3(n3);
        notas.setExamen(examen);
        notas.setPromedio(promedio);
        notas.setEstado(estado);

        notasList.add(notas);
        return notas;
    }

    @WebMethod
    @Override
    public Estudiantes buscarPorId(Long idEstudiante) {
        return estudiantes.stream()
                .filter(e -> e.getIdEstudiante().equals(idEstudiante))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Notas obtenerNotas(Long idEstudiante) {
        return notasList.stream()
                .filter(n -> n.getIdEstudiante().equals(idEstudiante))
                .findFirst()
                .orElse(null);
    }
}
