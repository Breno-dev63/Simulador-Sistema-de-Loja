import java.util.Scanner;

public class SimuladorLoja {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== Lista De Produtos === ");
        System.out.println("1- Notebook");
        System.out.println("2- Headset");
        System.out.println("3- Mouse");
        System.out.println("4- Teclado");
        System.out.println("5- Monitor");
        System.out.print("Digite o numero do produto: ");
        int Pedido = input.nextInt();

        String NomeProduto = "";




//logica Dos Produtos
       if (Pedido<1 || Pedido>5){
           System.out.println("Digite um produto valido");

       }

       else if (Pedido==1){
           System.out.println("Notebook");
           NomeProduto = "Notebook";
        }

       else if(Pedido==2){
           System.out.println("Headset");
           NomeProduto = "Headset";
        }

       else if(Pedido==3){
           System.out.println("Mouse");
           NomeProduto = "Mouse";
        }

       else if(Pedido==4){
           System.out.println("teclado");
           NomeProduto = "teclado";
        }

       else {
           System.out.println("Monitor");
           NomeProduto = "Monitor";
        }




       System.out.println("=== Carrinho === ");
       System.out.println("Seu Produto: " + NomeProduto);

        System.out.println("Deseja comprar este produto?");
        System.out.println("1- Sim");
        System.out.println("2- Nao");
        System.out.print("Resposta: ");



        int Duvida = input.nextInt();
        String Resultado = "";



        switch (Duvida){
            case 1:
                System.out.println("Comprado Com Sucesso!");
                Resultado = "Comprado Com Sucesso!";
                break;

            case 2:
                System.out.println("Compra Cancelada");
                Resultado = "Compra Cancelada";

                break;

            default:
                System.out.println("Numero invalido!");
        }



        System.out.println("=== Nota Fiscal === ");
        System.out.println("Produto: " + NomeProduto);
        System.out.println("Status: " + Resultado);

        input.close();










    }
}
