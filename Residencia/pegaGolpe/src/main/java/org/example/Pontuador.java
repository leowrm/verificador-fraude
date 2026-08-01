package org.example;

import java.io.IOException;

public class Pontuador {

    public void calcular(String msg) throws IOException {
        Verifica verifica = new Verifica();
        int pontos = verifica.gramatica(msg);
        pontos += verifica.comparar(msg);
        diagnostico(pontos);
    }

    private void diagnostico(int ponto){
        if(ponto == 0){
            System.out.println("-----------------------------------");
            System.out.println("| Mensagem potencialmente segura! |");
            System.out.println("-----------------------------------");
        } else if (ponto ==1) {
            System.out.println("--------------------------------------------------------------------------------");
            System.out.println("| Cuidado, essa mensagem possui caracteristica que à caracterizam como suspeita |");
            System.out.println("--------------------------------------------------------------------------------");

        }

    }
}
