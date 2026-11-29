package br.edu.biblioteca;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Optional;

public class FilaReservas {

    private static final int CAPACIDADE_MAXIMA = 5;

    private final Deque<String> professores = new ArrayDeque<>();
    private final Deque<String> alunos = new ArrayDeque<>();

    public void reservar(String usuario, TipoUsuario tipo) {
        validarUsuario(usuario);
        if (tipo == null) {
            throw new IllegalArgumentException("Tipo de usuario obrigatorio.");
        }
        if (tipo == TipoUsuario.VISITANTE) {
            throw new IllegalStateException("Visitantes nao podem reservar.");
        }
        if (buscarPosicao(usuario) != 0) {
            throw new IllegalStateException("Usuario ja possui reserva.");
        }
        if (tamanho() >= CAPACIDADE_MAXIMA) {
            throw new IllegalStateException("Fila de reservas cheia.");
        }
        if (tipo == TipoUsuario.PROFESSOR) {
            professores.addLast(usuario);
        } else {
            alunos.addLast(usuario);
        }
    }

    public int tamanho() {
        return professores.size() + alunos.size();
    }

    public int posicao(String usuario) {
        validarUsuario(usuario);
        return buscarPosicao(usuario);
    }

    private int buscarPosicao(String usuario) {
        int posicao = 1;
        for (String professor : professores) {
            if (professor.equals(usuario)) {
                return posicao;
            }
            posicao++;
        }
        for (String aluno : alunos) {
            if (aluno.equals(usuario)) {
                return posicao;
            }
            posicao++;
        }
        return 0;
    }

    public boolean cancelar(String usuario) {
        validarUsuario(usuario);
        return professores.remove(usuario) || alunos.remove(usuario);
    }

    public Optional<String> proximo() {
        if (!professores.isEmpty()) {
            return Optional.of(professores.removeFirst());
        }
        return Optional.ofNullable(alunos.pollFirst());
    }

    private void validarUsuario(String usuario) {
        if (usuario == null || usuario.isBlank()) {
            throw new IllegalArgumentException("Usuario obrigatorio.");
        }
    }
}
