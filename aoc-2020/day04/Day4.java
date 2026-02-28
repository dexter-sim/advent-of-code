import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Day4 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner scanner = new Scanner(new File("./aoc-2020/day04/day4-input.txt"));
        List<String> inputList = new ArrayList<>();
        while (scanner.hasNext()) {
            inputList.add(scanner.nextLine());
        }
        scanner.close();

        part1(inputList);
        part2(inputList);
    }

    public static void part1(List<String> inputList) {
        int count = 0;
        inputList.add("");
        Set<String> fields = new HashSet<>();
        for (String input : inputList) {
            if (input.isEmpty()) {
                fields.remove("cid");
                if (fields.size() == 7) {
                    count++;
                }
                fields = new HashSet<>();
                continue;
            }

            String[] split = input.split(" ");
            for (String sequence : split) {
                fields.add(sequence.split(":")[0]);
            }
        }
        System.out.println(count);
    }

    /*
    Rules for part 2
    byr (Birth Year) - four digits; at least 1920 and at most 2002.
    iyr (Issue Year) - four digits; at least 2010 and at most 2020.
    eyr (Expiration Year) - four digits; at least 2020 and at most 2030.
    hgt (Height) - a number followed by either cm or in:
    If cm, the number must be at least 150 and at most 193.
    If in, the number must be at least 59 and at most 76.
    hcl (Hair Color) - a # followed by exactly six characters 0-9 or a-f.
    ecl (Eye Color) - exactly one of: amb blu brn gry grn hzl oth.
    pid (Passport ID) - a nine-digit number, including leading zeroes.
    cid (Country ID) - ignored, missing or not.
     */
    public static void part2(List<String> inputList) {
        int count = 0;
        inputList.add("");
        Set<String> fields = new HashSet<>();
        for (String input : inputList) {
            if (input.isEmpty()) {
                if (fields.size() == 7) {
                    count++;
                }
                fields = new HashSet<>();
                continue;
            }

            String[] split = input.split(" ");
            for (String sequence : split) {
                String key = sequence.split(":")[0];
                String value = sequence.split(":")[1];
                switch (key) {
                    case "byr":
                        if (Integer.parseInt(value) >= 1920 && Integer.parseInt(value) <= 2002) {
                            fields.add(key);
                        }
                        break;
                    case "iyr":
                        if (Integer.parseInt(value) >= 2010 && Integer.parseInt(value) <= 2020) {
                            fields.add(key);
                        }
                        break;
                    case "eyr":
                        if (Integer.parseInt(value) >= 2020 && Integer.parseInt(value) <= 2030) {
                            fields.add(key);
                        }
                        break;
                    case "hgt":
                        if (value.endsWith("cm")) {
                            if (Integer.parseInt(value.replaceAll("[^0-9]", "")) >= 150 && Integer.parseInt(value.replaceAll("[^0-9]", "")) <= 193) {
                                fields.add(key);
                            }
                        } else if (value.endsWith("in")) {
                            if (Integer.parseInt(value.replaceAll("[^0-9]", "")) >= 59 && Integer.parseInt(value.replaceAll("[^0-9]", "")) <= 76) {
                                fields.add(key);
                            }
                        }
                        break;
                    case "hcl":
                        if (value.contains("#") && value.length() == 7 && value.matches("#[0-9a-f]{6}")) {
                            fields.add(key);
                        }
                        break;
                    case "ecl":
                        if (Set.of("amb", "blu", "brn", "gry", "grn", "hzl", "oth").contains(value)) {
                            fields.add(key);
                        }
                        break;
                    case "pid":
                        if (value.chars().allMatch(Character::isDigit) && value.length() == 9) {
                            fields.add(key);
                        }
                        break;
                    case "cid":
                    default:
                        break;
                }
            }
        }
        System.out.println(count);
    }
}
