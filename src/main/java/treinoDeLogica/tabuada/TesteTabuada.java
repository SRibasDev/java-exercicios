package treinoDeLogica.tabuada;

import java.util.Scanner;

public class TesteTabuada {
    public static void main(String[] args) {
        int contador = 10;
        Scanner input = new Scanner(System.in);
        System.out.println("Digite um numero:");
        int numero = input.nextInt();

        /*
        for(int i = 0; i <= 10; i++){
            System.out.printf("%d x %d = %d\n",numero,i,numero * i);
        }
        */
        int i = 0;
        while(i <= 10){
            System.out.printf("%d x %d = %d\n",numero,i,numero * i);
            i++;
        }


    }
}
