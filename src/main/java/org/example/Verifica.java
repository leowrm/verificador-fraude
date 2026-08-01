package org.example;

import java.io.InputStream;
import java.util.HashSet;
import java.util.Set;
import org.languagetool.JLanguageTool;
import org.languagetool.language.BrazilianPortuguese;
import org.languagetool.rules.RuleMatch;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static org.example.limpaPalavra.limparPalavra;

public class Verifica implements limpaPalavra {




    public int gramatica(String msg) throws IOException {
        JLanguageTool lang = new JLanguageTool(new BrazilianPortuguese());

        List<RuleMatch> testatdos = lang.check(msg);

        if(testatdos.isEmpty()) {

            return 0;
        }else {
            System.out.println(" -- Erros gramaticais foram encontrados!");
            return 1;
        }
    }

    public int comparar(String mensagem) throws FileNotFoundException {
        ArrayList<String> lista = new ArrayList<>();

        Set<String> palavrasDoArquivo = new HashSet<>();

        InputStream input = getClass().getResourceAsStream("/palavras.txt");

        if (input == null) {
            throw new FileNotFoundException("palavras.txt não encontrado em resources.");
        }

        try (Scanner leitorArquivo = new Scanner(input)) {
            while (leitorArquivo.hasNext()) {
                String palavra = limparPalavra(leitorArquivo.next());
                if (!palavra.isEmpty()) {
                    palavrasDoArquivo.add(palavra);
                }
            }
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
}
