import java.util.Scanner;

public class carro {

    String nome;
    int anoAtual;
    int anoNascimento;
    int idade;

    String nomeL;
    



    int roda;
    int velocidade;
    String marca;


   private int saldoAtual;

        public void corrida() {
            Scanner escrever = new Scanner(System.in);

            System.out.println("Escreva a velocidade:");
            int velocidade = escrever.nextInt();

            if (velocidade == 40) {
                velocidade = velocidade + 10;
                System.out.println("Nova velocidade: " + velocidade);

            } else if (velocidade == 80) {
                velocidade = velocidade + 10;
                System.out.println("Nova velocidade: " + velocidade);

            } else {
                System.out.println("Velocidade atual: " + velocidade);
            }

        }

        
    

public void rodas(int roda) {
    if (roda == 2) {
        System.out.println("Rodas de uma moto");
    } else if (roda == 4) {
        System.out.println("Rodas de um carro");
    } else {
        System.out.println("Quantidade de rodas desconhecida");
    }
}



public void calculo(int numero) {
    for (int i = 1; i <= 10; i++) {
        System.out.println(numero + " x " + i + " = " + (numero * i));
    }
}



public carro anoNascimento(int anoNascimento){
   //  int idadeA = anoNascimento - anoAtual;

   this.anoNascimento = anoNascimento;
   return this;

}
public carro AnoAtual( int anoAtual ){
    this.anoAtual = anoAtual;
    return this; 

  
}
public carro nomePessoa(String nome){
    this.nome = nome;
    return this;

}

public carro conta( ){
  this.idade = anoAtual - anoNascimento;
  return this;
   

}

public carro resposta(){

              System.out.println("Seu nome é: " + nome +
                " | Ano de nascimento: " + anoNascimento +
                " | Ano atual: " + anoAtual +
                " | Sua idade atual é: " + idade + " anos.");
        return this;
}




// outro exercicio
public carro escreverNome(String nomeL){
    this.nomeL = nomeL;
    return this;

}
public carro respostaL(){
    System.out.println("seu nome é : "+this);
    return this;
}



// proxima tarefa
public int depositarDinheiro(int deposito){
    this.saldoAtual = deposito + saldoAtual;

    return this.saldoAtual;
}
}
