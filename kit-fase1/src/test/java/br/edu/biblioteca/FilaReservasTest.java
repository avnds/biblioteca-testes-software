package br.edu.biblioteca;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FilaReservasTest {

    @Test
    void deveIniciarComFilaVazia() {
        FilaReservas fila = new FilaReservas();

        assertEquals(0, fila.tamanho());
        assertEquals(Optional.empty(), fila.proximo());
    }
}
