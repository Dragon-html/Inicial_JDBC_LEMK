package org.example;


import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;


public class menu_principal {
    public static void menu() throws SQLException, ClassNotFoundException {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        DAO dao = new DAO();
        InterfazUser interfaz = new InterfazUser();



        do{
            System.out.println("1: Agregar alumno");
            System.out.println("2: Agregar sobre");
            System.out.println("3: Leer alumnos");
            System.out.println("4: Leer sobres");;
            System.out.println("5:");
            System.out.println("6: Salir");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch(opcion){
                case 1:
                    interfaz.PedirAlumno();
                    break;

                case 2:
                    interfaz.PedirSobre();
                    break;

                case 3:
                    try {
                        for (AlumnoContenido alumno : dao.mostrarAlumnos()) {
                            System.out.println(alumno);
                        }
                    } catch (SQLException | ClassNotFoundException e) {
                        System.out.println("Error al leer alumnos: " + e.getMessage());
                    }
                    break;

                case 4:

                    System.out.println("Introduce el ciclo que deseas consultar:");
                    String ciclo = scanner.nextLine();

                    try {
                        for (SobreContenido sobre : dao.mostrarSobres(ciclo)) {
                            System.out.println(sobre);
                        }
                    } catch (SQLException | ClassNotFoundException e) {
                        System.out.println("Error al leer sobres: " + e.getMessage());
                    }

                    break;

                case 5:

                    break;





            }
        }while(opcion <= 5);
    }


}
