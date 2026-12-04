import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Day3 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner scanner = new Scanner(new File("./aoc-2026/day03/day3-input.txt"));
        List<String> inputList = new ArrayList<>();
        while (scanner.hasNext()) {
            inputList.add(scanner.nextLine());
        }
        scanner.close();

        char[][] grid = new char[inputList.size()][inputList.get(0).length()];
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                grid[i][j] = inputList.get(i).charAt(j);
            }
        }

        part1(grid);
        part2(grid);
    }

    public static void part1(char[][] grid) {
        long count = 0L;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] != '#') {
                    continue;
                }

                for (int k = j + 1; k < grid[i].length; k++) {
                    if (grid[i][k] != '#') {
                        continue;
                    }

                    int length = k - j;
                    if (i + length < grid.length && grid[i + length][j] == '#' && grid[i + length][k] == '#') {
                        count++;
                    }
                }
            }
        }
        System.out.println(count);
    }

    public static void part2(char[][] grid) {
        long count = 0L;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] != '#') {
                    continue;
                }

                for (int k = i; k < grid.length; k++) {
                    for (int l = j + 1; l < grid[k].length; l++) {
                        if (grid[k][l] != '#') {
                            continue;
                        }

                        int vertical = k - i;
                        int horizontal = l - j;
                        if (i + horizontal < grid.length
                                && j - vertical >= 0
                                && grid[i + horizontal][j - vertical] == '#'
                                && k + horizontal < grid.length
                                && l - vertical >= 0
                                && grid[k + horizontal][l - vertical] == '#') {
                            count++;
                        }
                    }
                }
            }
        }
        System.out.println(count);
    }
}
