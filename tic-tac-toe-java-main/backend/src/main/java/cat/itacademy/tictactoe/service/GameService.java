package cat.itacademy.tictactoe.service;

import cat.itacademy.tictactoe.model.GameResponse;
import cat.itacademy.tictactoe.model.MoveRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class GameService {

    // Constants del tauler.
    // El frontend espera aquests valors numèrics:
    // 0 = casella buida, 1 = jugador, 2 = màquina.
    private static final int EMPTY = 0;
    private static final int PLAYER = 1;
    private static final int MACHINE = 2;

    // Constants d'estat de la partida.
    // Aquests textos es retornen al frontend dins de la response.
    private static final String IN_PROGRESS = "IN_PROGRESS";
    private static final String PLAYER_WON = "PLAYER_WON";
    private static final String MACHINE_WON = "MACHINE_WON";
    private static final String DRAW = "DRAW";
    private static final String INVALID_MOVE = "INVALID_MOVE";

    // TODO: descriu que representen aquests atributs i què vol dir que siguin "private"
    private int[][] board = createEmptyBoard();
    // Atribut de la classe d'inici del programa, establint el tauler board com a buit (dos arrays buits que serveixen per les coordenades de la matriu de 3x3)
    private String actualStatus = IN_PROGRESS;
    // Atribut de classe d'inici del programa, establint l'estat inicial "In Progress" per a poder jugar
    private final Random random = new Random();
    // Atribut d'inici del programa, establint el metode Random que s'utilitzara pels moviments de la maquina (sempre aleatoris, utilitzant la util.Random de java)
    // Aquests atributs son privats per a que no siguin modificats externament, nomes es pot modificar des de dintre de GameService mitjançant els mètodes d'aquesta classe

    // TODO: descriu que fa aquest mètode línea a línea i què vol dir que sigui "public"
    public GameResponse startGame() {
        // Aquest es el metode que inicia una nova partida
        System.out.println("Service: starting a new game");
        // imprimeix el missatge de info per avisar que s'ha començat una partida
        board = createEmptyBoard();
        // reinicia el tauler ficant-lo buit de nou, descartant lo que hi havia
        actualStatus = IN_PROGRESS;
        // i deixa la partida en estat In Progress per a poder fer moviments (comença sempre l'usuari)
        return new GameResponse(board, actualStatus, "Game started");
        // crea l'objecte de resposta, amb l'estat del tauler, el status de la partida, i un missatge per a l'usuari.
    }
    // Aquest metode es public per a que pugui ser utilitzat per controladors externs a GameService
    // TODO: descriu que fa aquest mètode, perquè és públic i des d'on s'utilitza
    public GameResponse playMove(MoveRequest moveRequest) {
        System.out.println("Service: processing player move row=" + moveRequest.getRow() + ", col=" + moveRequest.getCol());
        // Aquest metode sembla que es l'encarregat de processar un turn complet: valida la jugada, la dibuixa al tauler, comprova si hi ha guanyador o empat, fa jugar a la maquina, i torna a comprovar. Rep les coordenades al MoveRequest, i retorna un GameResponse. Es public ja que sembla que el fa servir GameController.playmove.

        // TODO: descriu que fa aquest bloc de codi línea a línea
        if (!actualStatus.equals(IN_PROGRESS) || !isValidMove(moveRequest)) {
            // Comprova si la partida no esta IN PROGRESS, o si la jugada NO es valida.
            System.out.println("Service: invalid move");
            // imprimeix a la consola el missatge
            return new GameResponse(board, INVALID_MOVE, "Invalid move");
            // retorna el mateix board (igual com estava, sense canvis), l'estat a INVALID MOVE i un missatge de info.
        }

        // TODO: que fa aquesta línea?
        board[moveRequest.getRow()][moveRequest.getCol()] = PLAYER;
        // Aixo col.loca la jugada del PLAYER (amb el codi 1) a les coordenades indicades per la jugada.

        // TODO: Què comprova aquest bloc de codi, com i que passa?
        if (hasWinner(PLAYER)) {
            // comprova si, després de la jugada, hi ha posició guanyadora del jugador
            actualStatus = PLAYER_WON;
            // si es aixi, canvia l'estatus a PLAYER WON
            return new GameResponse(board, actualStatus, "Player won");
            // Es retorna l'estat del tauler amb el missatge i s'acaba la partida amb el return, aixi que la maquina no arriba a jugar.
        }

        // TODO: Què comprova aquest bloc de codi, com i que passa?
        if (isDraw()) {
            // comprova si hi ha un empat (totes les caselles ocupades). Ja hem comprovat abans si hi havia guanyador, aixi que si totes les caselles estan ocupades pero hi ha guanyador, farem return a l'anterior bloc de codi i no arribarem aqui.
            actualStatus = DRAW;
            // canvia l'estatus a DRAW
            return new GameResponse(board, actualStatus, "Draw");
            // retorna l'estat del tauler amb el missatge d'empat
        }

        // TODO: Què és això i que fa?
        this.playMachineMove();
        // crida al metode de la mateixa classe per a que la maquina faci la seva jugada (linea 126), que fa que la maquina fiqui una fitxa en una casella valida aleatoria

        // TODO: Què comprova aquest bloc de codi, com i que passa?
        if (hasWinner(MACHINE)) {
            // Si es compleix que les fitxes de la maquina estan en una posicio de victoria
            actualStatus = MACHINE_WON;
            // canvia l'estatus a MACHINE WON
            return new GameResponse(board, actualStatus, "Machine won");
            // i retornem una resposta de joc amb el tauler actualitzat, l'estatus actualitzat, i el missatge de que ha guanyat la maquina
        }

        // TODO: Què comprova aquest bloc de codi, com i que passa?
        if (isDraw()) {
            // si el tauler esta en un estat d'empat
            actualStatus = DRAW;
            // canvia l'estat del joc a DRAW
            return new GameResponse(board, actualStatus, "Draw");
            // retorna una resposta de joc amb el tauler actualitzat, l'estat actualitzat, i el missatge d'empat
        }

        return new GameResponse(board, actualStatus, "Turn processed");
        // si no hi ha hagut victoria de la maquina, o empat, retorna l'estat del tauler, el nou estatus del joc, i el missatge de que el torn ha sigut processat
    }
    // TODO: Descriu que fa aquest mètode, quin tipus de dada retorna,
    private boolean isInsideBoard(int row, int col) {
        return row >= 0 && row <= 2 && col >= 0 && col <= 2;
    }
    // metode per comprobar si una jugada esta dintre del tauler: comproba que fila i columna de la senyal estiguin dintre del rang 0-2, si no, retorna fals

    // TODO: Descriu que fa aquest mètode, quin tipus de dada retorna,
    private boolean isValidMove(MoveRequest moveRequest) {
        // creem el metode isValidMove per a validar els moveRequest
        int row = moveRequest.getRow();
        // agafem la fila del request amb el getter
        int col = moveRequest.getCol();
        // agafem la columna del request amb el getter

        if (!isInsideBoard(row, col)) {
            // si la jugada assenyala fora del tauler
            return false;
            // retornem fals (moviment invalid)
        }
        // if (board[row][col] == EMPTY) {
        //      return;
        // aquesta de dalt es lo mateix que la de baix, la de baix es mes bonica
        return board[row][col] == EMPTY;
        // i retornem TRUE nomes si la jugada assenyala a una casella buida del tauler
    }
    // Aquesta es la part de codi que he canviat perque nomes donava false, per tant sempre donava que els moviments eren invalids

    // TODO: Intenta entendre que fa aquest mètode en general i, si pots, línea a línea
    private void playMachineMove() {
        // creem el metode que fara el moviment de la maquina
        List<MoveRequest> availableMoves = new ArrayList<>();
        // creem un ArrayList buit on hi ficarem tots els moviments possibles de la maquina (caselles buides)

        for (int row = 0; row < board.length; row++) {
            // recorrem totes les caselles possibles de fila
            for (int col = 0; col < board[row].length; col++) {
                // recorrem totes les caselles possibles de columna
                if (board[row][col] == EMPTY) {
                    // si la fila+columna que estem assenyalant esta buida
                    availableMoves.add(new MoveRequest(row, col));
                    // l'afegim a la llista de possibles moviments
                }
            }
        }

        MoveRequest machineMove = availableMoves.get(random.nextInt(availableMoves.size()));
        // el MoveRequest del moviment de la màquina sera llavors elegit aleatòriament entre tots els moviments legals dintre de la llista que hem creat
        System.out.println("Service: machine plays row=" + machineMove.getRow() + ", col=" + machineMove.getCol());
        // imprimim per pantalla el moviment que s'ha elegit
        board[machineMove.getRow()][machineMove.getCol()] = MACHINE;
        // i dibuixem la casella elegida amb el simbol de la maquina (2)
    }

    // TODO: Què fa aquest mètode y que representa el seu paràmetre?
    // el metode comprova si hi ha guanyador, comprovant si 3 caselles consecutives (horitzontal, vertical o diagonal) tenen el mateix simbol 1 o 2 (mark es si la casella esta pintada, aixi que no pot ser 0)
    // TODO: Es reutilitza? si es així, desde on?
    // s'utilitza a les linies 70 i 92 per comprobar si la persona jugadora o la maquina tenen posicio guanyadora despres de fer el seu moviment
    private boolean hasWinner(int mark) {
        if (hasWinningRow(mark)) return true;
        if (hasWinningColumn(mark)) return true;
        if (hasWinningDiagonal(mark)) return true;

		return false;
    }

    private boolean hasWinningRow(int mark) {
        for (int[] ints : board) {
            if (ints[0] == mark && ints[1] == mark && ints[2] == mark) {
                return true;
            }
        }

        return false;
    }

    private boolean hasWinningColumn(int mark) {
        for (int col = 0; col < board.length; col++) {
            if (board[0][col] == mark && board[1][col] == mark && board[2][col] == mark) {
                return true;
            }
        }

        return false;
    }

    private boolean hasWinningDiagonal(int mark) {
        return board[0][0] == mark && board[1][1] == mark && board[2][2] == mark
                || board[0][2] == mark && board[1][1] == mark && board[2][0] == mark;
    }

    // TODO: que fa aquest mètode?
    // Comprova si la posicio del tauler actual es un empat - o sigui, que totes les caselles estan pintades (1 o 2). No necessita comprobar si hi ha guanyador perque comprovem hasWinner abans.
    private boolean isDraw() {
        for (int[] row : board) {
            for (int cell : row) {
                if (cell == EMPTY) {
                    return false;
                }
            }
        }

        return true;
    }

    // TODO: que fa aquest mètode i desde on s'utilitza?
    // aquest metode es l'encarregat de dibuixar el tauler buit de joc
    // s'utilitza quan s'inicialitza el programa i tambe quan demanem un joc nou (linies 30 i 43). Es privat, ja que nomes l'ha de poder fer servir aquesta classe des dels metodes assignats
    private int[][] createEmptyBoard() {
        return new int[][]{
                {EMPTY, EMPTY, EMPTY},
                {EMPTY, EMPTY, EMPTY},
                {EMPTY, EMPTY, EMPTY}
        };
    }

}
