package org.example;

import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Verifica verifica = new Verifica();
        Scanner sc = new Scanner(System.in);

       String palavra=sc.nextLine();

       int teste = verifica.gramatica(palavra);

        System.out.println(teste);



    }
}