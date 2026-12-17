package Main;

import boardGame.*;
import pieces.*;
import Chess.*;
import views.*;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ChessMatch chessMatch = new ChessMatch();
        List<ChessPiece> capturedChessPieces = new ArrayList<>();
      
        System.out.println("WELCOME TO CONSOLE CHESS GAME");
        System.out.print("To start the game enter y or yes: ");
        if (!sc.hasNextLine()) return;
        String init = sc.nextLine().trim();
        
        if(init.equalsIgnoreCase("Y") || init.equalsIgnoreCase("yes")) {
            while (!chessMatch.isCheckMate()) {
                try {
                    System.out.print(BoardColors.ANSI_RESET);
                    BoardView.clearScreen();
                    BoardView.printMatch(chessMatch, capturedChessPieces);
                    System.out.println();
                     System.out.print("Source position: ");
                    ChessPosition source = BoardView.readChessPosition(sc);

                    boolean[][] possibleMoves = chessMatch.possibleMoves(source);
                    BoardView.clearScreen();
                    BoardView.printBoard(chessMatch.getPieces(), possibleMoves);
                    System.out.println();
                    System.out.print("Target position: ");
                    ChessPosition target = BoardView.readChessPosition(sc);
                    
                    String promotion = "Q";
                    if (chessMatch.isPromotionMove(source, target)) {
                        System.out.print("Promote to Q, R, B or N: ");
                        while (true) {
                            promotion = sc.nextLine().trim().toUpperCase(Locale.ROOT);
                            if (promotion.matches("[QRBN]")) break;
                            System.out.print("Choose Q, R, B or N: ");
                        }
                    }

                    ChessPiece capturedPiece = chessMatch.performChessMove(source, target, promotion);
                    if (capturedPiece != null) {
                        capturedChessPieces.add(capturedPiece);
                    }
                }
                catch (ChessException | InputMismatchException e) {
                    System.out.println(e.getMessage());
                }
                catch (NoSuchElementException e) {
                    return;
                }
            }

            BoardView.clearScreen();
            BoardView.printMatch(chessMatch, capturedChessPieces);
        }
    }
}