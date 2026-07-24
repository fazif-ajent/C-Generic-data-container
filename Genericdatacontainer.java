import java.util.Scanner;

class Box<T> {

    private T item;

    void set(T item) {
        this.item = item;
    }

    T get() {
        return item;
    }

    void showType() {
        System.out.println("Type: " + item.getClass().getName());
    }
}

class Pair<K, V> {

    K key;
    V value;

    Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    void display() {
        System.out.println(key + " = " + value);
    }
}

public class Genericdatacontainer {

    static <T extends Comparable<T>> T findMax(T[] arr) {

        T max = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (arr[i].compareTo(max) > 0) {
                max = arr[i];
            }
        }

        return max;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an Integer: ");
        int num = sc.nextInt();
        sc.nextLine();

        Box<Integer> intBox = new Box<>();
        intBox.set(num);

        System.out.print("Enter a String: ");
        String text = sc.nextLine();

        Box<String> strBox = new Box<>();
        strBox.set(text);

        System.out.println("\nInteger Box Value: " + intBox.get());
        intBox.showType();

        System.out.println("String Box Value: " + strBox.get());
        strBox.showType();


        System.out.print("\nEnter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Student Mark: ");
        int mark = sc.nextInt();

        Pair<String, Integer> pair = new Pair<>(name, mark);

        System.out.println("\nKey-Value Pair:");
        pair.display();


        System.out.print("\nEnter number of integers: ");
        int n = sc.nextInt();

        Integer[] numbers = new Integer[n];

        System.out.println("Enter " + n + " integers:");

        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        System.out.println("Maximum Number: " + findMax(numbers));

        sc.close();
    }
}