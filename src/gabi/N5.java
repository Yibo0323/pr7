package gabi;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class N5 {
    public static void main(String[] args) {
        int operations = 100000;

        System.out.println("--- Сравнение производительности ArrayList и LinkedList ---");
        System.out.println("Количество операций: " + operations);
        System.out.println("----------------------------------------------------------");
        List<Integer> arrayList = new ArrayList<>();
        long startTime = System.nanoTime(); //

        for (int i = 0; i < operations; i++) {
            arrayList.add(i);
        }
        long endTime = System.nanoTime();
        System.out.println("ArrayList: Add (в конец): \t" + (endTime - startTime) + " нс"); // [cite: 335]

        List<Integer> linkedList = new LinkedList<>();
        startTime = System.nanoTime();

        for (int i = 0; i < operations; i++) {
            linkedList.add(i);
        }
        endTime = System.nanoTime();
        System.out.println("LinkedList: Add (в конец): \t" + (endTime - startTime) + " нс");

        System.out.println("----------------------------------------------------------");
        int insertOperations = 2000;

        startTime = System.nanoTime();
        for (int i = 0; i < insertOperations; i++) {
            arrayList.add(operations / 2, i); // Вставляем в середину
        }
        endTime = System.nanoTime();
        System.out.println("ArrayList: Insert (в середину): \t" + (endTime - startTime) + " нс" + " (для " + insertOperations + " оп.)");

        startTime = System.nanoTime();
        for (int i = 0; i < insertOperations; i++) {
            linkedList.add(operations / 2, i); // Вставляем в середину
        }
        endTime = System.nanoTime();
        System.out.println("LinkedList: Insert (в середину): \t" + (endTime - startTime) + " нс" + " (для " + insertOperations + " оп.)");

        System.out.println("----------------------------------------------------------");

        startTime = System.nanoTime();
        for (int i = 0; i < operations; i++) {
            arrayList.get(i);
        }
        endTime = System.nanoTime();
        System.out.println("ArrayList: Get (по индексу): \t" + (endTime - startTime) + " нс");

        startTime = System.nanoTime();
        for (int i = 0; i < operations; i++) {
            linkedList.get(i);
        }
        endTime = System.nanoTime();
        System.out.println("LinkedList: Get (по индексу): \t" + (endTime - startTime) + " нс");

        System.out.println("----------------------------------------------------------");

        startTime = System.nanoTime();
        for (int i = 0; i < insertOperations; i++) {
            arrayList.remove(operations / 2); // Удаляем из середины
        }
        endTime = System.nanoTime();
        System.out.println("ArrayList: Remove (из середины): \t" + (endTime - startTime) + " нс" + " (для " + insertOperations + " оп.)");

        startTime = System.nanoTime();
        for (int i = 0; i < insertOperations; i++) {
            linkedList.remove(operations / 2); // Удаляем из середины
        }
        endTime = System.nanoTime();
        System.out.println("LinkedList: Remove (из середины): \t" + (endTime - startTime) + " нс" + " (для " + insertOperations + " оп.)");

        System.out.println("----------------------------------------------------------");
    }
}