import java.util.Scanner;
public class Multicaixa{
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        double saldo = 50000 ;
        double valor;
        int opcao;
        do {
            System.out.println("===    MENU do Banco   === ");
            System.out.println(" 1 - Consultar saldo Atual: ");
            System.out.println(" 2 - Levantamento De Dinheiro: ");
            System.out.println(" 3 - Depositar Dinheiro: ");
            System.out.println(" 4-  Sair: ");
            System.out.println(" Escolha uma opcao: ");
            opcao = sc.nextInt();
            switch (opcao){
                case 1:
                    System.out.println(" Saldo " + saldo);
                    break;
                case 2:
                    System.out.println(" Valor a Levantar: ");
                    valor = sc.nextDouble();
                    if(valor > 0 && valor <= saldo){
                        saldo -= valor;
                        System.out.println(" Levantamento Realizado: ");
                        System.out.println(" Saldo Atual " + saldo);

                    }else{
                        System.out.println(" Operação Invalida ou saldo Insuficinte: ");

                    }
                    break;
                case 3:
                    System.out.println(" Valor a Depositar: ");
                    valor = sc.nextInt();
                    if (valor > 0 ) {
                    saldo += valor;
                    System.out.println(" Deposito Realizado: ");
                    System.out.println(" Saldo Atual "+ saldo);
                }else{
                        System.out.println(" O Valor deve se positivo: ");
                    }
                    break;
                case 4:
                    System.out.println(" Obrigado! ate breve: ");
                    break;
                      }  while (opcao !=4);
                default:
                    System.out.println(" Operação Invalida: ");

            }
      


        sc.close();

    }
}
