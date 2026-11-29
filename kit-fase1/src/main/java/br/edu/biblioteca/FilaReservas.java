package br.edu.biblioteca;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Optional;

public class FilaReservas {

    private final Deque<String> reservas = new ArrayDeque<>();

    public void reservar(String usuario, TipoUsuario tipo) {
        reservas.addLast(usuario);
    }

    public int tamanho() {
        return reservas.size();
    }

    public Optional<String> proximo() {
        return Optional.ofNullable(reservas.pollFirst());
    }
}
