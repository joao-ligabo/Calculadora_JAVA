import java.util.Scanner;

public class calculadora{
    public static void main (String[] args){
        Scanner entrada = new Scanner(System.in);
        String continuar = "s";


        System.out.println("Olá seja bem vindo a sua calculadora inteligente!");
        System.out.println("Escolha uma das opções abaixos para sua operação:");

        while (true) {

            System.out.println("[1] Soma");
            System.out.println("[2] Subtração");
            System.out.println("[3] Multiplicação");
            System.out.println("[4] Divisão");
            System.out.println("[5] Sair");


            System.out.print("Qual irá utilizar (Escolha o numero): ");
            String user = entrada.nextLine();

            if (user.equals("5")) {
                System.out.println("Saindo ... Até mais!");
                break;
            }

            if (user.equals("1")) {
                System.out.print("Digite um numero: ");
                int s1 = entrada.nextInt();

                System.out.print("Digite outro numero: ");
                int s2 = entrada.nextInt();

                entrada.nextLine(); // limpa buffer

                int s3 = s1 + s2;
                System.out.println("O valor da sua soma é " + s3);

            } else if (user.equals("2")) {
                System.out.print("Digite um numero: ");
                int su1 = entrada.nextInt();

                System.out.print("Digite outro numero: ");
                int su2 = entrada.nextInt();

                entrada.nextLine(); // limpa buffer

                int su3 = su1 - su2;
                System.out.println("O valor da sua subtração é " + su3);

            } else if (user.equals("3")) {
                System.out.print("Digite um numero: ");
                int m1 = entrada.nextInt();

                System.out.print("Digite outro numero: ");
                int m2 = entrada.nextInt();

                entrada.nextLine(); // limpa buffer

                int m3 = m1 * m2;
                System.out.println("O valor da sua multiplicação é " + m3);

            } else if (user.equals("4")) {
                System.out.print("Digite um numero: ");
                int d1 = entrada.nextInt();

                System.out.print("Digite outro numero: ");
                int d2 = entrada.nextInt();

                entrada.nextLine(); // limpa buffer

                if (d2 != 0) {
                    int d3 = d1 / d2;
                    System.out.println("O valor da sua divisão é " + d3);
                } else {
                    System.out.println("Não é possível dividir por zero!");
                }

            }else if (user.equals("5")){break;}

            System.out.print("Quer continuar? (s/n): ");
            continuar = entrada.nextLine();

            if (continuar.equals("n")){break;}
        }
    }
}
