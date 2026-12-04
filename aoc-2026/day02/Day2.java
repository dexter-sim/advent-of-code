import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Day2 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner scanner = new Scanner(new File("./aoc-2026/day02/day2-input.txt"));
        String input = scanner.nextLine();
        scanner.close();

        Map<Character, Integer> map = new HashMap<>();
        map.put('r', 1);
        map.put('o', 2);
        map.put('y', 3);
        map.put('g', 4);
        map.put('b', 5);
        map.put('v', 6);

        part1(input, map);
        part2(input, map);
    }

    public static void part1(String input, Map<Character, Integer> map) {
        int distance = 0;
        char current = 'r';
        for (int i = 0; i < input.length(); i++) {
            char next = input.charAt(i);
            distance += next == current ? map.size() : (map.get(next) - map.get(current) + map.size()) % map.size();
            current = next;
        }
        System.out.println(distance);
    }

    public static void part2(String input, Map<Character, Integer> map) {
        Map<Character, Integer> charCountMap = new HashMap<>();
        for (char c : input.toCharArray()) {
            charCountMap.put(c, charCountMap.getOrDefault(c, 0) + 1);
        }

        int maxDistance = 0;
        char current = 'r';
        while (!charCountMap.isEmpty()) {
            char bestNext = 'r';
            int bestValue = 0;
            for (char c : charCountMap.keySet()) {
                int distance = c == current ? map.size() : (map.get(c) - map.get(current) + map.size()) % map.size();
                if (distance > bestValue) {
                    bestValue = distance;
                    bestNext = c;
                }
            }
            maxDistance += bestValue;
            maxDistance += Math.max(charCountMap.get(bestNext) - 1, 0) * map.size();
            current = bestNext;
            charCountMap.remove(current);
        }

        System.out.println(maxDistance);
    }
}
