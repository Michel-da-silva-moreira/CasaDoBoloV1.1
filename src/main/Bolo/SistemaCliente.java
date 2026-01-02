import Enums.Formato;
import Enums.Recheio;
import Enums.Sabor;
import Enums.Tamanho;

import java.text.Normalizer;
import java.util.Locale;
import java.util.Queue;
import java.util.Scanner;

public class SistemaCliente {

    private Scanner sc = new Scanner(System.in);

    public Pedido criarPedido() {
        System.out.println("""
                Escolha o sabor:
                1 - Chocolate
                2 - Baunilha
                3 - Frutas Vermelhas
                4 - Morango
                """);
        int opcaoSabor = sc.nextInt();
        sc.nextLine();

        Sabor sabor = null;
        switch (opcaoSabor){
            case 1 -> sabor = Sabor.CHOCOLATE;
            case 2 -> sabor = Sabor.BAUNILHA;
            case 3 -> sabor = Sabor.FRUTAS_VERMELHAS;
            case 4 -> sabor = Sabor.MORANGO;
            default -> System.out.println("Opção Invalida!");
        }

        System.out.println("""
                Escolha o Formato:
                1 - Redondo
                2 - Quadrado
                3 - Retangular
                """);
        int opcaoFormato = sc.nextInt();
        sc.nextLine();

        Formato formato = null;
        switch (opcaoFormato){
            case 1 -> formato = Formato.REDONDO;
            case 2 -> formato = Formato.QUADRADO;
            case 3 -> formato = Formato.RETANGULAR;
            default -> System.out.println("Opção Invalida!");
        }

        System.out.println("""
                Escolha o Recheio:
                1 - Brigadeiro
                2 - Nutella
                3 - Morango
                """);
        int opcaoRecheio = sc.nextInt();
        sc.nextLine();

        Recheio recheio = null;
        switch (opcaoRecheio){
            case 1 -> recheio = Recheio.BRIGADEIRO;
            case 2 -> recheio = Recheio.NUTELLA;
            case 3 -> recheio = Recheio.MORANGO;
            default -> System.out.println("Opção Invalida!");
        }

        System.out.println("""
                Escolha o Recheio:
                1 - Grande
                2 - Medio
                3 - Pequeno
                """);
        int opcaoTamanho = sc.nextInt();
        sc.nextLine();

        Tamanho tamanho = null;
        switch (opcaoTamanho) {
            case 1 -> tamanho = Tamanho.GRANDE;
            case 2 -> tamanho = Tamanho.MEDIO;
            case 3 -> tamanho = Tamanho.PEQUENO;
            default -> System.out.println("Opção Invalida!");
        }


        System.out.println("Digite a quantidade: ");
        int quantidade = sc.nextInt();
        sc.nextLine();


        return new Pedido(
                sabor,
                formato,
                recheio,
                tamanho,
                quantidade
        );
    }
}
