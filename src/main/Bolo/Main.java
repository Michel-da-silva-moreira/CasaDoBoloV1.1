import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        System.out.println("""
                #########################
                #   MONTE SEU BOLO      #
                #                       #
                #   ESCOLHA O SABOR:    #
                #       -CHOCOLATE      #
                #       -DOCE DE LEITE  #
                #       -MORANGO        #
                #                       #
                #   FORMATO:            #
                #       -QUADRADO       #
                #       -REDONDO        #
                #       -RETANGULAR     #
                #                       #
                #   RECHEIO:            #
                #       -BRIGADEIRO     #
                #       -NUTELLA        #
                #       -MORANGO        #
                #                       #
                #   TAMANHO:            #
                #       -GRANDE         #
                #       -MEDIO          #
                #       -PEQUENO        #
                #                       #
                #   QUANTIDADE:         #
                #########################
                """);
        SistemaCliente sistema = new SistemaCliente();
        Pedido pedido = sistema.criarPedido();

        System.out.println(pedido);
    }
}
