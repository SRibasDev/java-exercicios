package treinoDeLogica.juros_compostos;
import java.util.Scanner;

public class JurosCompostos {
    public static void main(String[] args) {
        //montante = capital *  Math.pow(1 + (juros/100), meses);
        double capital = 0;
        double juros = 0;
        int meses = 0;
        int anos = 0;

        Scanner input = new Scanner(System.in);

        System.out.print("==============================");
        System.out.println("CALCULADORA DE JUROS COMPOSTOS");
        System.out.print("1 - Calcular [juros simples]");
        System.out.print("2 - Calcular [juros compostos]");
        System.out.println("3 - Sair");
        System.out.print("==============================");
        int num = input.nextInt();

        switch (num) {
            case 1:
                ()
                break;

            case 2:
                ()
                break;
            case 3:
                System.out.println("Saindo...");
                break;
        }

    }

}
