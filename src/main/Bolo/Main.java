import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        System.out.println("""
                ###########################
                #   MONTE SEU BOLO        #
                #                         #
                #   ESCOLHA O SABOR:      #
                #      1-CHOCOLATE        #
                #      2-BAUNILLHA        #
                #      3-MORANGO          #
                #      4-FRUTAS VERMELHAS #
                #                         #
                #   FORMATO:              #
                #      1-QUADRADO         #
                #      2-REDONDO          #
                #      3-RETANGULAR       #
                #                         #
                #   RECHEIO:              #
                #      1-BRIGADEIRO       #
                #      2-NUTELLA          #
                #      3-MORANGO          #
                #                         #
                #   TAMANHO:              #
                #      1-GRANDE           #
                #      2-MEDIO            #
                #      3-PEQUENO          #
                #                         #
                #   QUANTIDADE:           #
                ###########################
                """);
        SistemaCliente sistema = new SistemaCliente();
        Pedido pedido = sistema.criarPedido();

        System.out.println(pedido);
    }
}
