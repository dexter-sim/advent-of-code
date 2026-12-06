import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Set;

public class Day5 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner scanner = new Scanner(new File("./aoc-2026/day05/day5-input.txt"));
        String input = scanner.nextLine();
        scanner.close();

        part1(input);
        part2(input);
    }

    public static void part1(String input) {
        String[] buttons = input.split(" ");
        Set<Integer> numbers = new HashSet<>();
        int number = 0;
        for (int i = 0; i < buttons.length; i++) {
            int prevI = number;
            number = helper(number, buttons[i]);
            numbers.add(number);
            for (int j = 0; j < buttons.length; j++) {
                int prevJ = number;
                number = helper(number, buttons[j]);
                numbers.add(number);
                for (int k = 0; k < buttons.length; k++) {
                    int prevK = number;
                    number = helper(number, buttons[k]);
                    numbers.add(number);
                    number = prevK;
                }
                number = prevJ;
            }
            number = prevI;
        }
        System.out.println(numbers.stream().mapToInt(Integer::intValue).sum());
    }

    public static void part2(String input) {
        String[] buttons = input.split(" ");
        Set<Integer> numbers = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();
        numbers.add(0);
        queue.add(0);
        while (!queue.isEmpty()) {
            int number = queue.poll();
            for (String button : buttons) {
                int prevI = number;
                number = helper(number, button);
                if (number > 9999) {
                    number = prevI;
                    continue;
                }
                if (!numbers.contains(number)) {
                    queue.add(number);
                }
                numbers.add(number);
                number = prevI;
            }
        }
        System.out.println(numbers.stream().mapToInt(Integer::intValue).sum());
    }

    public static int helper(int number, String button) {
        button = button.substring(1, button.length() - 1);
        if (button.equals("bksp")) {
            number /= 10;
        } else if (button.equals("oct")) {
            number = Integer.parseInt(Integer.toOctalString(number));
        } else if (button.contains("*")) {
            number *= Integer.parseInt(button.replaceAll("\\*", ""));
        } else if (button.contains("/")) {
            number /= Integer.parseInt(button.replaceAll("/", ""));
        } else if (button.contains("->")) {
            String target = button.substring(0, button.indexOf('-'));
            String replacement = button.substring(button.indexOf('>') + 1);
            number = Integer.parseInt(Integer.toString(number).replaceAll(target, replacement));
        } else {
            number = number * 10 + Integer.parseInt(button);
        }
        return number;
    }
}
