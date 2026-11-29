package br.edu.biblioteca;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FilaReservasTest {

    @Test
    void deveIniciarComFilaVazia() {
        FilaReservas fila = new FilaReservas();

        assertEquals(0, fila.tamanho());
        assertEquals(Optional.empty(), fila.proximo());
    }

    @Test
    void deveRetirarAlunosNaOrdemDeChegada() {
        FilaReservas fila = new FilaReservas();
        fila.reservar("Ana", TipoUsuario.ALUNO);
        fila.reservar("Bruno", TipoUsuario.ALUNO);

        assertEquals(2, fila.tamanho());
        assertEquals(Optional.of("Ana"), fila.proximo());
        assertEquals(1, fila.tamanho());
        assertEquals(Optional.of("Bruno"), fila.proximo());
        assertEquals(0, fila.tamanho());
        assertEquals(Optional.empty(), fila.proximo());
    }

    @Test
    void devePriorizarProfessoresNaOrdemDeChegada() {
        FilaReservas fila = new FilaReservas();
        fila.reservar("Ana", TipoUsuario.ALUNO);
        fila.reservar("Carlos", TipoUsuario.PROFESSOR);
        fila.reservar("Bruno", TipoUsuario.ALUNO);
        fila.reservar("Daniela", TipoUsuario.PROFESSOR);

        assertEquals(4, fila.tamanho());
        assertEquals(Optional.of("Carlos"), fila.proximo());
        assertEquals(Optional.of("Daniela"), fila.proximo());
        assertEquals(Optional.of("Ana"), fila.proximo());
        assertEquals(Optional.of("Bruno"), fila.proximo());
    }

    @Test
    void deveRejeitarReservaDeVisitante() {
        FilaReservas fila = new FilaReservas();

        assertThrows(IllegalStateException.class,
                () -> fila.reservar("Visitante", TipoUsuario.VISITANTE));
        assertEquals(0, fila.tamanho());
    }

    @Test
    void deveRejeitarReservaDuplicadaMesmoComOutroTipo() {
        FilaReservas fila = new FilaReservas();
        fila.reservar("Ana", TipoUsuario.ALUNO);
        fila.reservar("Bruno", TipoUsuario.ALUNO);

        assertThrows(IllegalStateException.class,
                () -> fila.reservar("Ana", TipoUsuario.ALUNO));
        assertThrows(IllegalStateException.class,
                () -> fila.reservar("Ana", TipoUsuario.PROFESSOR));
        assertEquals(2, fila.tamanho());
        assertEquals(Optional.of("Ana"), fila.proximo());
        assertEquals(Optional.of("Bruno"), fila.proximo());
    }

    @Test
    void deveLimitarFilaACincoReservasELiberarVagaAoRetirar() {
        FilaReservas fila = new FilaReservas();
        fila.reservar("Ana", TipoUsuario.ALUNO);
        fila.reservar("Bruno", TipoUsuario.ALUNO);
        fila.reservar("Carlos", TipoUsuario.PROFESSOR);
        fila.reservar("Daniela", TipoUsuario.ALUNO);
        fila.reservar("Elisa", TipoUsuario.PROFESSOR);

        assertEquals(5, fila.tamanho());
        assertThrows(IllegalStateException.class,
                () -> fila.reservar("Felipe", TipoUsuario.ALUNO));
        assertThrows(IllegalStateException.class,
                () -> fila.reservar("Gabriela", TipoUsuario.PROFESSOR));
        assertEquals(5, fila.tamanho());

        assertEquals(Optional.of("Carlos"), fila.proximo());
        fila.reservar("Felipe", TipoUsuario.ALUNO);
        assertEquals(5, fila.tamanho());
    }

    @Test
    void deveCancelarReservasEPreservarAOrdemDasRestantes() {
        FilaReservas fila = new FilaReservas();
        fila.reservar("Ana", TipoUsuario.ALUNO);
        fila.reservar("Carlos", TipoUsuario.PROFESSOR);
        fila.reservar("Bruno", TipoUsuario.ALUNO);
        fila.reservar("Daniela", TipoUsuario.PROFESSOR);
        fila.reservar("Elisa", TipoUsuario.ALUNO);

        assertTrue(fila.cancelar("Carlos"));
        assertTrue(fila.cancelar("Bruno"));
        assertFalse(fila.cancelar("Carlos"));
        assertEquals(3, fila.tamanho());
        assertEquals(Optional.of("Daniela"), fila.proximo());
        assertEquals(Optional.of("Ana"), fila.proximo());
        assertEquals(Optional.of("Elisa"), fila.proximo());
    }

    @Test
    void deveConsultarPosicaoNaOrdemAtualDaFila() {
        FilaReservas fila = new FilaReservas();
        fila.reservar("Ana", TipoUsuario.ALUNO);
        fila.reservar("Carlos", TipoUsuario.PROFESSOR);
        fila.reservar("Bruno", TipoUsuario.ALUNO);
        fila.reservar("Daniela", TipoUsuario.PROFESSOR);

        assertEquals(1, fila.posicao("Carlos"));
        assertEquals(2, fila.posicao("Daniela"));
        assertEquals(3, fila.posicao("Ana"));
        assertEquals(4, fila.posicao("Bruno"));
        assertEquals(0, fila.posicao("Elisa"));

        assertTrue(fila.cancelar("Daniela"));
        assertEquals(0, fila.posicao("Daniela"));
        assertEquals(2, fila.posicao("Ana"));
        assertEquals(Optional.of("Carlos"), fila.proximo());
        assertEquals(0, fila.posicao("Carlos"));
        assertEquals(1, fila.posicao("Ana"));
        assertEquals(2, fila.posicao("Bruno"));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "\t"})
    void deveRejeitarUsuarioInvalidoAoReservar(String usuario) {
        FilaReservas fila = new FilaReservas();

        assertThrows(IllegalArgumentException.class, () -> fila.reservar(usuario, TipoUsuario.ALUNO));
        assertEquals(0, fila.tamanho());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "\t"})
    void deveRejeitarUsuarioInvalidoAoCancelar(String usuario) {
        FilaReservas fila = new FilaReservas();

        assertThrows(IllegalArgumentException.class, () -> fila.cancelar(usuario));
        assertEquals(0, fila.tamanho());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "\t"})
    void deveRejeitarUsuarioInvalidoAoConsultarPosicao(String usuario) {
        FilaReservas fila = new FilaReservas();

        assertThrows(IllegalArgumentException.class, () -> fila.posicao(usuario));
        assertEquals(0, fila.tamanho());
    }

    @Test
    void deveRejeitarTipoNuloAoReservar() {
        FilaReservas fila = new FilaReservas();

        assertThrows(IllegalArgumentException.class, () -> fila.reservar("Ana", null));
        assertEquals(0, fila.tamanho());
    }
}
