import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Produto> produtos = new ArrayList<>();

        produtos.add(new Produto("Monitor", 899.90));
        produtos.add(new Produto("Mouse", 79.90));
        produtos.add(new Produto("Teclado", 190.90));
        produtos.add(new Produto("Headset", 249.90));
        produtos.add(new Produto("Webcam", 149.90));

        System.out.println("==== PRODUTOS ORDENADOS POR PREÇO ====");

        ListaUtil.ordenarExibir(produtos);
    }
}
