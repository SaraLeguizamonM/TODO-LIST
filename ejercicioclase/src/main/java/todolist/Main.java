package todolist;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<String> pendiente = new ArrayList<>();
        ArrayList<String> completados = new ArrayList<>();


        System.out.println("Bienvenido al programa de TO-DO List!");
        String opcion;
        do{
            System.out.println("Que desea hacer?");
            System.out.println("1. Registro tareas pendientes.");
            System.out.println("2. Actualizar tareas pendientes y tareas completadas.");
            System.out.println("3. Actualizar prioridad de tareas pendientes.");

            do{
                opcion = sc.nextLine();
                switch(opcion){
                    case "1":
                        System.out.println("Escribe la tarea pendiente");
                        pendiente.add(sc.nextLine());
                        break;
                    case "2":
                        String opcion2;
                        System.out.println("Que tarea has completado?");
                        for(int i=0; i<pendiente.size(); i++){
                            System.out.println(pendiente.get(i));
                            System.out.println("Completaste la tarea??");
                            do{
                                System.out.println("si o no");
                                opcion2 = sc.nextLine().toLowerCase();
                                if( !opcion2.equals("si") && !opcion2.equals("no")){
                                    System.out.println("Opcion invalida, porfavor coloca una opcion");
                                }

                            }while(!opcion2.equals("si") && !opcion2.equals("no"));
                            if(opcion2.equals("si")){
                                completados.add(pendiente.get(i));
                                pendiente.remove(i);
                                i=i-1;
                            }
                        }
                        break;
                    case "3":

                        for(int i=0; i<pendiente.size(); i++) {
                            System.out.println(i + " " + pendiente.get(i));
                        }
                        System.out.println("Cual quieres mover?");
                        int listaDePendientes = sc.nextInt();
                        String tareaMover = pendiente.get(listaDePendientes);
                        System.out.println("A que posicion quiere moverlo?");
                        int posicionDePendientes = sc.nextInt();
                        pendiente.remove(listaDePendientes);
                        pendiente.add(posicionDePendientes, tareaMover);

                        break;
                    default:
                        System.out.println("Opcion invalida, intente nuevamente.");
                }
            }while(!opcion.equals("1") && !opcion.equals("2") && !opcion.equals("3"));

            System.out.println("Lista de pendientes: " + pendiente);
            System.out.println("Lista de completados: " + completados);

            System.out.println("Quiere hacer algo mas?");

            do{
                System.out.println("si o no");
                opcion = sc.nextLine().toLowerCase();
                if( !opcion.equals("si") && !opcion.equals("no")){
                    System.out.println("Opcion invalida, porfavor coloca una opcion");
                }

            }while(!opcion.equals("si") && !opcion.equals("no"));

        }while(opcion.equals("si"));
    }
}