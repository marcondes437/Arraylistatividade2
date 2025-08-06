package arraylist;
import java.util.ArrayList;
import java.util.Scanner;
public class Atividade1 {
	

	public class SomaNumeros {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        ArrayList<Integer> numeros = new ArrayList<>();

	        System.out.println("Digite números inteiros (digite -1 para parar):");
	        int numero;

	        while (true) {
	            numero = sc.nextInt();
	            if (numero == -1) {
	                break;
	            }
	            numeros.add(numero);
	        }
	        int soma = 0;
	        for (int n : numeros) {
	            soma += n;
	        }
	        System.out.println("A soma dos números é: " + soma);
	        sc.close();
	    }
	}

}
