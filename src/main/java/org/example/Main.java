package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner leerTeclado=new Scanner(System.in);
        System.out.println("Listado de preguntas");

        System.out.println("1.. Alguna vez copiaste un código sin entender nada? ");
        Boolean preguntaUno=leerTeclado.nextBoolean()

        System.out.println(".2. Has usado chatgpt para todas tus tareas? ");
          Boolean preguntaDos=leerTeclado.nextBoolean()

        System.out.println("3. Cuantas veces has dicho mañana estudio eso? ");

          String preguntaTres=leerTeclado.nextLine();

        System.out.println("4. Te has rendido al intentar programar?");
Boolean preguntaCuatro=leerTeclado.nextBoolean();

        System.out.println("5. Has querido golpear a Juan Jose ");
Boolean preguntacinco=leerTeclado.nextBoolean();

        System.out.println("6. Te han servido los 0.5 para algo? ");
Boolean preguntaSeis=leerTeclado.nextBoolean();

        System.out.println("7. Has querido renunciar a la JUANFE? ");
Boolean preguntaSiete=leerTeclado.nextBoolean();

        System.out.println("8. Le has copiado a tu compañera? ");
Boolean preguntaOcho=leerTeclado.nextBoolean();

        System.out.println("9. Te quedaste almorzando los Viernes y dijiste que no ibas a clase?");
Boolean preguntaNueve=leerTeclado.nextBoolean();

        System.out.println("10. Te imaginas programando en el futuro? ");
Boolean preguntaDiez=leerTeclado.nextBoolean();







    }

}