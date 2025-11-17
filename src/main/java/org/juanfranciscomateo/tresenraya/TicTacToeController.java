package org.juanfranciscomateo.tresenraya;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.text.Text;
import javafx.event.ActionEvent;
/**
 * Controlador principal que maneja toda la logica del juego y los eventos.
 * Referencias a elementos de la interfaz y la logica del turno, comprobacion de ganador y reset.
 */
public class TicTacToeController {

    // Declaracion de los botones de la interfaz con Button.

    @FXML private Button b00, b01, b02;
    @FXML private Button b10, b11, b12;
    @FXML private Button b20, b21, b22;

    // Referencia al texto de estado, se muestra el estado de la partida por ejemplo turno de X".
    @FXML private Text statusText;

    // De quien es el turno declarado con una variable. Si es el turno de X es true, y si es el turno de O es false.
    private boolean playerX = true;

    /**
     * Este metodo se encarga de manejar el evento cuando pulsas la casilla (Button).
     * Comprueba si la casilla esta vacia, de estarlo coloca una X o O según el turno, verifica si hay
     * ganador o empate y alterna los turnos.
     */
    @FXML
    private void handleMove(ActionEvent event) {
        // Obtener el botón que fue pulsado a partir del evento.
        Button btn = (Button) event.getSource();
        // Si la casilla ya tiene algo, ignorar el evento.
        if (!btn.getText().isEmpty()) return;
        // Marcar la casilla con "X" o "O" según el turno.
        btn.setText(playerX ? "X" : "O");



        // Comprobar si ese movimiento ha provocado una victoria.
        if (checkWin()) {
            statusText.setText("¡Ganó " + (playerX ? "X" : "O") + "!");
            // Deshabilita el tablero cuando hay ganador.
            disableBoard();
        } else if (isBoardFull()) {
            // Si no hay ganador pero el tablero está lleno, es empate.
            statusText.setText("¡Empate!");
        } else {
            // Cambiar el turno y mostrar mensaje correspondiente.
            playerX = !playerX;
            statusText.setText("Turno de " + (playerX ? "X" : "O"));
        }
    }
    /**
     * Método que reinicia la partida a su estado inicial.
     */
    @FXML
    private void resetGame() {
        for (Button btn : new Button[]{b00, b01, b02, b10, b11, b12, b20, b21, b22}) {
            btn.setText("");
            btn.setDisable(false);
        }
        playerX = true;
        statusText.setText("Turno de X");
    }

    /**
     * Cierra la aplicación de manera inmediata.
     * Se ejecuta al pulsar el botón Salir.
     */
    @FXML
    private void exitGame() {
        System.exit(0);
    }


    /**
     * Comprueba si hay un ganador en filas, columnas o diagonales.
     * @return true si hay tres en raya iguales, false si no.
     */
    private boolean checkWin() {
        // Tablero en matriz para más comodidad y mejor visualizacion.
        Button[][] board = {
            {b00, b01, b02},
            {b10, b11, b12},
            {b20, b21, b22}
        };
        // Comprobación de filas y columnas.
        for (int i = 0; i < 3; i++) {
            if (!board[i][0].getText().isEmpty() &&
                board[i][0].getText().equals(board[i][1].getText()) &&
                board[i][0].getText().equals(board[i][2].getText())) {
                return true;
            }
            if (!board[0][i].getText().isEmpty() &&
                board[0][i].getText().equals(board[1][i].getText()) &&
                board[0][i].getText().equals(board[2][i].getText())) {
                return true;
            }
        }
        // Comprobación de las dos diagonales.
        if (!board[0][0].getText().isEmpty() &&
            board[0][0].getText().equals(board[1][1].getText()) &&
            board[0][0].getText().equals(board[2][2].getText())) {
            return true;
        }
        if (!board[0][2].getText().isEmpty() &&
            board[0][2].getText().equals(board[1][1].getText()) &&
            board[0][2].getText().equals(board[2][0].getText())) {
            return true;
        }
        return false;
    }
    /**
     * Comprueba si el tablero esta lleno, metodo para limpiar el tablero
     * @return true si el tablero está completo, false en caso contrario.
     */
    private boolean isBoardFull() {
        for (Button btn : new Button[]{b00, b01, b02, b10, b11, b12, b20, b21, b22}) {
            if (btn.getText().isEmpty()) return false;
        }
        return true;
    }
    /**
     * Deshabilita todas las casillas del tablero, impidiendo el uso del mismo.
     */
    private void disableBoard() {
        for (Button btn : new Button[]{b00, b01, b02, b10, b11, b12, b20, b21, b22}) {
            btn.setDisable(true);
        }
    }
}