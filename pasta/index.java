import java.util.Scanner;

public class index {
    public static void main(String[]args){

     /*
        carro1.corrida();
       

            Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o número de rodas: ");
        int numero = entrada.nextInt();

        carro v = new carro();
        v.rodas(numero);
     */

 




            /*
        Scanner numero = new Scanner(System.in);

System.out.println("Digite um valor:");
int u = numero.nextInt();

carro1.calculo(u);
 */

                    /*
           
                 Scanner Scanner = new Scanner(System.in);
                  carro carro1 = new carro(); 

        System.out.println("escreva a ano de nascimento");
        int  idadeDEnascimento  = Scanner.nextInt();

         System.out.println("escreva a ano atual");
        int idadeDEatual = Scanner.nextInt();

        Scanner.nextLine();

         System.out.println("escreva a ano de nome da pessoa");
        String nomeDaPessoa = Scanner.nextLine();

        carro1.anoNascimento(idadeDEnascimento).AnoAtual(idadeDEatual).nomePessoa(nomeDaPessoa).conta().resposta();
 */
        /* 
        Scanner scanner = new Scanner(System.in);
        carro carro1 = new carro();

        System.out.println("escreva o nome da pessoa: ");
        String nomeU = scanner.nextLine();

        scanner.nextLine();

        carro1.respostaL();
        */


          Scanner scanner = new Scanner(System.in);
        carro carro1 = new carro();

        System.out.println("quanto voce vai depositar no caixa :");
        int valor = scanner.nextInt();

        carro1.depositarDinheiro(valor);

        System.out.println("voce tem um deposito de : R$ " + valor + " reais");
        


    }
}
