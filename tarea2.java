//escribir un codigo que solicite a un usuario escribir su edad y devolver un texto si es mayor de edad o no
import java.util.Scanner;
public class tarea2 {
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
            suma += notas[i];
        }
        double promedio = suma / notas.length;
        System.out.println("Las notas ingresadas son " + notas[0] + ", " + notas[1] + " y " + notas[2] + " que resulta un promedio de " + promedio);
        if (promedio >= 11) {
            System.out.println("que significa que usted aprobó el curso");
        } else {
            System.out.println("que significa que usted no aprobó el curso");
        }
        //Escribir un código que almacene en un array los cien primeros números impares, e imprima por pantalla aquellos que son múltiplos de 3.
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
        scanner.close();
    }
}