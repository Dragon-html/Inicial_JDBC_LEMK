package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DAO {

    public void InsertarAlumno(AlumnoContenido alumno) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO Alumno(nombre, apellidos) VALUES (?, ?)";

    try(Connection conn = Conexion.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)){

        ps.setString(1, alumno.getNombre());
        ps.setString(2, alumno.getApellidos());

        ps.executeUpdate();

    } catch (SQLException e) {
        throw new RuntimeException(e);
    }
    }


    public ArrayList<AlumnoContenido> mostrarAlumnos() throws SQLException, ClassNotFoundException {
        ArrayList<AlumnoContenido> alumnos = new ArrayList<>();
        String sql = "SELECT * FROM Alumno";

        try(Connection conn = Conexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){

            while(rs.next()){
                alumnos.add(new AlumnoContenido(rs.getString("nombre"), rs.getString("apellidos"), rs.getInt("id")));

            }



        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return alumnos;
    }

    public void InsertarSobre(SobreContenido sobre) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO Sobre(ciclo, estaCompleto, idAlumno) VALUES (?, ?, ?)";

        try(Connection conn = Conexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1, sobre.getCiclo());
            ps.setString(2, sobre.isEstaCompleto() ? "true" : "false");
            ps.setInt(3, sobre.getIdAlumno());
           // ps.setInt(4, sobre.getIdSobre()); Se autoincrementa


            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public ArrayList<SobreContenido> mostrarSobres(String ciclo) throws SQLException, ClassNotFoundException {
        ArrayList<SobreContenido> sobres = new ArrayList<>();
        String sql = "SELECT * FROM Sobre WHERE ciclo = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ciclo);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    boolean estaCompleto = "true".equalsIgnoreCase(rs.getString("estaCompleto"));

                    sobres.add(new SobreContenido(rs.getString("ciclo"),estaCompleto, rs.getInt("idSobre"), rs.getInt("idAlumno")));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return sobres;
    }

}
