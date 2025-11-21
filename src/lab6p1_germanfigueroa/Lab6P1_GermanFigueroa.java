/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab6p1_germanfigueroa;

import java.util.Scanner;

/**
 *
 * @author gafm2
 */
public class Lab6P1_GermanFigueroa {
    public static Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion = 0;
        do{
            System.out.println("BIENVENIDO AL MENU");
            System.out.println("1. Ahorcado en Java ");
            System.out.println("2. Producto Punto de un Vector ");
            System.out.println("3. Turing ");
            System.out.println("0. Salir");
            System.out.println("Ingrese una opcion: ");
            opcion = entrada.nextInt();
            entrada.nextLine();
            
            switch(opcion){
                
                case 1:
                    System.out.println("Ahorcado en Java");
                    
                    System.out.println("Ingrese nivel de dificultad: ");
                    System.out.println("1. Facil");
                    System.out.println("2. Dificil");
                    
                case 2:
                    System.out.println("Producto Punto de un Vector");
                    
                    
            }
            
        } while(opcion != 0);
    }
    public static void EjercicioAhorcado(int opcion){
        int nivel = entrada.nextInt();
        switch (nivel){
            
            case 1->{
                int vidas = 8;
                String[]palabrasFacil = {"hangman", "scanner", "validar", "ceviche", "strings", "3arrays",
                    "algebra", "program", "calculo", "chatgpt", "pokemon", "strokes", "11yonce"};
                for(int i = 0; i < 10; i++){
                    System.out.println("Ingrese la letra a buscar: ");
                    char letra = entrada.next().charAt(0);
                
                }
            }
            case 2->{
                int vidas = 10;
                String[]palabrasDificil = {"abc123bac321", "crabominable", "siguatepeque", "cadenascon12",
                    "hollowknight", "thebattlecat", "ventiladores", "programacion", "eloteconatol", "alvaritodiaz"};
            }
        }
    }
}
    

