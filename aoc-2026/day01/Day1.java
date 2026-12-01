import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Day1 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner scanner = new Scanner(new File("./aoc-2026/day01/day1-input.txt"));
        List<Long> inputList = new ArrayList<>();
        while (scanner.hasNext()) {
            inputList.add(Long.parseLong(scanner.nextLine()));
        }
        scanner.close();

        solve(inputList);
    }

    public static void solve(List<Long> inputList) {
        Map<Long, Integer> map = new HashMap<>();
        for (Long number : inputList) {
            map.put(number, map.getOrDefault(number, 0) + 1);
        }
        List<Long> list = new ArrayList<>(map.keySet());
        list.sort(Comparator.comparingInt(map::get));
        long result1 = list.get(list.size() - 1) * list.get(list.size() - 2) * list.get(list.size() - 3);
        long result2 = list.get(0) * list.get(1) * list.get(2);
        System.out.println(result1);
        System.out.println(result2);
    }
}
