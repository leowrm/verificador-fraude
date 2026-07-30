package org.example;

import org.languagetool.JLanguageTool;
import org.languagetool.language.BrazilianPortuguese;
import org.languagetool.rules.RuleMatch;

import java.io.IOException;
import java.util.List;

public class Verifica {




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
}
