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
            for (RuleMatch testatdo : testatdos) {
                System.out.println(testatdo.getMessage());
            }
            System.out.println(" -- Erros gramaticais foram encontrados!");
            return 1;
        }
    }

    public int gatilhoUrgencia(String mensagem) throws FileNotFoundException {
         ArrayList<String> lista = new ArrayList<>();

        Set<String> palavrasDoArquivo = new HashSet<>();

        InputStream input = getClass().getResourceAsStream("/palavrasUrgencia.txt");

        if (input == null) {
            throw new FileNotFoundException("palavrasDados.txt não encontrado em resources.");
        }

        try (Scanner leitorArquivo = new Scanner(input)) {
            leitorArquivo.useDelimiter(",");
            while (leitorArquivo.hasNext()) {

                String termoDig = leitorArquivo.next().trim();
                String palavra = limparPalavra(termoDig);
                if (!palavra.isEmpty()) {
                    palavrasDoArquivo.add(palavra);
                }
            }
        }

        String mensagemLimpa = limparPalavra(mensagem);

        for (String termoSuspeito : palavrasDoArquivo ) {
            if (mensagemLimpa.matches(".*\\b" + termoSuspeito + "\\b.*")) {
                System.out.println("Encontrada palavra suspeita: " + termoSuspeito + " (gatilho de urgencia)");
                lista.add(termoSuspeito);
            }
        }
        return lista.size();
    }


    public int gatilhoDados(String mensagem) throws FileNotFoundException {
        ArrayList<String> lista = new ArrayList<>();

        Set<String> palavrasDoArquivo = new HashSet<>();

        InputStream input = getClass().getResourceAsStream("/palavrasDados.txt");

        if (input == null) {
            throw new FileNotFoundException("palavrasDados.txt não encontrado em resources.");
        }

        try (Scanner leitorArquivo = new Scanner(input)) {
            leitorArquivo.useDelimiter(",");
            while (leitorArquivo.hasNext()) {

                String termoDig = leitorArquivo.next().trim();
                String palavra = limparPalavra(termoDig);
                if (!palavra.isEmpty()) {
                    palavrasDoArquivo.add(palavra);
                }
            }
        }

        String mensagemLimpa = limparPalavra(mensagem);

        for (String termoSuspeito : palavrasDoArquivo ) {
            if (mensagemLimpa.matches(".*\\b" + termoSuspeito + "\\b.*")) {
                System.out.println("Encontrada palavra suspeita: " + termoSuspeito + " (gatilho de dados)");
                lista.add(termoSuspeito);
            }
        }
        return lista.size();
    }

    public int gatilhoLink(String mensagem) {
        int alertas = 0;

        String msg = mensagem.toLowerCase();

        boolean temLink = msg.contains("http://") || msg.contains("https://");

        if (temLink) {
            if (msg.contains("http://")) {
                System.out.println("--> ALERTA: O link usa 'http://' (conexão não segura).");
                alertas++;
            }

            String[] encurtadores = {
                    "bit.ly", "tinyurl.com", "cutt.ly", "t.co",
                    "encurta.net", "is.gd", "abre.ai", "goo.gl",
                    "ow.ly", "shorte.st", "rb.gy"
            };

            for (String encurtador : encurtadores) {
                if (msg.contains(encurtador)) {
                    System.out.println("--> ALERTA: O link usa um encurtador suspeito (" + encurtador + ")");
                    alertas++;
                    break;
                }
            }
        }

        return alertas;
    }
}
