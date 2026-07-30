import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.HashSet;
import java.util.Set;
import java.io.File;


public class ComparadorLista {

    public static void comparar(String mensagem) {
        String caminhoArquivo = "palavras.txt";
        Set<String> palavrasDoArquivo = new HashSet<>();
        try (Scanner leitorArquivo = new Scanner(new File(caminhoArquivo))) {
            while (leitorArquivo.hasNext()) {
                String palavra = limparPalavra(leitorArquivo.next());
                if (!palavra.isEmpty()) {
                    palavrasDoArquivo.add(palavra);
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("Erro: arquivo" + caminhoArquivo + "não encontrado.");
            return ;

        }

        String[] palavrasDaMensagem = mensagem.split("\\s+");
        System.out.println("--Resultado da comparação--");
        for (String palavraCrua : palavrasDaMensagem) {
            String palavraLimpa = limparPalavra(palavraCrua);
            if (palavraLimpa.isEmpty()) continue;
            if (palavrasDoArquivo.contains(palavraLimpa)) {
                System.out.println("Encontrada palavra suspeita " + palavraLimpa);
            }
        }
    }

    private static String limparPalavra(String palavras){
            return palavras.toLowerCase().replaceAll("[áàâã]", "a")
                    .replaceAll("[éèê]", "e");

        }
}

