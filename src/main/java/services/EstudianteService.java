// Autor: Erick Sanguña
// Fecha: 28/11/2025

package services;

import jakarta.jws.WebService;
import modelos.Estudiantes;
import modelos.Notas;

import java.util.List;

@WebService
public interface EstudianteService {

    // Metodo para listar todos los estudiantes
    List<Estudiantes> listar();

    // Registrar un estudiante
    Estudiantes estudiante(Estudiantes estudiante);

    // Calcular notas y estado del estudiante
    Notas calcularNotas(Long idEstudiante, double n1, double n2, double n3, double examen);

    // Buscar estudiante por ID
    Estudiantes buscarPorId(Long idEstudiante);

    // Obtener notas de un estudiante
    Notas obtenerNotas(Long idEstudiante);
}
