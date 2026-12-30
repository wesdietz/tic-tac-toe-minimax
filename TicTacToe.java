import java.util.Scanner;
import java.util.Random;
import java.util.List;
import java.util.ArrayList;

public class TicTacToe {

    private static char player;
    private static char ai;

    
    
    public static void main(String[] args) {
        char[][] gameBoard;
        gameBoard = new char[3][3];
        Scanner console = new Scanner(System.in);
        boolean isWon = false;
        Random n = new Random();
        boolean isPlayerTurn = true;
        int startingTurn = n.nextInt(2);
        
        if (startingTurn == 0) {
            System.out.println("You are Xs. You get to go first.");
            player = 'X';
            ai = 'O';
            
        } else {
            isPlayerTurn = false;
            System.out.println("You are Os. You go second.");
            player = 'O';
            ai = 'X';
            
        }
        int[] aiPlay;
        while (!isWon) {
            List<Character> list = new ArrayList<>();
            for (char[] row : gameBoard) {
                for (char c : row) {
                    list.add(c);
                }
            }
            displayBoard(gameBoard);
            if (opponentHasWon(gameBoard, player)) {
                System.out.println("You won!");
                isWon = true;
            } else if (opponentHasWon(gameBoard, ai)) {
                System.out.println("You lost lmao");
                isWon = true;
            } else if (!opponentHasWon(gameBoard, player) && 
                      !opponentHasWon(gameBoard, ai) && !list.contains('\0')) {
                System.out.println("It's a draw.");
                isWon = true;
            } else if (isPlayerTurn) {
                System.out.print("Choose your play index: ");
                
                gameBoard[console.nextInt() - 1][console.nextInt() - 1] = player;
                System.out.println("\nYour play:\n");
                isPlayerTurn = false;
            } else {

                aiPlay = findBestMove(gameBoard);
                
                gameBoard[aiPlay[0]][aiPlay[1]] = ai;
                System.out.println("AIs play:\n");
                isPlayerTurn = true;
            }
            
        }
            
    }
    
    public static int[] findBestMove(char[][] gameState) {
        
        int bestMove = -2;
        int[] bestMoveIndex = {0, 0};
        boolean isMax = false;
        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (gameState[i][j] == '\0') {
                    gameState[i][j] = ai;
                    int returnedMove = minimax(gameState, isMax);
                    if (returnedMove > bestMove) {
                        bestMove = returnedMove;
                        bestMoveIndex[0] = i;
                        bestMoveIndex[1] = j;
                    }
                    gameState[i][j] = '\0';
                }
                
            }
        }
        
        return bestMoveIndex;    
        
    }
    
    public static int minimax(char[][] gameState, boolean isMax) {
           
        
        List<Character> list = new ArrayList<>();
            for (char[] row : gameState) {
                for (char c : row) {
                    list.add(c);
                }
            }
            
        if (opponentHasWon(gameState, player)) {
            return -1;
        } else if (opponentHasWon(gameState, ai)) {
            return 1;
        } else if (!opponentHasWon(gameState, player) && 
                  !opponentHasWon(gameState, ai) && !list.contains('\0')) {
            return 0;
        } else {
        
            if (isMax) {
                int bestScore = -2;
                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        if (gameState[i][j] == '\0') {
                            gameState[i][j] = ai;
                            bestScore = Math.max(minimax(gameState, false), bestScore);
                            gameState[i][j] = '\0';
                        }    
                           
                    }
                }
                return bestScore;  
            } else {
                int bestScore = 2;
                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        if (gameState[i][j] == '\0') {
                            gameState[i][j] = player;
                            bestScore = Math.min(minimax(gameState, true), bestScore);
                            gameState[i][j] = '\0';
                            
                            
                        }   
                             
                    } 
                }
                return bestScore;     
            }  
        }         
    }
    
    public static boolean opponentHasWon(char[][] gameState, char op) {
    
        return (gameState[0][0] == op && gameState[0][1] == op && gameState[0][2] == op) ||
               (gameState[1][0] == op && gameState[1][1] == op && gameState[1][2] == op) ||
               (gameState[2][0] == op && gameState[2][1] == op && gameState[2][2] == op) ||
               (gameState[0][0] == op && gameState[1][0] == op && gameState[2][0] == op) ||
               (gameState[0][1] == op && gameState[1][1] == op && gameState[2][1] == op) ||
               (gameState[0][2] == op && gameState[1][2] == op && gameState[2][2] == op) ||
               (gameState[0][0] == op && gameState[1][1] == op && gameState[2][2] == op) ||
               (gameState[0][2] == op && gameState[1][1] == op && gameState[2][0] == op);
    }
    
    public static void displayBoard(char[][] gameState) {
        
        
        
        
        for (char[] row : gameState) {
            for (int i = 0; i < row.length - 1; i++){
                System.out.print(" " + row[i] + " " + "|");
                
            }
            System.out.println(" " + row[2]);
                
            if (row != gameState[2]) {
                System.out.print("---+---+---");
            }
            System.out.println();
        }
    }

}