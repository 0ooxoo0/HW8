import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // Задача 1: объявление массивов
        int[] firstArray = new int[]{1, 2, 3};           // через new
        double[] secondArray = {1.57, 7.654, 9.986};    // сразу заполнен
        char[] thirdArray = {'a', 'b', 'c', 'd'};       // произвольный (символы)

        // Задача 2: вывод по порядку
        printArray(firstArray);
        printArray(secondArray);
        printArray(thirdArray);

        // Задача 3: вывод в обратном порядке
        printArrayReverse(firstArray);
        printArrayReverse(secondArray);
        printArrayReverse(thirdArray);

        // Задача 4: преобразование первого массива (все числа чётные)
        for (int i = 0; i < firstArray.length; i++) {
            if (firstArray[i] % 2 != 0) {
                firstArray[i] += 1;                     // используем +=
            }
        }
        // Вывод результата
        System.out.println(Arrays.toString(firstArray));
    }

    // Вспомогательные методы для печати массивов (прямой порядок)
    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i != arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    public static void printArray(double[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i != arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    public static void printArray(char[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i != arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    // Вспомогательные методы для печати массивов (обратный порядок)
    public static void printArrayReverse(int[] arr) {
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i]);
            if (i != 0) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    public static void printArrayReverse(double[] arr) {
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i]);
            if (i != 0) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    public static void printArrayReverse(char[] arr) {
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i]);
            if (i != 0) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}