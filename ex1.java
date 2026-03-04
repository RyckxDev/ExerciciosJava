import java.util.Scanner;

public class ex1 {
    public static void main(String[] args) {
        //Elabore um programa que preencha um array de 10 posições digitados pelo usuário(valores inteiros), ao final o programa deve subtrair 1 dos números impares e adicionar 1 aos números pares. Exibir em tela os novos valores do array.
        Scanner sc = new Scanner(System.in);

        int[] num = new int[10];
        int[] vetornovo = new int[10];

        for (int i = 0; i < 10; i++) { //LOOP DE PEDIR PRO USUARIO 10 NUMEROS
            System.out.println("Digite um número inteiro: ");
            num[i] = sc.nextInt();
        }

        for (int i=0; i < 10; i++){ //LOOP DE ANALISAR OS 10 NUMEROS 
            if (num[i] % 2 != 0) { //Se o resultado dos numeros derem Mod diferente de resultado 0 entao é impar
                vetornovo[i] = num[i] - 1; //Subtrai 1 dos numeros impares
                System.out.println(vetornovo[i]);
            }
            else if (num[i] % 2 == 0) { //Se o resultado dos numeros derem Mod igual a resultado 0 entao é par
                vetornovo[i] = num[i] + 1; //Adiciona 1 aos numeros pares
                System.out.println(vetornovo[i]);
            }
        }

    }
}
