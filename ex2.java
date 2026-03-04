import java.util.Scanner;

public class ex2 {
    public static void main(String[] args) {
        /*Elabore um programa que preencha um array de 10 posições digitado pelo usuário(valores inteiros), calcule e mostre:   a) A quantidade de números pares.   b) Quais os números pares.  c) A quantidade de números ímpares.     d) Quais os números ímpares*/
        Scanner scan = new Scanner(System.in);
        
        int[] num = new int[10];
        int[] vetpar = new int[10];
        int[] vetimpar = new int[10];

        int contpar = 0;
        int contimpar = 0;

        for (int i = 0; i < 10; i++) { //LOOP DE PEDIR PRO USUARIO 10 NUMEROS
            System.out.println("Digite um número inteiro: ");
            num[i] = scan.nextInt();
        }

        for (int i=0; i<10; i++){ //LOOP DE ANALISAR OS 10 NUMEROS
            if (num[i] % 2 == 0) { //Se for par, incrementa o contador de pares e armazena o número no vetor de pares
                contpar ++;
                vetpar[i] = num[i];
            }
            else if (num[i] % 2 != 0) { //Se for ímpar, incrementa o contador de ímpares e armazena o número no vetor de ímpares
                contimpar ++;
                vetimpar[i] = num[i];
            }
        }

        System.out.println("Quantidade de números pares: " + contpar);
        System.out.print("Números pares: ");
        for (int i = 0; i < 10; i++) {
            if (vetpar[i] != 0) {
                System.out.print(vetpar[i] + " ");
            }
        }
        System.out.println();
        System.out.println("Quantidade de números ímpares: " + contimpar);
        System.out.print("Números ímpares: ");
        for (int i = 0; i < 10; i++) {
            if (vetimpar[i] != 0) {
                System.out.print(vetimpar[i] + " ");
            }
        }
        System.out.println();
    }
}
