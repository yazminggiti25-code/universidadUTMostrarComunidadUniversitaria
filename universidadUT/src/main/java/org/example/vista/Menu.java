package org.example.vista;

import org.example.dao.AlumnoDAO;
import org.example.modelo.Alumno;

import org.example.dao.ProfesorDAO;
import org.example.modelo.PersonaUT;
import org.example.modelo.Profesor;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Menu {
    static BufferedReader leer=new BufferedReader(new InputStreamReader(System.in));
    private static void mostrarComunidadUniversitaria(){
        ArrayList<PersonaUT> comunidadUniversitaria = new ArrayList<>();
        comunidadUniversitaria.addAll(alumnoDAO.extraerAlumnos());
        comunidadUniversitaria.addAll(profesorDAO.extraerProfesor());
        System.out.println("===== COMUNIDAD UNIVERSITARIA =====");
        for (PersonaUT persona : comunidadUniversitaria) {
            System.out.println(persona);
            // Si es Alumno
            if (persona instanceof Alumno) {
                Alumno alumno = (Alumno) persona;
                System.out.println(alumno.aprender());
                System.out.println(alumno.recibirEvaluacion());
            }
            // Si es Profesor
            if (persona instanceof Profesor) {
                Profesor profesor = (Profesor) persona;
                System.out.println(profesor.ensenar());
                System.out.println(profesor.evaluar());
            }
            System.out.println("------------------------------------------");
        }
       /* for(PersonaUT persona : comunidadUniversitaria){
            System.out.println(persona);
        }*/
    }

    static AlumnoDAO alumnoDAO = new AlumnoDAO();
    static Alumno alumno = new Alumno();

    static ProfesorDAO profesorDAO = new ProfesorDAO();
    static Profesor profesor = new Profesor();

    private static void inscribir()throws IOException{
        System.out.print("Número de expediente: ");
        alumno.setNumExpediente(Integer.parseInt(leer.readLine()));
        System.out.print("Nombre: ");
        alumno.setNombre(leer.readLine());
        System.out.print("Curp: ");
        alumno.setCurp(leer.readLine());
        System.out.print("Grupo: ");
        alumno.setGrupo(leer.readLine());
        System.out.print("Promedio: ");
        alumno.setPromedio(Double.parseDouble(leer.readLine()));
        alumnoDAO.inscribirAlumno(alumno);
    }
    private static void mostrar(){
        ArrayList<Alumno> alumnos = alumnoDAO.extraerAlumnos();
        System.out.println("-------- LISTA DE ALUMNOS ------------");
        for (Alumno alumno:alumnos){
            System.out.println(alumno);
        }
    }
    private static void actualizar() throws IOException{
        System.out.print("Número de expediente: ");
        alumno.setNumExpediente(Integer.parseInt(leer.readLine()));
        System.out.print("Nombre: ");
        alumno.setNombre(leer.readLine());
        System.out.print("CURP: ");
        alumno.setCurp(leer.readLine());
        System.out.print("Grupo: ");
        alumno.setGrupo(leer.readLine());
        System.out.print("Promedio: ");
        alumno.setPromedio(Double.parseDouble(leer.readLine()));
        alumnoDAO.actulizar(alumno);
    }
    private static void darBaja()throws IOException{
        System.out.print("Número de expediente del alumno: ");
        int expediente = Integer.parseInt(leer.readLine());
        alumnoDAO.borrar(expediente);
    }
    private static void buscar() throws IOException {
            System.out.print("Número de expediente: ");
            int expediente = Integer.parseInt(leer.readLine());
            Alumno alumno = alumnoDAO.buscar(expediente);
            if(alumno != null){
                System.out.println(alumno);
            }else{
                System.out.println("Alumno no encontrado.");
            }
    }

    // Acciones del PROFESOR
    private static void registrarProfesor() throws IOException {
        System.out.print("Número de expediente: ");
        profesor.setNumExpediente(Integer.parseInt(leer.readLine()));
        System.out.print("Nombre: ");
        profesor.setNombre(leer.readLine());
        System.out.print("CURP: ");
        profesor.setCurp(leer.readLine());
        System.out.print("Puesto: ");
        profesor.setPuesto(leer.readLine());
        System.out.print("Sueldo: ");
        profesor.setSueldo(Double.parseDouble(leer.readLine()));
        profesorDAO.registrarProfesor(profesor);
    }

    private static void mostrarProfesor(){
        ArrayList<Profesor> profesores = profesorDAO.extraerProfesor();
        System.out.println("-------- LISTA DE PROFESORES ------------");
        for (Profesor profesor:profesores){
            System.out.println(profesor);
        }
    }

    private static void actualizarProfesor() throws IOException{
        System.out.print("Número de expediente: ");
        profesor.setNumExpediente(Integer.parseInt(leer.readLine()));
        System.out.print("Nombre: ");
        profesor.setNombre(leer.readLine());
        System.out.print("CURP: ");
        profesor.setCurp(leer.readLine());
        System.out.print("Puesto: ");
        profesor.setPuesto(leer.readLine());
        System.out.print("Sueldo: ");
        profesor.setSueldo(Double.parseDouble(leer.readLine()));
        profesorDAO.actulizar(profesor);
    }

    private static void borrarProfesor() throws IOException{
        System.out.print("Número de expediente del profesor: ");
        int expediente = Integer.parseInt(leer.readLine());
        profesorDAO.borrar(expediente);
    }

    private static void buscarProfesor() throws IOException {
        System.out.print("Número de expediente: ");
        int expediente = Integer.parseInt(leer.readLine());
        Profesor profesor = profesorDAO.buscarProfesor(expediente);
        if(profesor != null){
            System.out.println(profesor);
        }else{
            System.out.println("Profesor no encontrado.");
        }
    }

    public static void menu() throws IOException {
        int salir = 0;
    while(salir !=12){
        System.out.println("1. Inscribir alumno ");
        System.out.println("2. Mostrar alumnos ");
        System.out.println("3. Actualizar un alumno ");
        System.out.println("4. Dar de baja un alumno ");
        System.out.println("5. Buscar un alumno ");
        System.out.println("6. Registrar profesor");
        System.out.println("7. Mostrar profesores");
        System.out.println("8. Actualizar un profesor ");
        System.out.println("9. Dar de baja un profesor ");
        System.out.println("10. Buscar un profesor ");
        System.out.println("11. Mostrar comunidad universitaria");
        System.out.println("12. Salir");
        System.out.println("Elije una opción: ");
        salir= Integer.parseInt(leer.readLine());
        switch (salir){
            case 1: inscribir(); break;
            case 2: mostrar(); break;
            case 3: actualizar();break;
            case 4: darBaja(); break;
            case 5: buscar();break;
            case 6: registrarProfesor();break;
            case 7: mostrarProfesor();break;
            case 8: actualizarProfesor();break;
            case 9: borrarProfesor();break;
            case 10:buscarProfesor();break;
            case 11: mostrarComunidadUniversitaria();break;
            case 12:
                System.out.println("Has salido de la aplicación");
                break;
            default:
                System.out.println("Opción incorrecta");
                break;
            }
        }
    }

}
