package org.example;

import java.sql.SQLException;
import java.util.Scanner;


public class InterfazUser {
    DAO dao = new DAO();
    Scanner scanner = new Scanner(System.in);

    public void PedirAlumno(){

        System.out.println("Introduce el nombre del alumno: ");
            String nombre = scanner.nextLine();

        System.out.println("Introduce el apellido del alumno");
            String apellidos = scanner.nextLine();

        AlumnoContenido alumno = new AlumnoContenido(nombre, apellidos, 0);


        try{
          dao.InsertarAlumno(alumno);
            System.out.println("El alumno " + nombre + "ha sido agregado correctamente");

        } catch (SQLException e) {
            throw new RuntimeException(e);

        } catch (ClassNotFoundException e) {
            System.out.println("Error al agregar al alumno");
            throw new RuntimeException(e);
        }


    }

    public void PedirSobre() throws SQLException, ClassNotFoundException {
        try{


        System.out.println("Introduce el ciclo del sobre: ");
        String ciclo = scanner.nextLine();

        System.out.println("¿Está completo? Responde con true o false");
        boolean estaCompleto = Boolean.parseBoolean(scanner.nextLine());

        System.out.println("Introduce la id del alumno asociado: ");
        int idAlumno = scanner.nextInt();

        scanner.nextLine();


            SobreContenido sobre = new SobreContenido(ciclo, estaCompleto, 0, idAlumno);
            dao.InsertarSobre(sobre);

        System.out.println("El sobre del ciclo " + ciclo + "se ha guardado");
    } catch (Exception e) {
            System.out.println("Error al guardar el ciclo");
            throw new RuntimeException(e);
        }
        }



}
