// Autor: Erick Sanguña
// Fecha: 28/11/2025

package modelos;

public class Estudiantes {

    // Atributos del estudiante
    private Long idEstudiante;
    private String nombre;
    private String apellido;
    private String correo;
    private String direccion;
    private String telefono;
    private Notas notas; // Relación con notas del estudiante

    public  Estudiantes() {}

    public Estudiantes(Long idEstudiante, String nombre, String apellido, String correo, String direccion, String telefono) {
        this.idEstudiante = idEstudiante;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    // Métodos getter y setter
    public Long getIdEstudiante() {
        return idEstudiante;
    }

    public void setIdEstudiante(Long idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public Notas getNotas() {
        return notas;
    }
}
