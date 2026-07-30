import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.HashSet;
import java.util.Set;
import java.io.File;


public class ComparadorLista {

    public static int comparar(String mensagem) {
        ArrayList<String> lista = new ArrayList<>();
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
            return 1;

        }

        String[] palavrasDaMensagem = mensagem.split("\\s+");
        System.out.println("--Resultado da comparação--");
        for (String palavraCrua : palavrasDaMensagem) {
            String palavraLimpa = limparPalavra(palavraCrua);
            if (palavraLimpa.isEmpty()) continue;
            if (palavrasDoArquivo.contains(palavraLimpa)) {
                System.out.println("Encontrada palavra suspeita " + palavraLimpa);
                lista.add(palavraLimpa);
            }

            }
            return lista.size();


    }

    private static String limparPalavra(String palavras){
            return palavras.toLowerCase().replaceAll("[áàâã]", "a")
                    .replaceAll("[éèê]", "e")
                    .replaceAll("[óòõô]", "o")
                    .replaceAll("[íìî]", "i")
                    .replaceAll("[úùû]", "u");


        }
}

