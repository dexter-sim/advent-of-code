import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Day4 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner scanner = new Scanner(new File("./aoc-2026/day04/day4-input.txt"));
        List<String> inputList = new ArrayList<>();
        while (scanner.hasNext()) {
            inputList.add(scanner.nextLine());
        }
        scanner.close();

        part1(inputList);
        part2(inputList);
    }

    public static void part1(List<String> inputList) {
        long total = 0L;
        for (String input : inputList) {
            total += helper(input);
        }
        System.out.println(total);
    }

    public static void part2(List<String> inputList) {
        StringBuilder sb = new StringBuilder();
        for (String input : inputList) {
            sb.append(input);
        }
        int instructionLength = helper(sb.toString());
        System.out.println(instructionLength);
    }

    public static int helper(String barcode) {
        for (int i = 0; i < barcode.length(); i++) {
            String instruction = barcode.substring(0, i + 1);
            Character[] expected = new Character[instruction.length()];
            boolean isValid = true;
            for (int j = 0; j < barcode.length(); j++) {
                if (barcode.charAt(j) == '?') {
                    continue;
                }
                int instructionIndex = j % instruction.length();
                if (barcode.charAt(j) == instruction.charAt(instructionIndex)) {
                    continue;
                }
                if (instruction.charAt(instructionIndex) == '?' && expected[j % instruction.length()] == null) {
                    expected[j % instruction.length()] = barcode.charAt(j);
                    continue;
                }
                if (expected[j % instruction.length()] != null && barcode.charAt(j) == expected[j % instruction.length()]) {
                    continue;
                }
                isValid = false;
                break;
            }
            if (isValid) {
                return i + 1;
            }
        }
        return barcode.length();
    }
}
