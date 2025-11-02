import java.io.*;
import java.util.*;

// абстрактний клас Triad
abstract class Triad {
    protected int first;
    protected int second;
    protected int third;

    public Triad(int first, int second, int third) {
        this.first = first;
        this.second = second;
        this.third = third;
    }

    public abstract void increment();  // абстрактний метод збільшення
    public abstract void show();       // абстрактний метод відображення

    @Override
    public String toString() {
        return first + " " + second + " " + third;
    }
}

// клас DateTriad (дата)
class DateTriad extends Triad implements Comparable<DateTriad> {
    public DateTriad(int day, int month, int year) {
        super(day, month, year);
    }

    @Override
    public void increment() {
        first++; // збільшуємо день
        if (first > 30) { // спрощено
            first = 1;
            second++;
            if (second > 12) {
                second = 1;
                third++;
            }
        }
    }

    @Override
    public void show() {
        System.out.printf("Date: %02d.%02d.%04d%n", first, second, third);
    }

    @Override
    public String toString() {
        return String.format("%02d.%02d.%04d", first, second, third);
    }

    @Override
    public int compareTo(DateTriad other) {
        if (this.third != other.third) return Integer.compare(this.third, other.third);
        if (this.second != other.second) return Integer.compare(this.second, other.second);
        return Integer.compare(this.first, other.first);
    }
}

// клас TimeTriad (час)
class TimeTriad extends Triad implements Comparable<TimeTriad> {
    public TimeTriad(int h, int m, int s) {
        super(h, m, s);
    }

    @Override
    public void increment() {
        third++;
        if (third >= 60) {
            third = 0;
            second++;
            if (second >= 60) {
                second = 0;
                first++;
                if (first >= 24) {
                    first = 0;
                }
            }
        }
    }

    @Override
    public void show() {
        System.out.printf("Time: %02d:%02d:%02d%n", first, second, third);
    }

    @Override
    public String toString() {
        return String.format("%02d:%02d:%02d", first, second, third);
    }

    @Override
    public int compareTo(TimeTriad other) {
        if (this.first != other.first) return Integer.compare(this.first, other.first);
        if (this.second != other.second) return Integer.compare(this.second, other.second);
        return Integer.compare(this.third, other.third);
    }
}

// Comparator для Triad (порівняння загального списку)
class TriadComparator implements Comparator<Triad> {
    @Override
    public int compare(Triad a, Triad b) {
        if (a.third != b.third)
            return Integer.compare(a.third, b.third);
        if (a.second != b.second)
            return Integer.compare(a.second, b.second);
        return Integer.compare(a.first, b.first);
    }
}

// основний клас програми
public class Lab51 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1 - зчитування даних з файлів
        List<DateTriad> dateList = readDateTriads("dates.txt");
        List<TimeTriad> timeList = readTimeTriads("times.txt");

        System.out.println("=== Read data from files ===");
        dateList.forEach(DateTriad::show);
        timeList.forEach(TimeTriad::show);

        // 2 - сортування
        Collections.sort(dateList);
        Collections.sort(timeList);

        System.out.println("\n=== Sorted data ===");
        dateList.forEach(DateTriad::show);
        timeList.forEach(TimeTriad::show);

        // 3 - додавання нового запису
        System.out.println("\nEnter a new date (day month year): ");
        dateList.add(new DateTriad(sc.nextInt(), sc.nextInt(), sc.nextInt()));

        System.out.println("Enter a new time (hour minute second): ");
        timeList.add(new TimeTriad(sc.nextInt(), sc.nextInt(), sc.nextInt()));

        // 4 - повторне сортування
        Collections.sort(dateList);
        Collections.sort(timeList);

        System.out.println("\n=== Sorted data after adding new entries ===");
        dateList.forEach(DateTriad::show);
        timeList.forEach(TimeTriad::show);

        // 5 - об'єднання у список абстрактного типу
        List<Triad> allTriads = new ArrayList<>();
        allTriads.addAll(dateList);
        allTriads.addAll(timeList);

        // 6 - сортування за Comparator
        Collections.sort(allTriads, new TriadComparator());

        System.out.println("\n=== All triads sorted by Comparator ===");
        for (Triad t : allTriads) {
            t.show();
        }

        // 7 - запис у файл
        writeTriadsToFile(allTriads, "sorted_triads.txt");
        System.out.println("\nData has been written to sorted_triads.txt");

        sc.close();
    }

    // метод читання дат з файлу
    private static List<DateTriad> readDateTriads(String fileName) {
        List<DateTriad> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.trim().split("\\s+");
                if (p.length == 3) {
                    list.add(new DateTriad(
                            Integer.parseInt(p[0]),
                            Integer.parseInt(p[1]),
                            Integer.parseInt(p[2])));
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file " + fileName + ": " + e.getMessage());
        }
        return list;
    }

    // метод читання часу з файлу
    private static List<TimeTriad> readTimeTriads(String fileName) {
        List<TimeTriad> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.trim().split("\\s+");
                if (p.length == 3) {
                    list.add(new TimeTriad(
                            Integer.parseInt(p[0]),
                            Integer.parseInt(p[1]),
                            Integer.parseInt(p[2])));
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file " + fileName + ": " + e.getMessage());
        }
        return list;
    }

    // метод запису у файл
    private static void writeTriadsToFile(List<Triad> list, String fileName) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            for (Triad t : list) {
                bw.write(t.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}
