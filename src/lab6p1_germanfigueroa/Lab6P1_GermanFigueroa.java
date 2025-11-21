/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab6p1_germanfigueroa;

import java.security.SecureRandom;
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
                    System.out.println("Ingrese una opcion");
                    break;
                    
                case 2:
                    System.out.println("Producto Punto de un Vector");
                    
                    System.out.println("Ingrese el tamaño de los arreglos: ");
                    int tamaño = entrada.nextInt();
                    break;
                    
                case 3:
                    System.out.println("Turing");
                    
                    System.out.println("Ingrese el tamaño del arreglo: ");
                    tamaño = entrada.nextInt();
                    
                case 0:
                    System.out.println("Saliendo del programa");
                    break;
                    
                default:    
                    System.out.println("Opcion invalida");
            }
            
        } while(opcion != 0);
    }
    public static void EjercicioAhorcado(int opcion){
        SecureRandom random = new SecureRandom();
        Scanner entrada = new Scanner(System.in);
        int nivel = entrada.nextInt();
        switch (nivel){
            
            case 1->{
                int vidas = 8;
                String secreta = "";
                String adivinar = "";
                String[]palabrasFacil = {"hangman", "scanner", "validar", "ceviche", "strings", "3arrays",
                    "algebra", "program", "calculo", "chatgpt", "pokemon", "strokes", "11yonce"};
                for(int i = 0; i < 10; i++){
                    int r = random.nextInt(palabrasFacil.length);
                    for(int j = 0; j < palabrasFacil.length; j++){
                    }
                }
            }    
            case 2->{
                int vidas = 10;
                String secreta = "";
                String cadenaTemporal = "";
                String adivinar = "";
                String[]palabrasDificil = {"abc123bac321", "crabominable", "siguatepeque", "cadenascon12",
                    "hollowknight", "thebattlecat", "ventiladores", "programacion", "eloteconatol", "alvaritodiaz"};
                int r = random.nextInt(palabrasDificil.length);
                for(int i = 0; i < palabrasDificil.length; i++){
                    if (i == r){
                        secreta = palabrasDificil[i];
                    }
                }
                for(int i = 0; i < secreta.length(); i++){
                    adivinar += " _ ";
                }
                while(vidas != 0 || adivinar.equalsIgnoreCase(secreta)){
                    System.out.println("Vidas: " + vidas);
                    System.out.println("Progreso: " +adivinar);
                    System.out.println("Ingrese la letra a buscar: ");
                    char letra = entrada.next().charAt(0);
                    int posEncontro = secreta.indexOf(letra);
                    System.out.print(secreta);
                    if(posEncontro != -1){
                        System.out.println(letra + "la letra esta en la cadena");
                        for(int i = 0; i < secreta.length(); i++ ){
                            if(letra == secreta.charAt(i)){
                                cadenaTemporal += letra; 
                            }else{
                                cadenaTemporal += adivinar.charAt(i);
                                System.out.println("");
                            }
                        }
                        adivinar = cadenaTemporal;
                    }
                    else if(posEncontro == -1){
                        System.out.println("La letra no es parte de la cadena");
                        vidas--;
                    }
                }
                if(vidas == 0){
                    System.out.println("Perdio, se le acabaron las vidas");
                }
            }
            
        }
    }
    
    
    public static void EjercicioVector(int tamaño){
        SecureRandom random = new SecureRandom();
        int [] arreglo = new int[tamaño];
        
        for(int i = 0; i < arreglo.length; i++){
            int r = random.nextInt(tamaño);
        }
        int valorActual = 0;
        for(int i = 0; i < arreglo.length; i++){
            valorActual = valorActual+arreglo[i];
        }
    }
    public static String EjercicioTuring(){
        
    }
}
    

