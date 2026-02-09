import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class E16EliminacionMultiploNumero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> numeros = new ArrayList<>();

        for (int i = 0; i < 100; i++) {
            numeros.add(i);
        }

        System.out.println("LISTA DE NÚMEROS COMPLETA");
        for (int numero : numeros) {
            System.out.print(numero + " ");
        }

        System.out.println();
        System.out.println("Escribe un número");
        int num = sc.nextInt();

        Iterator<Integer> iterator = numeros.iterator();
        while (iterator.hasNext()) {
            Integer numero = iterator.next();
            if (numero % num == 0) {
                iterator.remove();
            }
        }

        System.out.println();
        System.out.println("LISTA DE NÚMEROS SIN LOS MÚLTIPLOS DEL NÚMERO" + num);
        for (int numero : numeros) {
            System.out.print(numero + " ");
        }


    }
}