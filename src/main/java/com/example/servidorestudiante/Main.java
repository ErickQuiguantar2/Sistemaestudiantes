// Autor: Erick Sanguña
// Fecha: 28/11/2025

package com.example.servidorestudiante;

import modelos.Estudiantes;
import modelos.Notas;
import services.EstudianteService;
import services.EstudianteServiceImplement;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

public class Main {

    public static void main(String[] args) throws IOException {

        // Lector para recibir datos por consola
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // Servicio que maneja estudiantes y notas
        EstudianteService service = new EstudianteServiceImplement();

        String nombre, apellido, correo, direccion, telefono;
        Long id, idBuscar;
        double n1, n2, n3, examen;
        int opcion;

        // Menú principal
        do {
            System.out.println("Sistema de Gestion de estudiante");
            System.out.println("1. Crear Estudiante");
            System.out.println("2. Ingresar Notas");
            System.out.println("3. Listar estudiantes");
            System.out.println("4. Buscar por ID");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = Integer.parseInt(br.readLine());

            switch (opcion){

                case 1:
                    // Ingreso de datos del estudiante
                    System.out.print("Ingrese el nombre del estudiante: ");
                    nombre = br.readLine();
                    System.out.print("Ingrese el apellido del estudiante: ");
                    apellido = br.readLine();
                    System.out.print("Ingrese el correo del estudiante: ");
                    correo = br.readLine();
                    System.out.print("Ingrese la direccion del estudiante: ");
                    direccion = br.readLine();
                    System.out.print("Ingrese el telefono del estudiante: ");
                    telefono = br.readLine();

                    // Creación del objeto Estudiantes
                    Estudiantes estudiante = new Estudiantes();
                    estudiante.setNombre(nombre);
                    estudiante.setApellido(apellido);
                    estudiante.setCorreo(correo);
                    estudiante.setDireccion(direccion);
                    estudiante.setTelefono(telefono);

                    // Registro del estudiante
                    Estudiantes registrado = service.estudiante(estudiante);
                    System.out.println("Estudiante Registrado con ID " + registrado.getIdEstudiante());
                    break;

                case 2:
                    // Ingreso y cálculo de notas
                    System.out.print("Ingrese el ID del estudiante: ");
                    id = Long.parseLong(br.readLine());
                    System.out.print("Ingrese la nota 1: ");
                    n1 = Double.parseDouble(br.readLine());
                    System.out.print("Ingrese la nota 2: ");
                    n2 = Double.parseDouble(br.readLine());
                    System.out.print("Ingrese la nota 3: ");
                    n3 = Double.parseDouble(br.readLine());
                    System.out.print("Ingrese el examen: ");
                    examen = Double.parseDouble(br.readLine());

                    // Calcular el promedio y estado
                    Notas promedio = service.calcularNotas(id, n1, n2, n3, examen);

                    if (promedio != null) {
                        System.out.printf("Promedio: %.2f\n", promedio.getPromedio());
                        System.out.println("Estado: " + promedio.getEstado());
                    } else {
                        System.out.println("Estudiante no encontrado");
                    }
                    break;

                case 3:
                    // Listar todos los estudiantes registrados
                    List<Estudiantes> estudiantes = service.listar();
                    System.out.println("\nLista de Estudiantes:");
                    for (Estudiantes e : estudiantes) {
                        System.out.println("Id Estudiante: " + e.getIdEstudiante());
                        System.out.println("Nombre Estudiante: " + e.getNombre());
                        System.out.println("Apellido Estudiante: " + e.getApellido());
                        System.out.println("Correo Estudiante: " + e.getCorreo());
                        System.out.println("Direccion Estudiante: " + e.getDireccion());
                        System.out.println("Telefono Estudiante: " + e.getTelefono());
                        System.out.println("---------------------");
                    }
                    break;

                case 4:
                    // Buscar un estudiante por su ID
                    System.out.print("Ingrese el ID del estudiante a buscar: ");
                    idBuscar = Long.parseLong(br.readLine());
                    Estudiantes estudianteEncontrado = service.buscarPorId(idBuscar);

                    if (estudianteEncontrado != null) {
                        System.out.println("Estudiante Encontrado:");
                        System.out.println("ID ESTUDIANTE: " + estudianteEncontrado.getIdEstudiante());
                        System.out.println("Nombre: " + estudianteEncontrado.getNombre());
                        System.out.println("Apellido: " + estudianteEncontrado.getApellido());
                        System.out.println("Email: " + estudianteEncontrado.getCorreo());
                        System.out.println("Direccion: " + estudianteEncontrado.getDireccion());
                        System.out.println("Telefono: " + estudianteEncontrado.getTelefono());

                        // Mostrar notas si existen
                        Notas notas = service.obtenerNotas(idBuscar);
                        if (notas != null) {
                            System.out.println("Notas:");
                            System.out.println("Nota 1: " + notas.getNota1());
                            System.out.println("Nota 2: " + notas.getNota2());
                            System.out.println("Nota 3: " + notas.getNota3());
                            System.out.println("Examen: " + notas.getExamen());
                            System.out.println("Promedio: " + notas.getPromedio());
                            System.out.println("Estado: " + notas.getEstado());
                        } else {
                            System.out.println("No tiene notas registradas.");
                        }

                    } else {
                        System.out.println("Estudiante con ID " + idBuscar + " no encontrado");
                    }
                    break;

                case 5:
                    System.out.println("Saliendo del Sistema...");
                    break;

                default:
                    System.out.println("Opcion no válida, intente de nuevo.");
            }

        } while (opcion != 5);
    }
}
