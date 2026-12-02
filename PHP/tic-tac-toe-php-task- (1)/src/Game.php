<?php
include_once('Board.php');

class Game {

    const WINNER_PLAYS = 
        [
            [[0,0], [0,1], [0,2]],
            [[1,0], [1,1], [1,2]],
            [[2,0], [2,1], [2,2]],
            //DVD: Horizontales
            [[0,0], [1,0], [2,0]],
            [[0,1], [1,1], [2,1]],
            [[0,2], [1,2], [2,2]],
            //DVD: Verticales
            [[0,0], [1,1], [2,2]],
            [[0,2], [1,1], [2,0]]
            //DVD: Diagonales
        ];
    
    const PLAYER_TOKEN = "❌"; 
    const CPU_TOKEN = "✅";
    //DVD: Si se quiere cambiar la visualizacion de las fichas solo hay que cambiar esto. Probar estos ❌ ✅ 🌈 🎟️  🍔
    private Board $board;
    private string $winner;

    public function __construct() {
        $this->board = new Board();
        $this->winner = "";
    }
    //DVD: Esto construye el tablero en la memoria

    public function print(): void {
        $this->board->render();
    }
    //DVD: Esto IMPRIME el tablero (render) en pantalla

    public function playerMove(int $row, int $column): void {
        if($this->board->isEmptyCell($row,$column)) {
            $this->board->setCell($row,$column,self::PLAYER_TOKEN);
            //BUG: Cpu always move. Even when human has winner play done. How can we fix that?
            //DVD: Aqui ens falta, despres de fer el moviment del jugador, comprobar que no hi hagi jugada guanyadora, comprobar que no hi hagi empat, i nomes llavors permetre jugada de la cpu
            if (!$this->isFinished()) {
                $this->cpuMove();
            }
        } 
    }

    public function isFinished(): bool {
        //TODO: How can we make game finish and show result message?
        //DVD: comprovar condicio: el joc s'acaba quan hi ha un guanyador o hi ha empat.
        
        return $this->hasWinner() || $this->hasDraw();
        }

    public function showResult(): string {
        $output = match($this->winner) {
            self::PLAYER_TOKEN => "Player won!",
            self::CPU_TOKEN => "CPU won!",
            '' => "Draw!"
        };
        return $output;
    }

    private function hasWinner(): bool {
        $gameOver = false;
        for($i = 0; $i < count(self::WINNER_PLAYS) && !$gameOver; ++$i) {
            $gameOver = $this->checkWinnerPlayResult(self::WINNER_PLAYS[$i]);
        }
        return $gameOver;
    }

    private function hasDraw(): bool {
        return $this->board->isFull();
    }

    private function cpuMove() {
        $emptyPositions = $this->board->getEmptyPositions();
        if(count($emptyPositions) > 0) {
            $emptyPosition = $emptyPositions[array_rand($emptyPositions)];
            $this->board->setCell($emptyPosition[0],$emptyPosition[1],self::CPU_TOKEN);
        }
    }

    private function checkWinnerPlayResult(array $winnerPlay): bool {
        [$a, $b, $c] = $winnerPlay;
        if (
            $_SESSION['board'][$a[0]][$a[1]] !== '' &&
            $_SESSION['board'][$a[0]][$a[1]] === $_SESSION['board'][$b[0]][$b[1]] &&
            $_SESSION['board'][$b[0]][$b[1]] === $_SESSION['board'][$c[0]][$c[1]]
        ) {
            $this->winner = $_SESSION['board'][$a[0]][$a[1]];
            return true;
        }
        return false;
    }
}