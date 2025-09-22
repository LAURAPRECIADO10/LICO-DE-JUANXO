package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("DELCIAS DE KATHE");
        System.out.println("Menú");
        System.out.println("1.Obleas---> 3000");
        System.out.println("2. Solteritas--->300");

        System.out.println("***¡Bienvenido! Queremos conocerte");
        String nombreCliente;
        String nombreAcompañante;
        String telefonoCliente;
        Scanner LeerTeclado=new Scanner(System.in);

        System.out.println("¿Cuál es tu nombre?");
        nombreCliente=LeerTeclado.nextLine();

        System.out.println("¿Cuál es el nombre de tu acompañante?");
        nombreAcompañante=LeerTeclado.nextLine();

        System.out.println("¿Cuál es tu número de teléfono?");
        telefonoCliente=LeerTeclado.nextLine();

        System.out.println("Tus datos recogidos: ");
        System.out.println("Su nombre es:"+nombreCliente);
        System.out.println("Su acompañante es:"+nombreAcompañante);
        System.out.println("Su teléfono es:"+telefonoCliente);

        System.out.println("Registrando tu orden:🔖");
        Integer opcionDelMenú=100;
        Integer cantidadPedidaCliente;
        Integer cantidadPedidaAcompañante;

        while (opcionDelMenú!=3){
            System.out.println("Qué producto quieres?");
            opcionDelMenú=LeerTeclado.nextInt();

            //Evaluando el pedido
            if(opcionDelMenú==1) {
                System.out.println("Elegiste Obleas");
                System.out.println("¿Cuántas productos lleva el pedido? ");
                cantidadPedidaCliente=LeerTeclado.nextInt();
                System.out.println("El cliente pidió:"+cantidadPedidaCliente);

            } else if (opcionDelMenú==2) {
                System.out.println("Elegiste Solteritas");
                System.out.println("¿Cuántos productos lleva el pedido? ");
                cantidadPedidaAcompañante=LeerTeclado.nextInt();
                System.out.println("El cliente pidió:"+cantidadPedidaAcompañante);



            }else{

            }

        }

    }
}