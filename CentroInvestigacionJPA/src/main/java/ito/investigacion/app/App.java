package ito.investigacion.app;

import ito.investigacion.controller.ProyectosJpaController;
import ito.investigacion.pojos.Investigadores;
import ito.investigacion.pojos.Proyectos;
import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        ProyectosJpaController controller = new ProyectosJpaController();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n MENU PROYECTOS ");
            System.out.println("1. Crear proyecto");
            System.out.println("2. Listar proyectos");
            System.out.println("3. Buscar proyecto por ID");
            System.out.println("4. Editar estado de proyecto");
            System.out.println("5. Eliminar proyecto");
            System.out.println("0. Salir");
            System.out.print("Elige una opcion: ");
            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1 -> {
                    System.out.print("Nombre del proyecto: ");
                    String nombre = sc.nextLine();
                    System.out.print("RFC del director (debe existir en investigadores): ");
                    String rfcDirector = sc.nextLine();
                    System.out.print("Estado (ej. activo, en revision, terminado): ");
                    String estado = sc.nextLine();

                    Investigadores director = new Investigadores();
                    director.setRfc(rfcDirector);

                    Proyectos nuevo = new Proyectos(nombre, director, estado);
                    controller.crear(nuevo);
                    System.out.println("Proyecto guardado correctamente con ID: " + nuevo.getIdProyecto());
                }
                case 2 -> {
                    List<Proyectos> lista = controller.listarTodos();
                    if (lista.isEmpty()) {
                        System.out.println("No hay proyectos registrados.");
                    } else {
                        for (Proyectos p : lista) {
                            System.out.println(p);
                        }
                    }
                }
                case 3 -> {
                    System.out.print("ID del proyecto a buscar: ");
                    Integer id = Integer.parseInt(sc.nextLine());
                    Proyectos p = controller.buscar(id);
                    System.out.println(p != null ? p : "Proyecto no encontrado.");
                }
                case 4 -> {
                    System.out.print("ID del proyecto a editar: ");
                    Integer id = Integer.parseInt(sc.nextLine());
                    Proyectos p = controller.buscar(id);
                    if (p != null) {
                        System.out.print("Nuevo estado: ");
                        p.setEstado(sc.nextLine());
                        controller.editar(p);
                        System.out.println("Proyecto actualizado.");
                    } else {
                        System.out.println("Proyecto no encontrado.");
                    }
                }
                case 5 -> {
                    System.out.print("ID del proyecto a eliminar: ");
                    Integer id = Integer.parseInt(sc.nextLine());
                    controller.eliminar(id);
                    System.out.println("Proyecto eliminado.");
                }
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opcion invalida.");
            }
        } while (opcion != 0);

        controller.cerrar();
        sc.close();
    }
}