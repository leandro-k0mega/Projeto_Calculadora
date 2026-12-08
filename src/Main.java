import java.util.Scanner;

public class Main {

    //Função para somar as duas variáveis
    public static double somar(double n1, double n2){
        return n1 + n2;
    }

    //Função para subtrair as duas variáveis
    public static double subtrair(double n1, double n2){
        return n1 - n2;
    }

    //Função para multiplicar as duas variáveis
    public static double multiplicar(double n1, double n2){
        return n1 * n2;
    }

    //Função para dividir as duas variáveis
    public static double dividir(double n1, double n2){
        return n1 / n2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int op = 0;

        //Menu para escolher o tipo de operação o usuário deseja realizar
        while (op != 5) {
            System.out.println("---- Calculadora ----");
            System.out.println("1 - Adição");
            System.out.println("2 - Subtração");
            System.out.println("3 - Multiplicação");
            System.out.println("4 - Divisão");
            System.out.println("5 - Sair");
            System.out.print("\nQual operação deseja fazer (Digite o número): ");
            op = sc.nextInt();

            //Refazer a pergunta de qual operação realizar caso o usuário digitar um valor que não se encontra no menu
            while (op <= 0 || op > 5) {
                System.out.print("Qual operação deseja fazer (Digite o número): ");
                op = sc.nextInt();
            }

            //Se o usuário digitar 5 (Sair), o código dá break e encerra o programa
            if (op == 5) {
                break;
            }

            //O programa solicitar ao usuário os dois números que ele deseja fazer a operação escolhida
            System.out.println("\nDigite os dois números que você deseja fazer essa operação");
            System.out.printf("Primeiro número: ");
            double n1 = sc.nextDouble();
            System.out.printf("Segundo número: ");
            double n2 = sc.nextDouble();

            //Com base na escolha da operação o programa utiliza o switch para determinar a função a ser usada
            switch (op) {
                case 1:
                    double adicao = somar(n1, n2);
                    System.out.println("O resultado da operação é " + adicao);
                    break;
                case 2:
                    double sub = subtrair(n1, n2);
                    System.out.println("O resultado da operação é " + sub);
                    break;
                case 3:
                    double mult = multiplicar(n1, n2);
                    System.out.println("O resultado da operação é " + mult);
                    break;
                case 4:
                    //Como 0/0 dará um resultado indefinido é pedido ao usuário digitar um número diferente de 0 na chave da dvisão
                    while (n2 == 0){
                        System.out.printf("Digite um valor diferente de 0 para o segundo número: ");
                        n2 = sc.nextDouble();
                    }
                    double div = dividir(n1, n2);
                    System.out.println("O resultado da operação é " + div);
                    break;
            }
            System.out.print("\n");
        }
        sc.close();
    }
}