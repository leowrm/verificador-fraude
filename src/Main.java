import java.io.Console;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String mensagem = scanner.nextLine();
        int fraudes = ComparadorLista.comparar(mensagem);
        System.out.println(fraudes);
    }
}
