package br.com.treinos.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Entrada {

    private static Scanner scanner = new Scanner(System.in);
    public static DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static String lerTexto(String msg) {
        while (true) {
            System.out.print(msg);
            String valor = scanner.nextLine().trim();
            if (!valor.isEmpty()) {
                return valor;
            }
            System.out.println("Campo obrigatório.");
        }
    }

    public static int lerInt(String msg) {
        while (true) {
            String valor = lerTexto(msg);
            try {
                return Integer.parseInt(valor);
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro.");
            }
        }
    }

    public static double lerDouble(String msg) {
        while (true) {
            String valor = lerTexto(msg).replace(",", ".");
            try {
                return Double.parseDouble(valor);
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido (ex.: 72,5).");
            }
        }
    }

    public static LocalDate lerData(String msg) {
        while (true) {
            String valor = lerTexto(msg);
            try {
                return LocalDate.parse(valor, FORMATO_DATA);
            } catch (DateTimeParseException e) {
                System.out.println("Use o formato dd/mm/aaaa.");
            }
        }
    }

    public static boolean confirmar(String msg) {
        String resp = lerTexto(msg + " (s/n): ");
        return resp.equalsIgnoreCase("s");
    }

    public static void pausar() {
        System.out.print("\nPressione Enter para continuar...");
        scanner.nextLine();
    }
}
