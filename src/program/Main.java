package program;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("==== CALCULADORA ====");


        System.out.println("Digite o primeiro numero que fara parte da operacao. ");
        double num1 = sc.nextDouble();

        System.out.println("Digite o segundo numero que fara parte da operacao. ");
        double num2 = sc.nextDouble();

        System.out.println("Escolha uma de nossas quatro operacoes, por favor! ");
        System.out.println("1 - SOMA");
        System.out.println("2 - SUBTRACAO");
        System.out.println("3 - MULTIPLICACAO");
        System.out.println("4 - DIVISAO");
        System.out.println("Escolha um numero de 1 a 4: ");
        int escolha = sc.nextInt();


        double resultado;


        switch (escolha) {

            case 1:
                resultado = num1 + num2;
                System.out.println("O resultado final é = " + resultado);
                break;
            case 2:
                resultado = num1 - num2;
                System.out.println("O resultado final é = " + resultado);
                break;
            case 3:
                resultado = num1 * num2;
                System.out.println("O resultado final é = " + resultado);
                break;
            case 4:
                if (num2 != 0) {
                    resultado = num1 / num2;
                    System.out.println("O resultado final é = " + resultado);
                } else {
                    System.out.println("ERRO! Nao é possivel dividir por zero. ");
                }
                break;
            default:
                System.out.println("Opcao invalida.");
                break;

        }

        sc.close();

    }
}