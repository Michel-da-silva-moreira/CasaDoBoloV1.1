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
        System.out.println("Digite o sabor: ");
        Sabor sabor = Sabor.valueOf(sc.nextLine().toUpperCase());


        System.out.println("Digite o formato: ");
        Formato formato = Formato.valueOf(sc.nextLine().toUpperCase());


        System.out.println("Digite o recheio: ");
        Recheio recheio = Recheio.valueOf(sc.nextLine().toUpperCase());


        System.out.println("Digite o tamanho: ");
        Tamanho tamanho = Tamanho.valueOf(sc.nextLine().toUpperCase());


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
