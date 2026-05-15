package br.com.streaming.util;

public class Validador {
    public static boolean isTextoValido(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }
}