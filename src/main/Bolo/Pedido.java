import Enums.Formato;
import Enums.Recheio;
import Enums.Sabor;
import Enums.Tamanho;

public class Pedido {

    private Sabor sabor;
    private Formato formato;
    private Recheio recheio;
    private Tamanho tamanho;
    private int quantidade;

    public Pedido(Sabor sabor, Formato formato, Recheio recheio, Tamanho tamanho, int quantidade){
        this.sabor = sabor;
        this.formato = formato;
        this.recheio = recheio;
        this.tamanho = tamanho;
        this.quantidade = quantidade;
    }

    public Sabor getSabor(){
        return sabor;
    }

    public void setSabor(Sabor sabor){
        this.sabor = sabor;
    }

    public Formato getFormato(){
        return formato;
    }

    public void setFormato(Formato formato){
        this.formato = formato;
    }

    public Recheio getRecheio(){
        return recheio;
    }

    public void setRecheio(Recheio recheio){
        this.recheio = recheio;
    }

    public Tamanho setTamanho(){
        return tamanho;
    }

    public void setTamanho(Tamanho tamanho){
        this.tamanho = tamanho;
    }

    public int getQuantidade(){
        return quantidade;
    }

    public void setQuantidade(int quantidade){
        this.quantidade = quantidade;
    }

    public String toString(){
        return "Seu pedido: "+
        " Sabor: "+sabor+
        ", Formato: "+formato+
        ", Recheio: "+recheio+
        ", Tamanho: "+tamanho+
        ",- Quantidade: "+quantidade;

//        return """
//                Seu pedido: """ +
//                """
//                        sabor= """ +sabor+
//                """
//                        , formato= """+formato+
//                """
//                        , recheio="""+recheio+
//                """
//                        , tamanho=""" +tamanho+
//                """
//                        , quantidade=""" +quantidade+'.';
    }

}
