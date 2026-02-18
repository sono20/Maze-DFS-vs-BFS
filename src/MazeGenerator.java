import javax.swing.plaf.nimbus.State;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class MazeGenerator {
    private static final int SIZE = 21;

    private int[][] maze;
    private Position start, end;
    private ArrayList<Position> collectibles;
    private Random random;

    public MazeGenerator() {
        maze = new int[SIZE][SIZE];
        collectibles = new ArrayList<>();
        random = new Random();
    }

    private class Wall {
        int wx, wy;
        int c1x, c1y;
        int c2x, c2y;

        public Wall(int wx, int wy, int c1x, int c1y, int c2x, int c2y) {
            this.wx = wx;
            this.wy = wy;
            this.c1x = c1x;
            this.c1y = c1y;
            this.c2x = c2x;
            this.c2y = c2y;
        }
    }

    private int getCellId(int x, int y) {
        int row = (x - 1) / 2;
        int col = (y - 1) / 2;
        return row * 10 + col;
    }

    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }

    private void union(int[] parent, int x, int y) {
        int rootX = find(parent, x);
        int rootY = find(parent, y);
        parent[rootX] = rootY;
    }

    public void generateMazeKruskal() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                maze[i][j] = 0;
            }
        }

        for (int i = 1; i < SIZE; i += 2) {
            for (int j = 1; j < SIZE; j += 2) {
                maze[i][j] = 1;
            }
        }

        ArrayList<Wall> walls = new ArrayList<>();
        for (int i = 1; i < SIZE; i += 2) {
            for (int j = 1; j < SIZE; j += 2) {
                if (j + 2 < SIZE) {
                    walls.add(new Wall(i, j + 1, i, j, i, j + 2));
                }
                if (i + 2 < SIZE) {
                    walls.add(new Wall(i + 1, j, i, j, i + 2, j));
                }
            }
        }

        Collections.shuffle(walls, random);

        int numCells = 100;
        int[] parent = new int[numCells];
        for (int i = 0; i < numCells; i++) {
            parent[i] = i;
        }

        for (Wall wall : walls) {
            int cell1 = getCellId(wall.c1x, wall.c1y);
            int cell2 = getCellId(wall.c2x, wall.c2y);

            if (find(parent, cell1) != find(parent, cell2)) {
                maze[wall.wx][wall.wy] = 1;
                union(parent, cell1, cell2);
            }
        }
        setStartAndEnd();
        placeCollectibles();
    }

    public void generateMazePrim() {

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                maze[i][j] = 0;
            }
        }

        ArrayList<Position> walls = new ArrayList<>();
        Position startCell = new Position(1, 1);
        maze[startCell.x][startCell.y] = 1;

        addWallsToList(startCell.x, startCell.y, walls);

        while (!walls.isEmpty()) {
            int idx = random.nextInt(walls.size());
            Position wall = walls.remove(idx);

            int[] dx = {-1, 1, 0, 0};
            int[] dy = {0, 0, -1, 1};

            for (int i = 0; i < 4; i++) {
                int nx = wall.x + dx[i];
                int ny = wall.y + dy[i];
                int ox = wall.x - dx[i];
                int oy = wall.y - dy[i];

                if (isValidCell(nx, ny) && isValidCell(ox, oy)) {
                    if (maze[nx][ny] == 1 && maze[ox][oy] == 0) {
                        maze[wall.x][wall.y] = 1;
                        maze[ox][oy] = 1;
                        addWallsToList(ox, oy, walls);
                        break;
                    } else if (maze[ox][oy] == 1 && maze[nx][ny] == 0) {
                        maze[wall.x][wall.y] = 1;
                        maze[nx][ny] = 1;
                        addWallsToList(nx, ny, walls);
                        break;
                    }
                }
            }
        }

        setStartAndEnd();
        placeCollectibles();
    }

    private void addWallsToList(int x, int y, ArrayList<Position> walls) {
        int[] dx = {-2, 2, 0, 0};
        int[] dy = {0, 0, -2, 2};

        for (int i = 0; i < 4; i++) {
            int nx = x + dx[i];
            int ny = y + dy[i];
            int wx = x + dx[i] / 2;
            int wy = y + dy[i] / 2;

            if (isValidCell(nx, ny) && maze[nx][ny] == 0) {
                Position wallPos = new Position(wx, wy);
                if (!walls.contains(wallPos)) {
                    walls.add(wallPos);
                }
            }
        }
    }

    private void shuffleArray(int[] array) {
        for (int i = array.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            int temp = array[i];
            array[i] = array[j];
            array[j] = temp;
        }
    }

    private boolean isValidCell(int x, int y) {
        return x > 0 && x < SIZE - 1 && y > 0 && y < SIZE - 1;
    }

    private void setStartAndEnd() {
        int startY = 1 + random.nextInt(10) * 2;
        start = new Position(0, startY);
        maze[0][startY] = 1;
        maze[1][startY] = 1;

        int endY = 1 + random.nextInt(10) * 2;
        end = new Position(SIZE - 1, endY);
        maze[SIZE - 1][endY] = 1;
        maze[SIZE - 2][endY] = 1;
    }

    private void placeCollectibles() {
        collectibles.clear();

        for (int i = 0; i < 4; i++) {
            while (true) {
                int x = 1 + random.nextInt(10) * 2;
                int y = 1 + random.nextInt(10) * 2;
                Position pos = new Position(x, y);

                if (maze[x][y] == 1 && !pos.equals(start) && !pos.equals(end) && !collectibles.contains(pos)) {
                    collectibles.add(pos);
                    break;
                }
            }
        }
    }

    public ArrayList<Position> findPathBFS() {
        Queue queue = new Queue();
        boolean[][] visited = new boolean[SIZE][SIZE];
        Position[][] parent = new Position[SIZE][SIZE];

        queue.enqueue(start);
        visited[start.x][start.y] = true;

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        while (!queue.isEmpty()) {
            Position current = queue.dequeue();

            if (current.x == end.x && current.y == end.y) {
                return reconstructPath(parent);
            }

            for (int i = 0; i < 4; i++) {
                int nx = current.x + dx[i];
                int ny = current.y + dy[i];

                if (nx >= 0 && nx < SIZE && ny >= 0 && ny < SIZE && maze[nx][ny] == 1 && !visited[nx][ny]) {
                    visited[nx][ny] = true;
                    parent[nx][ny] = current;
                    queue.enqueue(new Position(nx, ny));
                }
            }
        }

        return null;
    }

    public ArrayList<Position> findPathWithCollectiblesBFS() {

        StateQueue queue = new StateQueue();
        boolean[][][] visited = new boolean[SIZE][SIZE][16];
        Position[][][] parent = new Position[SIZE][SIZE][16];
        int[][][] parentMask = new int[SIZE][SIZE][16];

        queue.enqueue(new StateWithCollectibles(start, 0));
        visited[start.x][start.y][0] = true;

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        while (!queue.isEmpty()) {
            StateWithCollectibles current = queue.dequeue();
            Position pos = current.pos;
            int mask = current.collectedMask;

            int newMask = mask;

            for (int i = 0; i < collectibles.size(); i++) {
                if (collectibles.get(i).equals(pos)) {
                    newMask |= (1 << i);
                }
            }

            if (pos.x == end.x && pos.y == end.y && newMask == 15) {
                return reconstructPathWithMask(parent, parentMask, newMask);
            }

            for (int i = 0; i < 4; i++) {
                int nx = pos.x + dx[i];
                int ny = pos.y + dy[i];

                if (nx >= 0 && nx < SIZE && ny >= 0 && ny < SIZE && maze[nx][ny] == 1 && !visited[nx][ny][newMask]) {
                    visited[nx][ny][newMask] = true;
                    parent[nx][ny][newMask] = pos;
                    parentMask[nx][ny][newMask] = mask;
                    queue.enqueue(new StateWithCollectibles(new Position(nx, ny), newMask));
                }
            }
        }
        return null;
    }

    private ArrayList<Position> reconstructPathWithMask(Position[][][] parent, int[][][] parentMask, int finalMask) {
        ArrayList<Position> path = new ArrayList<>();
        Position current = end;
        int mask = finalMask;

        while (current != null) {
            path.add(current);
            Position next = parent[current.x][current.y][mask];
            if (next != null) {
                mask = parentMask[current.x][current.y][mask];
            }
            current = next;
        }
        Collections.reverse(path);
        return path;
    }

    public ArrayList<Position> findPathDFS(){
        Stack stack = new Stack();
        boolean[][] visited = new boolean[SIZE][SIZE];
        Position[][] parent = new Position[SIZE][SIZE];

        stack.push(start);
        visited[start.x][start.y] = true;

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        while (!stack.isEmpty()) {
            Position current = stack.pop();

            if (current.x == end.x && current.y == end.y) {
                return reconstructPath(parent);
            }

            for (int i = 0; i < 4; i++) {
                int nx = current.x + dx[i];
                int ny = current.y + dy[i];

                if (nx >= 0 && nx < SIZE && ny >= 0 && ny < SIZE && maze[nx][ny] == 1 && !visited[nx][ny]) {
                    visited[nx][ny] = true;
                    parent[nx][ny] = current;
                    stack.push(new Position(nx, ny));
                }
            }
        }
        return null;
    }

    public ArrayList<Position> findPathWithCollectiblesDFS() {
        StateStack stack = new StateStack();
        boolean[][][] visited = new boolean[SIZE][SIZE][16];
        Position[][][] parent = new Position[SIZE][SIZE][16];
        int[][][] parentMask = new int[SIZE][SIZE][16];

        stack.push(new StateWithCollectibles(start, 0));
        visited[start.x][start.y][0] = true;

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        while (!stack.isEmpty()) {
            StateWithCollectibles current = stack.pop();
            Position pos = current.pos;
            int mask = current.collectedMask;

            int newMask = mask;
            for (int i = 0; i < collectibles.size(); i++) {
                if (collectibles.get(i).equals(pos)) {
                    newMask |= (1 << i);
                }
            }

            if (pos.x == end.x && pos.y == end.y && newMask == 15) {
                return reconstructPathWithMask(parent, parentMask, newMask);
            }

            for (int i = 0; i < 4; i++) {
                int nx = pos.x + dx[i];
                int ny = pos.y + dy[i];

                if (nx >= 0 && nx < SIZE && ny >= 0 && ny < SIZE &&
                        maze[nx][ny] == 1 && !visited[nx][ny][newMask]) {
                    visited[nx][ny][newMask] = true;
                    parent[nx][ny][newMask] = pos;
                    parentMask[nx][ny][newMask] = mask;
                    stack.push(new StateWithCollectibles(new Position(nx, ny), newMask));
                }
            }
        }
        return null;
    }

    private ArrayList<Position> reconstructPath(Position[][] parent){
        ArrayList<Position> path = new ArrayList<>();
        Position current = end;

        while (current != null){
            path.add(current);
            current = parent[current.x][current.y];
        }
        Collections.reverse(path);
        return path;
    }

    public void displayMaze() {
        displayMazeInternal(null);
    }

    public void displayMazeWithPath(ArrayList<Position> path){
        displayMazeInternal(path);
    }

    private void displayMazeInternal(ArrayList<Position> path) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                Position pos = new Position(i, j);

                if (pos.equals(start)) {
                    System.out.print("S ");
                } else if (pos.equals(end)) {
                    System.out.print("K ");
                } else if (collectibles.contains(pos)) {
                    int idx = collectibles.indexOf(pos);
                    System.out.print((char)('A' + idx) + " ");
                } else if (path != null && path.contains(pos)) {
                    System.out.print("* ");
                } else if (maze[i][j] == 1) {
                    System.out.print("  ");
                } else {
                    if (i % 2 == 0) {
                        System.out.print("─ ");
                    } else {
                        System.out.print("| ");
                    }
                }
            }
            System.out.println();
        }
    }

    public void checkCollectibles(ArrayList<Position> path) {
        if (path == null) return;

        System.out.println("\n=== SPRAWDZANIE LITEREK ===");
        int collected = 0;
        for (Position coll : collectibles) {
            if (path.contains(coll)) {
                collected++;
                System.out.println("✓ Zebrano: " + (char)('A' + collectibles.indexOf(coll)) + " " + coll);
            } else {
                System.out.println("✗ Pominięto: " + (char)('A' + collectibles.indexOf(coll)) + " " + coll);
            }
        }
        System.out.println("Zebrano " + collected + "/4 literek");
    }

    public boolean hasAlternativePath(ArrayList<Position> mainPath) {
        if (mainPath == null || mainPath.size() <= 2) return false;

        int[][] tempMaze = new int[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                tempMaze[i][j] = maze[i][j];
            }
        }

        int blockIndex = mainPath.size() / 2;
        Position blockPos = mainPath.get(blockIndex);
        tempMaze[blockPos.x][blockPos.y] = 0;

        Queue queue = new Queue();
        boolean[][] visited = new boolean[SIZE][SIZE];

        queue.enqueue(start);
        visited[start.x][start.y] = true;

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        while (!queue.isEmpty()) {
            Position current = queue.dequeue();

            if (current.x == end.x && current.y == end.y) {
                return true;
            }

            for (int i = 0; i < 4; i++) {
                int nx = current.x + dx[i];
                int ny = current.y + dy[i];

                if (nx >= 0 && nx < SIZE && ny >= 0 && ny < SIZE &&
                        tempMaze[nx][ny] == 1 && !visited[nx][ny]) {
                    visited[nx][ny] = true;
                    queue.enqueue(new Position(nx, ny));
                }
            }
        }

        return false;
    }
}

