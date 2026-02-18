import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        System.out.println("\n" + "=".repeat(70));
        System.out.println("TEST 1: GENERATOR KRUSKAL");
        System.out.println("=".repeat(70));

        MazeGenerator maze = new MazeGenerator();
        maze.generateMazeKruskal();
        maze.displayMaze();

        ArrayList<Position> pathBFS = maze.findPathWithCollectiblesBFS();
        if (pathBFS != null) {
            System.out.println("\nBFS: Długość: " + pathBFS.size() + " pól");
            maze.displayMazeWithPath(pathBFS);
            maze.checkCollectibles(pathBFS);
        }

        ArrayList<Position> pathDFS = maze.findPathWithCollectiblesDFS();
        if (pathDFS != null) {
            System.out.println("\nDFS: Długość: " + pathDFS.size() + " pól");
            maze.displayMazeWithPath(pathDFS);
            maze.checkCollectibles(pathDFS);
        }

        System.out.println("\n" + "=".repeat(70));
        System.out.println("PORÓWNANIE ALGORYTMÓW WYSZUKIWANIA - KRUSKAL");
        System.out.println("=".repeat(70));
        if (pathBFS != null && pathDFS != null) {
            System.out.println("┌──────────────────────────────────────────────────────────────┐");
            System.out.println("│ Algorytm    Długość    Struktura danych                      │");
            System.out.println("├──────────────────────────────────────────────────────────────┤");
            System.out.printf("│ BFS         %-9d   Kolejka (FIFO)                         │%n", pathBFS.size());
            System.out.printf("│ DFS         %-9d   Stos (LIFO)                            │%n", pathDFS.size());
            System.out.println("└──────────────────────────────────────────────────────────────┘");
            System.out.println("Różnica długości: " + (pathDFS.size() - pathBFS.size()) + " pól");
        }

        System.out.println("\n" + "=".repeat(70));
        System.out.println("=".repeat(70));

        if (pathBFS != null) {
            boolean hasAlternativeBFS = maze.hasAlternativePath(pathBFS);
            System.out.println("KRUSKAL - sprawdzenie dla ścieżki BFS:");
            if (hasAlternativeBFS) {
                System.out.println("Istnieje więcej niż jedna droga do wyjścia");
            } else {
                System.out.println("Istnieje tylko jedna droga.");
            }
        }

        if (pathDFS != null) {
            boolean hasAlternativeDFS = maze.hasAlternativePath(pathDFS);
            System.out.println("\nKRUSKAL - sprawdzenie dla ścieżki DFS:");
            if (hasAlternativeDFS) {
                System.out.println("Istnieje więcej niż jedna droga do wyjścia");
            } else {
                System.out.println("Istnieje tylko jedna droga.");
            }
        }

        System.out.println("\n" + "=".repeat(70));
        System.out.println("TEST 2: GENERATOR PRIMA");
        System.out.println("=".repeat(70));

        MazeGenerator maze2 = new MazeGenerator();
        maze2.generateMazePrim();
        maze2.displayMaze();

        ArrayList<Position> pathPrimBFS = maze2.findPathWithCollectiblesBFS();
        if (pathPrimBFS != null) {
            System.out.println("\nBFS: Długość: " + pathPrimBFS.size() + " pól");
            maze2.displayMazeWithPath(pathPrimBFS);
            maze2.checkCollectibles(pathPrimBFS);
        }

        ArrayList<Position> pathPrimDFS = maze2.findPathWithCollectiblesDFS();
        if (pathPrimDFS != null) {
            System.out.println("\nDFS: Długość: " + pathPrimDFS.size() + " pól");
            maze2.displayMazeWithPath(pathPrimDFS);
            maze2.checkCollectibles(pathPrimDFS);
        }

        System.out.println("\n" + "=".repeat(70));
        System.out.println("PORÓWNANIE ALGORYTMÓW WYSZUKIWANIA - PRIMA");
        System.out.println("=".repeat(70));
        if (pathPrimBFS != null && pathPrimDFS != null) {
            System.out.println("┌──────────────────────────────────────────────────────────────┐");
            System.out.println("│ Algorytm    Długość    Struktura danych                      │");
            System.out.println("├──────────────────────────────────────────────────────────────┤");
            System.out.printf("│ BFS         %-9d   Kolejka (FIFO)                         │%n", pathPrimBFS.size());
            System.out.printf("│ DFS         %-9d   Stos (LIFO)                            │%n", pathPrimDFS.size());
            System.out.println("└──────────────────────────────────────────────────────────────┘");
            System.out.println("Różnica długości: " + (pathPrimDFS.size() - pathPrimBFS.size()) + " pól");
        }

        System.out.println("\n" + "=".repeat(70));
    }
}