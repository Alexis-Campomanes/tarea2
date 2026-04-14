//escribir un codigo que solicite a un usuario escribir su edad y devolver un texto si es mayor de edad o no
import java.util.Scanner;
public class alexis_campomanes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1) Solicitar edad y decir si es mayor de edad
        System.out.print("Por favor, ingresa tu edad: ");
        int edad = scanner.nextInt();
        if (edad >= 18) {
            System.out.println("Eres mayor de edad.");
        } else {
            System.out.println("No eres mayor de edad.");
        }

        // 2) Almacenar e imprimir los 10 primeros números pares
        int[] numerosPares = new int[10];
        int contador = 0;
        int numero = 2;
        while (contador < 10) {
            numerosPares[contador] = numero;
            contador++;
            numero += 2;
        }
        System.out.println("Los 10 primeros números pares son:");
        for (int i = 0; i < numerosPares.length; i++) {
            System.out.print(numerosPares[i] + " ");
        }
        System.out.println();

        // 3) Solicitar 3 notas, calcular promedio y evaluar aprobación (>=11)
        double[] notas = new double[3];
        double suma = 0;
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Ingresar nota del examen parcial " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
            if (notas[i] > 20.00) {
                System.out.println("La nota ingresada excede el límite máximo de 20.00. Por favor, ingrese una nota válida.");
                i--; 
            } else {
                suma += notas[i];
            }
        }
        double promedio = suma / notas.length;
        System.out.println("Las notas ingresadas son " + notas[0] + ", " + notas[1] + " y " + notas[2] + " que resulta un promedio de " + promedio);
        if (promedio >= 11) {
            System.out.println("que significa que usted aprobó el curso");
        } else {
            System.out.println("que significa que usted no aprobó el curso");
        }

        //4)Escribir un código que almacene en un array los cien primeros números impares, e imprima por pantalla aquellos que son múltiplos de 3.
        int[] numerosImpares = new int[100];
        int contador1 = 0;
        int numero1 = 1;
        while (contador1 < 100) {
            numerosImpares[contador1] = numero1;
            contador1++;
            numero1 += 2;
        }
        System.out.println("Los cien primeros números impares que son múltiplos de 3 son:");
        for (int i = 0; i < numerosImpares.length; i++) {
            if (numerosImpares[i] % 3 == 0) {
                System.out.print(numerosImpares[i] + " ");
            }
        }
        System.out.println();

        //5)Escribir un código que evalué si un numero ingresado por el usuario es par o impar.
        System.out.print("Ingrese un número para evaluar si es par o impar: ");
        int numero2 = scanner.nextInt();
        if (numero2 % 2 == 0) {
            System.out.println("El número " + numero2 + " es par.");
        } else {
            System.out.println("El número " + numero2 + " es impar.");
        }

        //6)Solicita al usuario escribir números enteros y detener las peticiones hasta que ingrese 0, luego devolver la suma de los números ingresados.
        int sumaNumeros = 0;
        int numero3;
        do {
            System.out.print("Ingrese un número entero (0 para detener): ");
            numero3 = scanner.nextInt();
            sumaNumeros += numero3;
        } while (numero3 != 0);
        System.out.println("La suma de los números ingresados es: " + sumaNumeros);

        //7)Escribir un código que ingrese dentro de un array los 10 primeros números múltiplos de 5 y retornar la impresión por pantalla del array pero en orden inverso.
        int[] multiplosDe5 = new int[10];
        int contador2 = 0;
        int numero4 = 5;
        while (contador2 < 10) {
            multiplosDe5[contador2] = numero4;
            contador2++;
            numero4 += 5;
        }
        System.out.println("Los 10 primeros números múltiplos de 5 en orden inverso son:");
        for (int i = multiplosDe5.length - 1; i >= 0; i--) {
            System.out.print(multiplosDe5[i] + " ");
        }
        System.out.println();

        //8)El RUC es un código generado por Sunat para hacer pagos de tributos, generar un código que solicite al usuario su DNI y genere su RUC agregando al inicio el numero 10 y al final el número 7.
        //Ejemplo:DNI ingresado → 43198023
        //Ruc → 10431980237
        System.out.print("Ingrese su DNI para generar su RUC: ");
        String dni = scanner.next();
        String ruc = "10" + dni + "7";
        System.out.println("Su RUC generado es: " + ruc);

        scanner.close();
    }
}