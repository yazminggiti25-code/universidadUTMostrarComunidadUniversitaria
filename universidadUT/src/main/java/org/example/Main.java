package org.example;

import org.example.config.Conexion;
import org.example.dao.AlumnoDAO;
import org.example.modelo.Alumno;
import org.example.vista.Menu;

import java.io.IOException;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws IOException {
        Menu.menu();
    }
}

