public final class Game {
    private final char[] board = {'1', '2', '3', '4', '5', '6', '7', '8', '9'};
    private char player = 'X';
    private int moves;

    public char currentPlayer() {
        return player;
    }

    public void move(int cell) throws GameError {
        if (finished()) {
            throw new GameError("Партію вже завершено.");
        }
        if (cell < 1 || cell > board.length) {
            throw new GameError("Номер клітинки має бути від 1 до 9.");
        }
        int index = cell - 1;
        if (board[index] == 'X' || board[index] == 'O') {
            throw new GameError("Клітинка " + cell + " зайнята. Оберіть іншу.");
        }
        board[index] = player;
        moves++;
        if (!finished()) {
            player = player == 'X' ? 'O' : 'X';
        }
    }

    private boolean line(int a, int b, int c) {
        return board[a] == board[b] && board[b] == board[c];
    }

    public boolean won() {
        for (int i = 0; i < 3; i++) {
            int start = 3 * i;
            if (line(start, start + 1, start + 2) || line(i, i + 3, i + 6)) {
                return true;
            }
        }
        return line(0, 4, 8) || line(2, 4, 6);
    }

    public boolean finished() {
        return moves == 9 || won();
    }

    public void printBoard() {
        for (int i = 0; i < 9; i += 3) {
            System.out.printf(" %c | %c | %c%n", board[i], board[i + 1], board[i + 2]);
        }
    }
}
