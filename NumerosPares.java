package arraylist;
import java.util.Scanner;
public class NumerosPares {
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        
	        System.out.print("Quantos números você quer digitar? ");
	        int quantidade = scanner.nextInt();
	        
	        int[] numeros = new int[quantidade];
	        
	        System.out.println("Digite os números:");
	        for (int i = 0; i < quantidade; i++) {
	            System.out.print("Número " + (i + 1) + ": ");
	            numeros[i] = scanner.nextInt();
	        }
	        
	        System.out.println("\nNúmeros pares:");
	        for (int numero : numeros) {
	            if (numero % 2 == 0) {
	                System.out.print(numero + " ");
	            }
	        }
	        
	        scanner.close();
	    }
	}

