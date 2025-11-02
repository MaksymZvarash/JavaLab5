import java.util.*;

public class Lab52 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter numbers separated by space:");
        String[] parts = sc.nextLine().trim().split("\\s+");

        // початкова множина
        HashSet<Integer> set = new HashSet<>();
        for (String s : parts) {
            set.add(Integer.parseInt(s));
        }

        System.out.println("Initial set: " + set);

        // основний процес
        int step = 1;
        while (set.size() > 1) {
            List<Integer> list = new ArrayList<>(set); // зберігаємо порядок
            HashSet<Integer> newSet = new HashSet<>();

            for (int i = 0; i < list.size() - 1; i += 2) {
                int sum = list.get(i) + list.get(i + 1);
                newSet.add(sum);
            }

            // якщо непарна кількість — переносимо останній елемент
            if (list.size() % 2 != 0) {
                newSet.add(list.get(list.size() - 1));
            }

            set = newSet;
            System.out.println("After step " + step++ + ": " + set);
        }

        System.out.println("\nFinal result: " + set.iterator().next());
        sc.close();
    }
}
