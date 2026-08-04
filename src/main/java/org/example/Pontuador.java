package org.example;

import java.io.IOException;

public class Pontuador {

    public void calcular(String msg) throws IOException {
        Verifica verifica = new Verifica();
        int pontos = verifica.gramatica(msg);
        pontos += verifica.gatilhoUrgencia(msg);
        pontos += verifica.gatilhoDados(msg);
        pontos += verifica.gatilhoLink(msg);

        diagnostico(pontos);
    }

    private void diagnostico(int ponto) {
        if (ponto == 0) {
            System.out.println("\n\n-----------------------------------");
            System.out.println("| Mensagem potencialmente segura! |");
            System.out.println("-----------------------------------");
        } else if (ponto <= 2) {
            System.out.println("\n\n--------------------------------------------------------------------------------");
            System.out.println("| Cuidado, essa mensagem possui caracteristica que à caracterizam como suspeita |");
            System.out.println("--------------------------------------------------------------------------------");
        } else if (ponto <= 4) {
            System.out.println("\n\n--------------------------------------------------------------------------------");
            System.out.println("| Cuidado, essa mensagem possui alto risco de ser golpe |");
            System.out.println("--------------------------------------------------------------------------------");
        } else if (ponto > 4) {
            System.out.println("\n\n--------------------------------------------------------------------------------");
            System.out.println("| ai fodeu |");
            System.out.println("--------------------------------------------------------------------------------");
        }
    }
}
