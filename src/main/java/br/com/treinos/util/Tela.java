package br.com.treinos.util;

import br.com.treinos.model.Exibivel;

public class Tela {

    public static void titulo(String texto) {
        System.out.println("\n========================================");
        System.out.println("  " + texto);
        System.out.println("========================================");
    }

    public static void sucesso(String msg) {
        System.out.println("[OK] " + msg);
    }

    public static void aviso(String msg) {
        System.out.println("[!] " + msg);
    }

    public static void mostrar(Exibivel item) {
        System.out.println(item.exibir());
    }
}
