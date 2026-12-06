import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Scanner;
import java.util.Set;

public class Day6 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner scanner = new Scanner(new File("./aoc-2026/day06/day6-input.txt"));
        List<String> inputList = new ArrayList<>();
        while (scanner.hasNext()) {
            inputList.add(scanner.nextLine());
        }
        scanner.close();

        solve(inputList);
    }

    public static void solve(List<String> inputList) {
        Map<Integer, Set<Integer>> map = new HashMap<>();
        for (String input : inputList) {
            String[] split = input.split("-");
            int key = Integer.parseInt(split[0]);
            if (!map.containsKey(key)) {
                map.put(key, new HashSet<>());
            }

            for (String s : split[1].split(",")) {
                int value = Integer.parseInt(s);
                map.get(key).add(value);
                if (!map.containsKey(value)) {
                    map.put(value, new HashSet<>());
                }
                map.get(value).add(key);
            }
        }

        int size = (int) Math.sqrt(map.size());
        Integer[][] grid = new Integer[size][size];
        Queue<List<Integer>> queue = new LinkedList<>();
        queue.add(List.of(0, 0));
        while (!queue.isEmpty()) {
            List<Integer> list = queue.poll();
            int x = list.get(0);
            int y = list.get(1);

            if (x >= size || y >= size) {
                continue;
            }

            if (grid[x][y] != null) {
                continue;
            }

            for (int key : map.keySet()) {
                if ((x == 0 || x == size - 1) && (y == 0 || y == size - 1)) {
                    // Corner
                    if (map.get(key).size() != 2) {
                        continue;
                    }
                } else if (x == 0 || x == size - 1 || y == 0 || y == size - 1) {
                    // Side
                    if (map.get(key).size() != 3) {
                        continue;
                    }
                } else {
                    // Inside
                    if (map.get(key).size() != 4) {
                        continue;
                    }
                }

                if (x != 0 && !map.get(key).contains(grid[x - 1][y])) {
                    continue;
                }

                if (y != 0 && !map.get(key).contains(grid[x][y - 1])) {
                    continue;
                }

                grid[x][y] = key;
                map.remove(key);
                queue.add(List.of(x + 1, y));
                queue.add(List.of(x, y + 1));
                break;
            }

        }
        System.out.println(grid[size / 2][size / 2]);

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (grid[i][j] == 1) {
                    System.out.printf("1: %d,%d%n", i, j);
                } else if (grid[i][j] == 2) {
                    System.out.printf("2: %d,%d%n", i, j);
                } else if (grid[i][j] == 3) {
                    System.out.printf("3: %d,%d%n", i, j);
                } else if (grid[i][j] == 2026) {
                    System.out.printf("2026: %d,%d%n", i, j);
                }
            }
        }
    }
}
