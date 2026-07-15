package org.example.dao;

import org.example.config.Conexion;
import org.example.modelo.Alumno;
import org.example.modelo.Profesor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProfesorDAO {

    public boolean registrarProfesor(Profesor profesor) {
        boolean registrado = false;
        String sql = "INSERT INTO maestros VALUES (?,?,?,?,?)";
        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql)) {
            stm.setInt(1, profesor.getNumExpediente());
            stm.setString(2, profesor.getNombre());
            stm.setString(3, profesor.getCurp());
            stm.setString(4, profesor.getPuesto());
            stm.setDouble(5, profesor.getSueldo());
            stm.executeUpdate();
            System.out.println("Profesor registrado correctamente.");

        } catch (SQLException err) {
            System.out.println("Error al registrar profesor: " + err.getMessage());
        }

        return registrado;
    }

    public ArrayList<Profesor> extraerProfesor() {
        ArrayList<Profesor> profesores = new ArrayList<Profesor>();
        String sql = "SELECT * FROM maestros";
        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql);) {
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                Profesor profesor = new Profesor();
                profesor.setNumExpediente(rs.getInt("numExpediente"));
                profesor.setNombre(rs.getString("nombre"));
                profesor.setCurp(rs.getString("curp"));
                profesor.setPuesto(rs.getString("puesto"));
                profesor.setSueldo(rs.getDouble("sueldo"));
                profesores.add(profesor);
            }
        } catch (Exception err) {
            System.out.println("Error al extraer a los profesores" + err.getMessage());
        }
        return profesores;
    }

    public boolean actulizar(Profesor profesor) {
        boolean actualizado = false;
        String sql = "UPDATE maestros SET nombre=?, curp=?, puesto=?, sueldo=? WHERE numExpediente=?";
        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql);) {
            stm.setString(1, profesor.getNombre());
            stm.setString(2, profesor.getCurp());
            stm.setString(3, profesor.getPuesto());
            stm.setDouble(4, profesor.getSueldo());
            stm.setInt(5, profesor.getNumExpediente());
            int registrosAfectados = stm.executeUpdate();
            if (registrosAfectados > 0) {
                System.out.println("Profesor actualizado correctamente");
                actualizado = true;
            } else {
                System.out.println("El número de expediente del profesor no se encontró");
            }

        } catch (SQLException err) {
            System.out.println("Error al actualizar al profesor " + err);
        }
        return actualizado;
    }

    public boolean borrar(int numExpediente){
        boolean eliminado = false;
        String sql = "DELETE FROM maestros WHERE numExpediente=?";
        try(Connection conexion = Conexion.conectar();
            PreparedStatement stm = conexion.prepareStatement(sql)){
            stm.setInt(1, numExpediente);
            if(stm.executeUpdate()>0){
                eliminado = true;
                System.out.println("Profesor eliminado correctamente.");
            }else{
                System.out.println("No existe un profesor con ese número de expediente.");
            }
        }catch(SQLException e){
            System.out.println("Error: "+e.getMessage());
        }
        return eliminado;
    }

    public Profesor buscarProfesor(int numExpediente){
        Profesor profesor = null;
        String sql = "SELECT * FROM maestros WHERE numExpediente=?";
        try(Connection conexion = Conexion.conectar();
            PreparedStatement stm = conexion.prepareStatement(sql)){
            stm.setInt(1, numExpediente);
            ResultSet rs = stm.executeQuery();
            if(rs.next()){
                profesor = new Profesor();
                profesor.setNumExpediente(rs.getInt("numExpediente"));
                profesor.setNombre(rs.getString("nombre"));
                profesor.setCurp(rs.getString("curp"));
                profesor.setPuesto(rs.getString("puesto"));
                profesor.setSueldo(rs.getDouble("sueldo"));
            }
        }catch(SQLException e){
            System.out.println("Error: " + e.getMessage());
        }
        return profesor;
    }
}
